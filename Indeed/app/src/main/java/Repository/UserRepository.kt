package Repository

import android.content.Context
import android.widget.Toast
import androidx.lifecycle.MutableLiveData
import com.example.indeed.IndeedData
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.Query
import com.google.firebase.database.ValueEventListener

class UserRepository(val context: Context) {
    val firebaseReference= FirebaseDatabase.getInstance()
    fun getFetch(query: String): MutableLiveData<MutableList<IndeedData>>{
        val list=MutableLiveData<MutableList<IndeedData>>()
        val refer=firebaseReference.getReference("IndeedStore").orderByChild("name").startAt(query).endAt(query+"\uf8ff")
        refer.addListenerForSingleValueEvent(object : ValueEventListener{
            override fun onCancelled(p0: DatabaseError) {
                Toast.makeText(context,p0.message, Toast.LENGTH_LONG).show()
            }

            override fun onDataChange(p0: DataSnapshot) {
                 val itemList=mutableListOf<IndeedData>()
                 itemList.clear()
                 for(snap in p0.children){
                     val data=snap.getValue(IndeedData::class.java)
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