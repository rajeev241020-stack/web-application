package com.example.resume

import androidx.lifecycle.MutableLiveData
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class FirebaseRepository {
    val firebaseReference= FirebaseDatabase.getInstance()
    fun getSearch(query:String): MutableLiveData<MutableList<ResumeData>>{
        val list= MutableLiveData<MutableList<ResumeData>>()
        val Refrence=firebaseReference.getReference("ResumeData")
        val Query=Refrence.orderByChild("name").startAt(query.uppercase()).endAt(query.uppercase()+"\uf8ff")
      Query.addListenerForSingleValueEvent(object : ValueEventListener{
            override fun onCancelled(p0: DatabaseError) {

            }

            override fun onDataChange(p0: DataSnapshot) {
                    val itemList=mutableListOf<ResumeData>()
                    itemList.clear()
                    for(snap in p0.children){
                        val data=snap.getValue(ResumeData::class.java)
                        data?.let {
                            itemList.add(it)
                        }
                    }
                    list.postValue(itemList)
                }

        })
        return list
    }
}