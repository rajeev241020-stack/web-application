package ViewModel

import Model.UserData
import Repository.ProfileRepository
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ProfileViewModel(val repository: ProfileRepository): ViewModel() {
    fun getRetrieve(): LiveData<MutableList<UserData>>{
        return repository.getRetrieve()
    }
}