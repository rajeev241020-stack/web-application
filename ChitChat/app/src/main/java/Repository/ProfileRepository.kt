package Repository

import Model.UserData
import android.content.Context
import android.widget.Toast
import androidx.lifecycle.MutableLiveData
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class ProfileRepository(val context: Context) {
    val firebaseReference= FirebaseDatabase.getInstance()
    fun getRetrieve(): MutableLiveData<MutableList<UserData>>{
        val list= MutableLiveData<MutableList<UserData>>()
        val reference=firebaseReference.getReference("ChatUser")
        reference.addValueEventListener(object : ValueEventListener{
            override fun onCancelled(p0: DatabaseError) {
                Toast.makeText(context,p0.message, Toast.LENGTH_LONG).show()
            }

            override fun onDataChange(p0: DataSnapshot) {
               val itemList=mutableListOf<UserData>()
                itemList.clear()
                if(p0.exists()){
                    for (snap in p0.children){
                        val data=snap.getValue(UserData::class.java)
                        data?.let {
                            itemList.add(data)
                        }
                    }
                    list.postValue(itemList)
                }
            }
        })
        return list

    }
}