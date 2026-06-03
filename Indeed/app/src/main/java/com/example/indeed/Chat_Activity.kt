package com.example.indeed

import Adapter.ChatAdapter
import Model.ChatData
import Model.MessageModel
import Model.UserViewModel
import android.os.Bundle
import android.util.Log
import android.widget.Adapter
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.indeed.databinding.ActivityChatBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.getValue

class Chat_Activity : AppCompatActivity() {
    private lateinit var binding: ActivityChatBinding
    private lateinit var Auth: FirebaseAuth
    private lateinit var database: DatabaseReference
    private lateinit var Adapter: ChatAdapter
    var id=""
    var currentId=""
    val list= ArrayList<MessageModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityChatBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initialization()
       val name=intent.getStringExtra("name")?:""
        binding.messageReceiver.setNavigationOnClickListener {
            finish()
        }
        binding.messageReceiver.title=name
         setNewUserId()

            binding.textHere.addTextChangedListener { text ->
                val message = text.toString()
                if (message.isEmpty()) {
                    return@addTextChangedListener
                }
                binding.share.setOnClickListener {
                getChatMessage(message)
                binding.textHere.text?.clear()
            }
        }
       binding.recyclerChat.layoutManager= LinearLayoutManager(this@Chat_Activity,
           LinearLayoutManager.VERTICAL,false)
        messageRetrieve()

    }

    fun messageRetrieve(){
        val refer= FirebaseDatabase.getInstance().getReference("IndeedChat").child(currentId).child("Message")
        refer.addValueEventListener(object : ValueEventListener{
            override fun onCancelled(p0: DatabaseError) {
                Toast.makeText(this@Chat_Activity,p0.message, Toast.LENGTH_LONG).show()
            }

            override fun onDataChange(p0: DataSnapshot) {
                if(p0.exists()) {
                    list.clear()
                    for (snap in p0.children) {
                     val data=snap.getValue(MessageModel::class.java)
                        data?.let {
                            list.add(it)
                        }
                    }
                    Adapter= ChatAdapter(this@Chat_Activity,list,{data->
                      deleteChat(data)
                    })
                    Adapter.registerAdapterDataObserver(object : RecyclerView.AdapterDataObserver(){
                        override fun onItemRangeInserted(positionStart: Int, itemCount: Int) {
                            binding.recyclerChat.scrollToPosition(Adapter.itemCount-1)
                        }
                    })
                    binding.recyclerChat.adapter=Adapter

                }
            }
        })
    }

    private fun getChatMessage(message: String) {
        database.child(currentId).child("timeStamp").setValue(System.currentTimeMillis())
        database.child(currentId).child("lastId").setValue(Auth.currentUser?.uid)
        val messageRefer=database.child(currentId).child("Message")
        val refer=messageRefer.push()
        val key=refer.key!!
        val messageUser= MessageModel(message,key,Auth.currentUser!!.uid, System.currentTimeMillis())
        refer.setValue(messageUser)
    }

    fun setNewUserId(){
       id=intent.getStringExtra("id",)?:""
        val uid=Auth.currentUser?.uid?:return
        currentId=CreateNewUser(id,uid)
        val refer=database.child(currentId)
        refer.get().addOnSuccessListener {task->
            if(task.exists()){
                return@addOnSuccessListener
            }
            val list= ArrayList<String>()
            list.add(uid)
            list.add(id)
            val user= UserViewModel(currentId,list, System.currentTimeMillis(),"")
            refer.setValue(user)
        }
    }
    fun CreateNewUser(user1: String,user2: String): String{
        if(user1.hashCode()<user2.hashCode()){
            return user1+"_"+user2
        }
        else{
            return  user2+"_"+user1
        }
    }
    fun initialization(){
        Auth= Firebase.auth
        database= FirebaseDatabase.getInstance().getReference("IndeedChat")
    }

    fun deleteChat(id: MessageModel) {
        val key = id.messageKey
        FirebaseDatabase.getInstance().getReference("IndeedChat").child(currentId).child("Message")
            .child(key)
            .removeValue()
    }
}