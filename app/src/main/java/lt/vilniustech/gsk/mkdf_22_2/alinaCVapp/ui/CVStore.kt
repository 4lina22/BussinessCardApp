package lt.vilniustech.gsk.mkdf_22_2.alinaCVapp.ui

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.cvDataStore by preferencesDataStore(name = "cv_store")
private val CV_LIST = stringPreferencesKey("cv_entries")

object CVStore {

    private const val SEP = "|;|"

    fun entriesFlow(context: Context): Flow<List<String>> =
        context.cvDataStore.data.map { prefs ->
            prefs[CV_LIST]?.split(SEP)?.filter { it.isNotBlank() } ?: emptyList()
        }

    suspend fun addEntry(context: Context, text: String) {
        val cleaned = text.trim()
        if (cleaned.isBlank()) return

        context.cvDataStore.edit { prefs ->
            val existing = prefs[CV_LIST]?.split(SEP)?.filter { it.isNotBlank() } ?: emptyList()
            prefs[CV_LIST] = (existing + cleaned).joinToString(SEP)
        }
    }

    suspend fun removeEntry(context: Context, index: Int) {
        context.cvDataStore.edit { prefs ->
            val existing = prefs[CV_LIST]?.split(SEP)?.filter { it.isNotBlank() } ?: emptyList()
            if (index in existing.indices) {
                prefs[CV_LIST] = (existing.toMutableList().apply { removeAt(index) })
                    .joinToString(SEP)
            }
        }
    }
}
