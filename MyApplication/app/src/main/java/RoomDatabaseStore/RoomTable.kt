package RoomDatabaseStore

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Room")
data class RoomTable(
    @PrimaryKey(autoGenerate =true)
    val id: Int=0,
    val name: String,
    val gender: String,
    val dob: String,
    val email: String,
    val password: String,
    val quantity: Int=1
)