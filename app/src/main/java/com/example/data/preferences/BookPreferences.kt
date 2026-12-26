package com.example.data.preferences

import android.content.Context
import android.content.SharedPreferences
import com.example.data.model.BookmarkItem
import com.example.data.model.ReaderFontFamily
import com.example.data.model.ReaderLineSpacing
import com.example.data.model.ReadingHistoryEntry
import com.example.ui.theme.ReaderThemeMode
import org.json.JSONArray
import org.json.JSONObject

class BookPreferences(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("ar_raheeq_prefs", Context.MODE_PRIVATE)

    var hasStartedReading: Boolean
        get() = prefs.getBoolean(KEY_HAS_STARTED, false)
        set(value) = prefs.edit().putBoolean(KEY_HAS_STARTED, value).apply()

    var lastChapterId: Int
        get() = prefs.getInt(KEY_LAST_CHAPTER_ID, 1)
        set(value) = prefs.edit().putInt(KEY_LAST_CHAPTER_ID, value).apply()

    var lastPageIndex: Int
        get() = prefs.getInt(KEY_LAST_PAGE_INDEX, 0)
        set(value) = prefs.edit().putInt(KEY_LAST_PAGE_INDEX, value).apply()

    var lastReadTimestamp: Long
        get() = prefs.getLong(KEY_LAST_READ_TIMESTAMP, 0L)
        set(value) = prefs.edit().putLong(KEY_LAST_READ_TIMESTAMP, value).apply()

    var visitedPages: Set<String>
        get() = prefs.getStringSet(KEY_VISITED_PAGES, emptySet())?.toSet() ?: emptySet()
        set(value) = prefs.edit().putStringSet(KEY_VISITED_PAGES, HashSet(value)).apply()

    var themeMode: ReaderThemeMode
        get() {
            val name = prefs.getString(KEY_THEME_MODE, ReaderThemeMode.LIGHT.name)
            return try {
                ReaderThemeMode.valueOf(name ?: ReaderThemeMode.LIGHT.name)
            } catch (_: Exception) {
                ReaderThemeMode.LIGHT
            }
        }
        set(value) = prefs.edit().putString(KEY_THEME_MODE, value.name).apply()

    var fontSizeSp: Float
        get() = prefs.getFloat(KEY_FONT_SIZE_SP, 17f)
        set(value) = prefs.edit().putFloat(KEY_FONT_SIZE_SP, value.coerceIn(14f, 26f)).apply()

    var fontFamily: ReaderFontFamily
        get() {
            val name = prefs.getString(KEY_FONT_FAMILY, ReaderFontFamily.SERIF.name)
            return try {
                ReaderFontFamily.valueOf(name ?: ReaderFontFamily.SERIF.name)
            } catch (_: Exception) {
                ReaderFontFamily.SERIF
            }
        }
        set(value) = prefs.edit().putString(KEY_FONT_FAMILY, value.name).apply()

    var lineSpacing: ReaderLineSpacing
        get() {
            val name = prefs.getString(KEY_LINE_SPACING, ReaderLineSpacing.COMFORTABLE.name)
            return try {
                ReaderLineSpacing.valueOf(name ?: ReaderLineSpacing.COMFORTABLE.name)
            } catch (_: Exception) {
                ReaderLineSpacing.COMFORTABLE
            }
        }
        set(value) = prefs.edit().putString(KEY_LINE_SPACING, value.name).apply()

    var showEnglishToggle: Boolean
        get() = prefs.getBoolean(KEY_SHOW_ENGLISH, false)
        set(value) = prefs.edit().putBoolean(KEY_SHOW_ENGLISH, value).apply()

    fun getRecentHistory(): List<ReadingHistoryEntry> {
        val json = prefs.getString(KEY_RECENT_HISTORY, "[]") ?: "[]"
        val list = mutableListOf<ReadingHistoryEntry>()
        try {
            val arr = JSONArray(json)
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                list.add(
                    ReadingHistoryEntry(
                        chapterId = obj.getInt("chapterId"),
                        pageIndex = obj.getInt("pageIndex"),
                        chapterTitleUrdu = obj.optString("chapterTitleUrdu", ""),
                        pageTitleUrdu = obj.optString("pageTitleUrdu", ""),
                        visitedAtMillis = obj.optLong("visitedAtMillis", 0L)
                    )
                )
            }
        } catch (_: Exception) {
            return emptyList()
        }
        return list
    }

    fun saveRecentHistory(history: List<ReadingHistoryEntry>) {
        val arr = JSONArray()
        for (entry in history.take(MAX_HISTORY_ITEMS)) {
            val obj = JSONObject()
            obj.put("chapterId", entry.chapterId)
            obj.put("pageIndex", entry.pageIndex)
            obj.put("chapterTitleUrdu", entry.chapterTitleUrdu)
            obj.put("pageTitleUrdu", entry.pageTitleUrdu)
            obj.put("visitedAtMillis", entry.visitedAtMillis)
            arr.put(obj)
        }
        prefs.edit().putString(KEY_RECENT_HISTORY, arr.toString()).apply()
    }

    fun getBookmarks(): List<BookmarkItem> {
        val json = prefs.getString(KEY_BOOKMARKS, "[]") ?: "[]"
        val list = mutableListOf<BookmarkItem>()
        try {
            val arr = JSONArray(json)
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                list.add(
                    BookmarkItem(
                        id = obj.getString("id"),
                        chapterId = obj.getInt("chapterId"),
                        pageIndex = obj.optInt("pageIndex", (obj.optInt("pageNumber", 1) - 1).coerceAtLeast(0)),
                        chapterTitleUrdu = obj.getString("chapterTitleUrdu"),
                        pageTitleUrdu = obj.optString("pageTitleUrdu", obj.optString("pageHeading", "")),
                        snippet = obj.getString("snippet"),
                        timestamp = obj.optLong("timestamp", System.currentTimeMillis())
                    )
                )
            }
        } catch (_: Exception) {
            return emptyList()
        }
        return list
    }

    fun saveBookmarks(bookmarks: List<BookmarkItem>) {
        val arr = JSONArray()
        for (item in bookmarks) {
            val obj = JSONObject()
            obj.put("id", item.id)
            obj.put("chapterId", item.chapterId)
            obj.put("pageIndex", item.pageIndex)
            obj.put("chapterTitleUrdu", item.chapterTitleUrdu)
            obj.put("pageTitleUrdu", item.pageTitleUrdu)
            obj.put("snippet", item.snippet)
            obj.put("timestamp", item.timestamp)
            arr.put(obj)
        }
        prefs.edit().putString(KEY_BOOKMARKS, arr.toString()).apply()
    }

    fun resetReadingProgress() {
        prefs.edit()
            .putBoolean(KEY_HAS_STARTED, false)
            .putInt(KEY_LAST_CHAPTER_ID, 1)
            .putInt(KEY_LAST_PAGE_INDEX, 0)
            .putLong(KEY_LAST_READ_TIMESTAMP, 0L)
            .putStringSet(KEY_VISITED_PAGES, HashSet())
            .putString(KEY_RECENT_HISTORY, "[]")
            .apply()
    }

    companion object {
        const val MAX_HISTORY_ITEMS = 8
        private const val KEY_HAS_STARTED = "key_has_started_reading"
        private const val KEY_LAST_CHAPTER_ID = "key_last_chapter_id"
        private const val KEY_LAST_PAGE_INDEX = "key_last_page_index"
        private const val KEY_LAST_READ_TIMESTAMP = "key_last_read_timestamp"
        private const val KEY_VISITED_PAGES = "key_visited_pages"
        private const val KEY_RECENT_HISTORY = "key_recent_history"
        private const val KEY_THEME_MODE = "key_theme_mode"
        private const val KEY_FONT_SIZE_SP = "key_font_size_sp"
        private const val KEY_FONT_FAMILY = "key_font_family"
        private const val KEY_LINE_SPACING = "key_line_spacing"
        private const val KEY_SHOW_ENGLISH = "key_show_english"
        private const val KEY_BOOKMARKS = "key_bookmarks"
    }
}
