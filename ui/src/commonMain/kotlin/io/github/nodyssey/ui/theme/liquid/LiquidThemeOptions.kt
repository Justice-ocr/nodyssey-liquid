package io.github.nodyssey.ui.theme.liquid

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import io.github.nodyssey.ui.resources.Res
import io.github.nodyssey.ui.resources.liquid_animation
import io.github.nodyssey.ui.resources.liquid_animation_hint
import io.github.nodyssey.ui.resources.liquid_listen
import io.github.nodyssey.ui.resources.liquid_sound
import io.github.nodyssey.ui.resources.liquid_sound_hint
import io.github.nodyssey.ui.resources.liquid_volume
import io.github.plaza.designsys.settings.SettingsItem
import org.jetbrains.compose.resources.stringResource
import kotlin.math.roundToInt

@Composable
internal fun liquidThemeItems(
    enabled: Boolean,
    soundEnabled: Boolean,
    volume: Float,
    onEnabledChange: (Boolean) -> Unit,
    onSoundChange: (Boolean) -> Unit,
    onVolumeChange: (Float) -> Unit,
): List<SettingsItem> {
    val controller = LocalLiquidReveal.current
    var slider by remember(volume) { mutableFloatStateOf(volume) }
    return buildList {
        add(
            SettingsItem.Toggle(
                key = "liquid-animation",
                title = stringResource(Res.string.liquid_animation),
                description = stringResource(Res.string.liquid_animation_hint),
                checked = enabled,
                onCheckedChange = onEnabledChange,
            ),
        )
        add(
            SettingsItem.Toggle(
                key = "liquid-sound",
                title = stringResource(Res.string.liquid_sound),
                description = stringResource(Res.string.liquid_sound_hint),
                checked = soundEnabled,
                onCheckedChange = onSoundChange,
            ),
        )
        if (soundEnabled) {
            add(
                SettingsItem.Slider(
                    key = "liquid-volume",
                    title = stringResource(Res.string.liquid_volume, (slider * 100).roundToInt()),
                    value = slider,
                    range = 0f..1f,
                    steps = 0,
                    onValueChange = { slider = it },
                    onValueChangeFinished = { onVolumeChange(slider) },
                ),
            )
            add(
                SettingsItem.Action(
                    key = "liquid-listen",
                    title = stringResource(Res.string.liquid_listen),
                    onClick = { controller?.previewSound() },
                    enabled = slider > 0f && controller?.busy == false,
                ),
            )
        }
    }
}
