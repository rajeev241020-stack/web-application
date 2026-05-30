package RoomDataBase

import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.room.Query
import androidx.room.Room
import androidx.room.util.query
import kotlinx.coroutines.flow.Flow

class RoomRepository(val Dao: RoomDao) {
    val readData: Flow<List<RoomTable>> = Dao.getAll()

     val readSum: LiveData<Int> =Dao.getSum()
    val readCount: LiveData<Int> = Dao.getCount()
    suspend fun getInsert(Table: RoomTable) {
        Dao.getInsert(Table)
    }

    suspend fun getUpdate(id: Int, quantity: Int) {
        Dao.getUpdate(id, quantity)
    }

    suspend fun getDelete(id: Int) {
        Dao.getDelete(id)
    }

    fun readSearch(query: String): Flow<List<RoomTable>> {
        return Dao.getSearch(query)
    }
}