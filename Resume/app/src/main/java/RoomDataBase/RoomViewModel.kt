package RoomDataBase

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class RoomViewModel(val repository: RoomRepository): ViewModel() {
        val readData: LiveData<List<RoomTable>> =repository.readData.asLiveData()
    val readSum: LiveData<Int> =repository.readSum
    val readCount: LiveData<Int> =repository.readCount
    fun getInsert(Table: RoomTable) {
        viewModelScope.launch {
            repository.getInsert(Table)
        }
    }

    fun getUpdate(id: Int, quantity: Int) {
        viewModelScope.launch {
            repository.getUpdate(id, quantity)
        }
    }

    fun getDelete(id: Int) {
        viewModelScope.launch {
            repository.getDelete(id)
        }
    }

    fun getSearch(query: String): LiveData<List<RoomTable>>{

          return  repository.readSearch(query).asLiveData()
    }

}
    class RoomViewModelFactory(val repository: RoomRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(RoomViewModel::class.java)) {
                return RoomViewModel(repository) as T
            } else {
                throw IllegalArgumentException("UnKnow ViewModel Class")
            }
        }
    }
