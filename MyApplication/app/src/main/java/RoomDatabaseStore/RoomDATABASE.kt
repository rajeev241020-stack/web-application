package RoomDatabaseStore

import androidx.room.Dao
import androidx.room.Query

@Dao
interface RoomDATABASE {
    @Query("SELECT * FROM Hello")
}