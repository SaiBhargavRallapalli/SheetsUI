package com.rsb.sheetsui.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.rsb.sheetsui.data.local.entity.SheetTabsCacheEntity

@Dao
interface SheetTabsCacheDao {

    @Query("SELECT * FROM sheet_tabs_cache WHERE spreadsheetId = :spreadsheetId")
    suspend fun get(spreadsheetId: String): SheetTabsCacheEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: SheetTabsCacheEntity)
}
