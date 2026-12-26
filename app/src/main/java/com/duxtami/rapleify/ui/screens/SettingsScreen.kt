package com.duxtami.rapleify.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.twotone.ArrowBack
import androidx.compose.material.icons.automirrored.twotone.OpenInNew
import androidx.compose.material.icons.automirrored.twotone.Send
import androidx.compose.material.icons.twotone.Code
import androidx.compose.material.icons.twotone.Favorite
import androidx.compose.material.icons.twotone.Verified
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.duxtami.rapleify.BuildConfig
import com.duxtami.rapleify.data.model.NavBarStyle
import com.duxtami.rapleify.data.model.ThemeMode
import com.duxtami.rapleify.ui.components.ExpressiveActionRow
import com.duxtami.rapleify.ui.components.ExpressiveCard
import com.duxtami.rapleify.ui.components.RapleifyBrandMark
import com.duxtami.rapleify.ui.components.SectionHeader
import com.duxtami.rapleify.ui.components.StepsySegmentedPillRow
import com.duxtami.rapleify.ui.components.groupItemShape
import com.duxtami.rapleify.ui.components.relefyGlass
import com.duxtami.rapleify.viewmodel.RapleifyUiState

private const val RELEFY_GITHUB_URL = "https://github.com/RajibHereTg/Relefy"
private const val TELEGRAM_DEV_URL = "https://t.me/rajibhere"
private const val ORIGINAL_RAPLEIFY_URL = "https://github.com/duxtami/Rapleify"

@Composable
fun SettingsScreen(
    state: RapleifyUiState,
    onBack: () -> Unit,
    onSetThemeMode: (ThemeMode) -> Unit,
    onSetNavBarStyle: (NavBarStyle) -> Unit,
    onOpenLimitationSheet: () -> Unit
) {
    val context = LocalContext.current
    val navBarInset = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

    fun openUrl(url: String) {
        runCatching {
            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = navBarInset + 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Back header
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 2.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FilledTonalIconButton(
                    onClick = onBack,
                    colors = IconButtonDefaults.filledTonalIconButtonColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.72f),
                        contentColor = MaterialTheme.colorScheme.onSurface
                    )
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.TwoTone.ArrowBack,
                        contentDescription = "Back"
                    )
                }
                Text(
                    text = "Settings",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        // Appearance (theme + navigation tab style)
        item { SectionHeader(title = "Appearance") }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                ExpressiveCard(shape = groupItemShape(0, 2)) {
                    Text(
                        text = "Theme",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    StepsySegmentedPillRow(
                        options = ThemeMode.entries.toList(),
                        selectedOption = state.prefs.themeMode,
                        labelProvider = { it.label },
                        onSelect = onSetThemeMode
                    )
                }
                ExpressiveCard(shape = groupItemShape(1, 2)) {
                    Text(
                        text = "Navigation tabs",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Switch between floating Liquid Glass capsule and standard tabs",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    StepsySegmentedPillRow(
                        options = NavBarStyle.entries.toList(),
                        selectedOption = state.prefs.navBarStyle,
                        labelProvider = { it.label },
                        onSelect = onSetNavBarStyle
                    )
                }
            }
        }

        // About Relefy
        item { SectionHeader(title = "About") }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                ExpressiveCard(shape = groupItemShape(0, 4)) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        RapleifyBrandMark(size = 76.dp)
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Relefy",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "v${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE}) · Liquid Glass Edition",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1
                        )
                    }
                }
                ExpressiveActionRow(
                    title = "Developer",
                    subtitle = "Telegram: @rajibhere",
                    icon = Icons.AutoMirrored.TwoTone.Send,
                    iconContainerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.78f),
                    iconTint = MaterialTheme.colorScheme.primary,
                    shape = groupItemShape(1, 4),
                    onClick = { openUrl(TELEGRAM_DEV_URL) }
                )
                InfoSegmentRow("Package", BuildConfig.APPLICATION_ID, shape = groupItemShape(2, 4))
                InfoSegmentRow("Design", "Liquid Glass · Material Two-Tone", shape = groupItemShape(3, 4))
            }
        }

        // Special Thanks & Source
        item { SectionHeader(title = "Special Thanks & Source") }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                ExpressiveActionRow(
                    title = "Special Thanks · Rapleify",
                    subtitle = "Duxtami · github.com/duxtami/Rapleify (GPL-3.0)",
                    icon = Icons.TwoTone.Favorite,
                    iconContainerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.75f),
                    iconTint = MaterialTheme.colorScheme.error,
                    shape = groupItemShape(0, 4),
                    onClick = { openUrl(ORIGINAL_RAPLEIFY_URL) }
                )
                ExpressiveActionRow(
                    title = "Relefy on GitHub",
                    subtitle = "github.com/RajibHereTg/Relefy",
                    icon = Icons.AutoMirrored.TwoTone.OpenInNew,
                    shape = groupItemShape(1, 4),
                    onClick = { openUrl(RELEFY_GITHUB_URL) }
                )
                ExpressiveActionRow(
                    title = "SystemUI limits",
                    subtitle = "Non-root boundaries",
                    icon = Icons.TwoTone.Verified,
                    shape = groupItemShape(2, 4),
                    onClick = onOpenLimitationSheet
                )
                ExpressiveCard(shape = groupItemShape(3, 4)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.TwoTone.Code,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Open-source Credits",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "• Rapleify by Duxtami (GPL-3.0) — original CarrierConfig & Shizuku engine\n" +
                            "• Shizuku API (Apache 2.0)\n" +
                            "• HiddenApiBypass (Apache 2.0)\n" +
                            "• Compose, Material 3 & DataStore (Apache 2.0)\n" +
                            "• Google Sans Flex (SIL OFL 1.1)\n" +
                            "• Brik liquid glass nav bar (Hotaro26, Apache 2.0)\n" +
                            "• backdrop & Capsule (Kyant0, Apache 2.0)\n" +
                            "• compose-floating-tab-bar (Elyes Mansour, Apache 2.0)\n" +
                            "• CarrierVanityName (nullbytepl) — custom carrier name inspiration",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun InfoSegmentRow(
    label: String,
    value: String,
    shape: androidx.compose.ui.graphics.Shape
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .relefyGlass(shape = shape)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
