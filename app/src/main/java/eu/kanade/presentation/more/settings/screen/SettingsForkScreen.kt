// KMK -->
package eu.kanade.presentation.more.settings.screen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember
import eu.kanade.domain.fork.ForkPreferences
import eu.kanade.presentation.more.settings.Preference
import kotlinx.collections.immutable.persistentListOf
import tachiyomi.i18n.kmk.KMR
import tachiyomi.presentation.core.i18n.stringResource
import uy.kohesive.injekt.Injekt
import uy.kohesive.injekt.api.get

/**
 * Settings for this fork's own features ("Fork features").
 */
object SettingsForkScreen : SearchableSettings {
    @Suppress("unused")
    private fun readResolve(): Any = SettingsForkScreen

    @Composable
    @ReadOnlyComposable
    override fun getTitleRes() = KMR.strings.pref_category_fork_features

    @Composable
    override fun getPreferences(): List<Preference> {
        val forkPreferences = remember { Injekt.get<ForkPreferences>() }

        return listOf(
            Preference.PreferenceGroup(
                title = stringResource(KMR.strings.pref_category_fork_features),
                preferenceItems = persistentListOf(
                    Preference.PreferenceItem.SwitchPreference(
                        preference = forkPreferences.autoStartReadingOnOpen,
                        title = stringResource(KMR.strings.pref_fork_auto_start_reading_on_open),
                        subtitle = stringResource(KMR.strings.pref_fork_auto_start_reading_on_open_summary),
                    ),
                ),
            ),
        )
    }
}
// KMK <--
