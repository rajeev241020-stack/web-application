package com.orufy.browser.RoomDatabase

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow


    @Dao
    interface HistoryDao {

        @Insert
        suspend fun insert(history: HistoryEntity)

        @Update
        suspend fun update(history: HistoryEntity)

        @Query("SELECT * FROM history_table WHERE url = :url LIMIT 1")
        suspend fun getByUrl(url: String): HistoryEntity?

        @Query("SELECT * FROM history_table ORDER BY lastVisitedTime DESC")
        fun getAllHistory(): Flow<List<HistoryEntity>>

        @Query("DELETE FROM history_table")
        suspend fun clearAll()
    }