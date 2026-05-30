package RoomDataBase

import android.app.Application
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob

class RoomApplication: Application() {
    val ApplicationScope= CoroutineScope(SupervisorJob())
    val ApplicationDatbase by lazy { RoomDataBase.getInstance(this,ApplicationScope) }
    val ApplicationRepository by lazy { RoomRepository(ApplicationDatbase.getAllDao()) }
}