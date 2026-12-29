package com.stickly.app.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonShapes
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

/** Animated first-launch screen with expressive Material 3 motion. */
@OptIn(ExperimentalMaterial3ExpressiveApi::class, ExperimentalMaterial3Api::class)
@Composable
fun WelcomeScreen(onContinue: () -> Unit) {
    var showHero by remember { mutableStateOf(false) }
    var showText by remember { mutableStateOf(false) }
    var showFeatures by remember { mutableStateOf(false) }
    var showButton by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        showHero = true
        delay(120)
        showText = true
        delay(120)
        showFeatures = true
        delay(120)
        showButton = true
    }

    val infinite = rememberInfiniteTransition(label = "welcome_ambient")

    val slowRotate by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(26_000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "slowRotate",
    )

    val reverseRotate by infinite.animateFloat(
        initialValue = 360f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(32_000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "reverseRotate",
    )

    val floatY by infinite.animateFloat(
        initialValue = -8f,
        targetValue = 8f,
        animationSpec = infiniteRepeatable(
            animation = tween(2_400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "floatY",
    )

    val badgeFloat by infinite.animateFloat(
        initialValue = 6f,
        targetValue = -6f,
        animationSpec = infiniteRepeatable(
            animation = tween(1_900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "badgeFloat",
    )

    val haloPulse by infinite.animateFloat(
        initialValue = 0.94f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(
            animation = tween(2_200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "haloPulse",
    )

    val arrowNudge by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 6f,
        animationSpec = infiniteRepeatable(
            animation = tween(900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "arrowNudge",
    )

    val colors = MaterialTheme.colorScheme

    Scaffold { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(
                    Brush.verticalGradient(
                        listOf(
                            colors.surface,
                            colors.primaryContainer.copy(alpha = 0.22f),
                            colors.surface,
                        ),
                    ),
                ),
        ) {
            // Expressive rotating background shapes (GPU-accelerated via graphicsLayer)
            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = (-72).dp, y = (-56).dp)
                    .size(260.dp)
                    .graphicsLayer {
                        rotationZ = slowRotate
                    }
                    .clip(MaterialShapes.Clover8Leaf.toShape())
                    .background(colors.primaryContainer.copy(alpha = 0.45f)),
            )

            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .offset(x = 76.dp, y = 64.dp)
                    .size(240.dp)
                    .graphicsLayer {
                        rotationZ = reverseRotate
                    }
                    .clip(MaterialShapes.Cookie9Sided.toShape())
                    .background(colors.tertiaryContainer.copy(alpha = 0.4f)),
            )

            Box(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .offset(x = 90.dp, y = (-120).dp)
                    .size(140.dp)
                    .graphicsLayer {
                        rotationZ = slowRotate * 0.7f
                        translationY = floatY * 1.4f
                    }
                    .clip(MaterialShapes.SoftBurst.toShape())
                    .background(colors.secondaryContainer.copy(alpha = 0.35f)),
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp, vertical = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                // Hero icon with animated halo and floating badges
                AnimatedVisibility(
                    visible = showHero,
                    enter = fadeIn(tween(450)) + scaleIn(
                        initialScale = 0.65f,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessLow,
                        ),
                    ),
                ) {
                    Box(
                        modifier = Modifier.size(196.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        // Pulsing halo behind the icon
                        Box(
                            modifier = Modifier
                                .size(164.dp)
                                .graphicsLayer {
                                    scaleX = haloPulse
                                    scaleY = haloPulse
                                    rotationZ = slowRotate * 0.4f
                                }
                                .clip(MaterialShapes.Cookie9Sided.toShape())
                                .background(colors.primaryContainer.copy(alpha = 0.7f)),
                        )

                        // App icon floating gently
                        Surface(
                            shape = RoundedCornerShape(32.dp),
                            color = colors.surfaceContainerLowest,
                            shadowElevation = 10.dp,
                            modifier = Modifier
                                .size(116.dp)
                                .graphicsLayer {
                                    translationY = floatY
                                    rotationZ = floatY * 0.35f
                                },
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize().padding(10.dp),
                                contentAlignment = Alignment.Center,
                            ) {
                                AppIcon(modifier = Modifier.fillMaxSize())
                            }
                        }

                        // Floating sparkle badge
                        Surface(
                            shape = CircleShape,
                            color = colors.tertiaryContainer,
                            shadowElevation = 4.dp,
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .offset(x = (-10).dp, y = 14.dp)
                                .size(42.dp)
                                .graphicsLayer {
                                    translationY = badgeFloat
                                    rotationZ = -badgeFloat * 1.6f
                                },
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Filled.AutoAwesome,
                                    contentDescription = null,
                                    tint = colors.onTertiaryContainer,
                                    modifier = Modifier.size(20.dp),
                                )
                            }
                        }

                        // Floating bolt badge
                        Surface(
                            shape = CircleShape,
                            color = colors.secondaryContainer,
                            shadowElevation = 4.dp,
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .offset(x = 12.dp, y = (-14).dp)
                                .size(38.dp)
                                .graphicsLayer {
                                    translationY = -badgeFloat
                                    rotationZ = badgeFloat * 1.4f
                                },
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Filled.Bolt,
                                    contentDescription = null,
                                    tint = colors.onSecondaryContainer,
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))

                // Title & tagline
                AnimatedVisibility(
                    visible = showText,
                    enter = fadeIn(tween(420)) + slideInVertically(
                        initialOffsetY = { it / 3 },
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioLowBouncy,
                            stiffness = Spring.StiffnessMediumLow,
                        ),
                    ),
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Stickly",
                            style = MaterialTheme.typography.displayMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = colors.onSurface,
                            textAlign = TextAlign.Center,
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "Move your favorite Telegram stickers\nto WhatsApp in seconds.",
                            style = MaterialTheme.typography.titleMedium,
                            color = colors.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                        )
                    }
                }

                Spacer(Modifier.height(28.dp))

                // Feature highlights card
                AnimatedVisibility(
                    visible = showFeatures,
                    enter = fadeIn(tween(450)) + slideInVertically(
                        initialOffsetY = { it / 3 },
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioLowBouncy,
                            stiffness = Spring.StiffnessMediumLow,
                        ),
                    ),
                ) {
                    Surface(
                        shape = RoundedCornerShape(28.dp),
                        color = colors.surfaceContainerHigh.copy(alpha = 0.92f),
                        tonalElevation = 2.dp,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            FeatureRow(
                                icon = Icons.Filled.Bolt,
                                containerColor = colors.primaryContainer,
                                contentColor = colors.onPrimaryContainer,
                                title = "Fast parallel imports",
                                subtitle = "Grab full packs quickly with smart WebP reuse.",
                            )
                            FeatureRow(
                                icon = Icons.Filled.AutoAwesome,
                                containerColor = colors.tertiaryContainer,
                                contentColor = colors.onTertiaryContainer,
                                title = "Animated & static stickers",
                                subtitle = "TGS, video, and image packs ready for WhatsApp.",
                            )
                            FeatureRow(
                                icon = Icons.Filled.GridView,
                                containerColor = colors.secondaryContainer,
                                contentColor = colors.onSecondaryContainer,
                                title = "Auto-split for WhatsApp",
                                subtitle = "Large sets are neatly split into 30-sticker packs.",
                            )
                        }
                    }
                }

                Spacer(Modifier.height(28.dp))

                // CTA button with subtle arrow nudge
                AnimatedVisibility(
                    visible = showButton,
                    enter = fadeIn(tween(380)) + slideInVertically(
                        initialOffsetY = { it / 2 },
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessMediumLow,
                        ),
                    ),
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Button(
                            onClick = onContinue,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(58.dp),
                            shapes = ButtonShapes(
                                MaterialShapes.Pill.toShape(),
                                MaterialShapes.Clover8Leaf.toShape(),
                            ),
                            elevation = ButtonDefaults.buttonElevation(
                                defaultElevation = 4.dp,
                                pressedElevation = 1.dp,
                            ),
                        ) {
                            Text(
                                text = "Get started",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                            )
                            Spacer(Modifier.width(10.dp))
                            Icon(
                                imageVector = Icons.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier
                                    .size(20.dp)
                                    .graphicsLayer { translationX = arrowNudge },
                            )
                        }

                        Spacer(Modifier.height(12.dp))
                        Text(
                            text = "Free • No ads • Everything stays on your device",
                            style = MaterialTheme.typography.labelMedium,
                            color = colors.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FeatureRow(
    icon: ImageVector,
    containerColor: Color,
    contentColor: Color,
    title: String,
    subtitle: String,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(containerColor),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier.size(22.dp),
            )
        }
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
