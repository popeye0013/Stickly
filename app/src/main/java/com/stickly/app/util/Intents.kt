package com.stickly.app.util

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build

fun Context.openUrl(url: String): Boolean {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    if (this !is Activity) intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    return try {
        startActivity(intent)
        true
    } catch (e: ActivityNotFoundException) {
        false
    }
}

/** Opens a UPI payment chooser. Returns false when no UPI app is installed. */
fun Context.openUpiPayment(
    upiId: String,
    payeeName: String,
    note: String? = null,
): Boolean {
    val uri = Uri.parse("upi://pay").buildUpon()
        .appendQueryParameter("pa", upiId.trim())
        .appendQueryParameter("pn", payeeName.trim())
        .appendQueryParameter("cu", "INR")
        .apply { if (!note.isNullOrBlank()) appendQueryParameter("tn", note.trim()) }
        .build()

    val payIntent = Intent(Intent.ACTION_VIEW, uri).apply {
        addCategory(Intent.CATEGORY_DEFAULT)
        if (this@openUpiPayment !is Activity) addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }

    // Check resolved apps using the modern API flag, but still attempt launching
    // the chooser if a device quirk hides activities from queryIntentActivities.
    val resolved = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        packageManager.queryIntentActivities(
            payIntent,
            PackageManager.ResolveInfoFlags.of(PackageManager.MATCH_DEFAULT_ONLY.toLong()),
        )
    } else {
        @Suppress("DEPRECATION")
        packageManager.queryIntentActivities(payIntent, PackageManager.MATCH_DEFAULT_ONLY)
    }

    val target = if (resolved.isNotEmpty()) {
        Intent.createChooser(payIntent, "Pay with UPI").apply {
            if (this@openUpiPayment !is Activity) addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
    } else {
        payIntent
    }

    return try {
        startActivity(target)
        true
    } catch (e: Exception) {
        false
    }
}

fun Context.copyText(label: String, text: String): Boolean {
    val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager ?: return false
    clipboard.setPrimaryClip(ClipData.newPlainText(label, text))
    return true
}
