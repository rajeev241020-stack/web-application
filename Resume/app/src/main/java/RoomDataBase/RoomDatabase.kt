package RoomDataBase

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.CoroutineScope

@Database(entities = [RoomTable::class], exportSchema = false, version = 12)
abstract class RoomDataBase: RoomDatabase(){
    abstract fun getAllDao(): RoomDao
    companion object{
        @Volatile
        private var INSTANCE: RoomDataBase?=null
        fun getInstance(context: Context,Scope: CoroutineScope): RoomDataBase{
            return INSTANCE?:synchronized(this){
                val instance= Room.databaseBuilder(context.applicationContext, RoomDataBase::class.java,"RoomDB")
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE=instance
                instance
            }
        }

    }
}