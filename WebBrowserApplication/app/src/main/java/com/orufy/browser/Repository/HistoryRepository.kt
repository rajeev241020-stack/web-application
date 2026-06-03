package com.orufy.browser.Repository

import com.orufy.browser.RoomDatabase.HistoryDao
import com.orufy.browser.RoomDatabase.HistoryEntity

class HistoryRepository(
    private val dao: HistoryDao
) {

    suspend fun insertOrUpdate(
        url: String,
        title: String
    ) {

        val existing = dao.getByUrl(url)

        if (existing != null) {

            dao.update(
                existing.copy(
                    title = if (title.isNotBlank()) title else existing.title,
                    visitCount = existing.visitCount + 1,
                    lastVisitedTime = System.currentTimeMillis()
                )
            )

        } else {

            dao.insert(
                HistoryEntity(
                    url = url,
                    title = title,
                    visitCount = 1,
                    lastVisitedTime = System.currentTimeMillis()
                )
            )
        }
    }

    fun getHistory() = dao.getAllHistory()

    suspend fun clear() {
        dao.clearAll()
    }
}