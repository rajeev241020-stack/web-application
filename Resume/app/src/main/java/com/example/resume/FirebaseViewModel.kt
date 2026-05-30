package com.example.resume

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.room.Query

class FirebaseViewModel(val repository: FirebaseRepository): ViewModel(){
    fun getSearch(query: String): LiveData<MutableList<ResumeData>>{
        return repository.getSearch(query)
    }

}