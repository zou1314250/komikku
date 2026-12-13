// KMK -->
package eu.kanade.domain.fork

import tachiyomi.core.common.preference.Preference
import tachiyomi.core.common.preference.PreferenceStore

/**
 * Preferences for this fork's own features ("Fork features" settings).
 *
 * Kept separate from the upstream preference classes so fork additions stay in
 * one place and do not conflict when syncing upstream changes.
 */
class ForkPreferences(
    preferenceStore: PreferenceStore,
) {

    /**
     * When enabled, opening a manga (tapping its cover anywhere) automatically
     * starts reading, exactly like tapping the Start/Resume button on the
     * manga screen, instead of waiting for a chapter to be picked.
     */
    val autoStartReadingOnOpen: Preference<Boolean> = preferenceStore.getBoolean(
        "pref_fork_auto_start_reading_on_open",
        false,
    )
}
// KMK <--
