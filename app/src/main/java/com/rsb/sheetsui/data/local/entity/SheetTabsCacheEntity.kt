package com.rsb.sheetsui.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Last known tab list for a spreadsheet. Cached so a spreadsheet that was opened before
 * still opens offline, even though the tab list itself only comes from the network.
 */
@Entity(tableName = "sheet_tabs_cache")
data class SheetTabsCacheEntity(
    @PrimaryKey val spreadsheetId: String,
    val tabsJson: String,
    val updatedAt: Long
)
