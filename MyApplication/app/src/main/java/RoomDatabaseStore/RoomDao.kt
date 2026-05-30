package RoomDatabaseStore

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
@Dao
interface RoomDao{
    @Query("SELECT * FROM Room")
    fun getAll(): Flow<List<RoomTable>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun getInsert(roomTable: RoomTable)

    @Query("UPDATE Room SET quantity=:quantity WHERE id=:id")
    suspend fun getUpdate(id: Int, quantity: Int)

    @Query("DELETE FROM Room WHERE id=:id")
    suspend fun getDelete(id: Int)

    @Query("SELECT COUNT(*) FROM Room")
    fun getCount(): LiveData<Int>

    @Query("SELECT * FROM ROOM WHERE name=:query OR email=:query")
    fun getSearch(query: String): LiveData<List<RoomTable>>
}