package ViewModel

import Repository.UserRepository
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.indeed.IndeedData

class UserViewModel(val repository: UserRepository): ViewModel() {
    fun getFetch(query: String): LiveData<MutableList<IndeedData>>{
        return repository.getFetch(query)
    }
}