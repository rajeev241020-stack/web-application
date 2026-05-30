package com.example.chitchat

import Adapter.MessageAdapter
import ViewModel.ChatModel
import ViewModel.MessageModel
import ViewModel.UserModel
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.net.toUri
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.chitchat.databinding.ActivityChatBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import java.util.jar.Manifest

class Chat_Activity : AppCompatActivity() {
    private val binding: ActivityChatBinding by lazy {
        ActivityChatBinding.inflate(layoutInflater)
    }
    private lateinit var Auth: FirebaseAuth
    private lateinit var Adapter: MessageAdapter
    var currentId=""
    var id=""
    val list= mutableListOf<ChatModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        initialization()
     binding.toolBarBack.setNavigationOnClickListener {
         finish()
     }
        val name=intent.getStringExtra("name")?:""
        binding.toolBarBack.title=name
        finallyAdduser()
        binding.shareButton.setOnClickListener {
            val message=binding.chatHere.text.toString().trim()
            if(message.isNullOrEmpty()){
                return@setOnClickListener
            }
            else{
              getUserMessage(message)
                binding.chatHere.text?.clear()
            }
        }
        binding.recyclerChat.layoutManager= LinearLayoutManager(this@Chat_Activity,
            LinearLayoutManager.VERTICAL,false)
        getChatRetrieve()
          binding.toolBarBack.setOnMenuItemClickListener(object : Toolbar.OnMenuItemClickListener{
              override fun onMenuItemClick(p0: MenuItem?): Boolean {
                  when (p0?.itemId) {
                      R.id.phone -> {
                           getPhone("6299667641")

                      }

                  }
                  return true
              }
          })


    }
    fun getChatRetrieve(){
        FirebaseDatabase.getInstance().getReference("ProfileChat").child(currentId)
            .child("lastId").setValue(Firebase.auth.currentUser?.uid)
        FirebaseDatabase.getInstance().getReference("ProfileChat").child(currentId)
            .child("timeStamp").setValue(System.currentTimeMillis())
      val querys= FirebaseDatabase.getInstance().getReference("ProfileChat").child(currentId).child("message")
        querys.addValueEventListener(object : ValueEventListener{
            override fun onCancelled(p0: DatabaseError) {

            }
            override fun onDataChange(p0: DataSnapshot) {
                if(p0.exists()){
                    list.clear()
                    for(snap in p0.children){
                        val data=snap.getValue(ChatModel::class.java)
                        data?.let {
                            list.add(it)
                        }
                    }
                    Adapter= MessageAdapter(this@Chat_Activity,list)
                    binding.recyclerChat.adapter=Adapter
                    Adapter.notifyDataSetChanged()
                }
            }
        })
    }

    private fun getUserMessage(message: String) {
        val query= FirebaseDatabase.getInstance().getReference("ProfileChat").child(currentId).child("message")
        val key=query.push().key!!
        val UserMessage= MessageModel(message,Auth.currentUser!!.uid, System.currentTimeMillis(),key)
        query.push().setValue(UserMessage)
    }

    fun finallyAdduser(){
        id=intent.getStringExtra("id")?:""
        currentId=getAddUser(Auth.currentUser!!.uid,id)
        val query= FirebaseDatabase.getInstance().getReference("ProfileChat").child(currentId)
        query.get().addOnSuccessListener {
            if(it.exists()){
                return@addOnSuccessListener
            }
            val list= ArrayList<String>()
            list.add(id)
            list.add(Auth.currentUser!!.uid)
            val user= UserModel(currentId,list, System.currentTimeMillis(),"")
            query.setValue(user)
        }
    }
    fun getAddUser(user1: String,user2: String): String{
        if(user1.hashCode()>user2.hashCode()){
            return user1+"_"+user2
        }else{
            return user2+"_"+user1
        }
    }
    fun initialization(){
        Auth= Firebase.auth
    }
    fun getPhone(number:String){
        val intent= Intent(Intent.ACTION_DIAL)
        intent.data= Uri.parse("tel:$number")
    startActivity(Intent.createChooser(intent,"via phone"))
    }
    companion object{
        const val Phone_Code=34
    }


}