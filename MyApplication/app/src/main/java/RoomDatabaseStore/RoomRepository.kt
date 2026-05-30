package RoomDatabaseStore

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Hello")
class RoomRepository(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val name: String
)