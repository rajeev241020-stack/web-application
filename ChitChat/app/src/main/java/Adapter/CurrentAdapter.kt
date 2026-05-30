package Adapter

import ViewModel.ChatModel
import ViewModel.MessageModel
import ViewModel.UserModel
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat

import androidx.recyclerview.widget.RecyclerView
import com.example.chitchat.Chat_Activity
import com.example.chitchat.R
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.database.FirebaseDatabase

class CurrentAdapter(val context: Context,val arrayContact: MutableList<UserModel>): RecyclerView.Adapter<CurrentAdapter.ViewHolder>() {
    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val name=itemView.findViewById<TextView>(R.id.user_name)
        val lastMessage=itemView.findViewById<TextView>(R.id.user_lastMessage)
        val messageTime=itemView.findViewById<TextView>(R.id.user_messageTime)

    }

    override fun onCreateViewHolder(p0: ViewGroup, p1: Int): ViewHolder {
        val view= LayoutInflater.from(context).inflate(R.layout.current_layout,p0,false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val model = arrayContact[position]
            val currentUser = Firebase.auth.currentUser?.uid ?: return
            val otherUserId = model.otherId.first{ it != currentUser }
        FirebaseDatabase.getInstance()
            .getReference("ChatUser")
            .child(otherUserId)
            .get()
            .addOnSuccessListener { dataSnapshot ->

                if (dataSnapshot.exists()) {

                    val username = dataSnapshot
                        .child("name")
                        .getValue(String::class.java)

                    holder.name.text =
                        username ?: "Unknown user"

                } else {

                    holder.name.text = "Unknown user"
                }
            }
            FirebaseDatabase.getInstance().getReference("ProfileChat")
                .child(model.currentId)
                .child("message")
                .limitToLast(1)
                .get()
                .addOnSuccessListener { snapshot ->
                    if (holder.adapterPosition == position) {
                        val lastChild = snapshot.children.firstOrNull()
                        val message = lastChild?.child("message")?.value as? String ?: ""
                        holder.lastMessage.text = message
                    }
                }
            val time = model.timeStamp
            val formatter = java.text.SimpleDateFormat("hh:mm a", java.util.Locale.getDefault())
            holder.messageTime.text = formatter.format(java.util.Date(time))

           holder.itemView.setOnClickListener {
              val intent= Intent(context, Chat_Activity::class.java)
               intent.putExtra("name",holder.name.text)
               intent.putExtra("id",otherUserId)
               ContextCompat.startActivity(holder.itemView.context, intent,null)

           }
    }

    override fun getItemCount(): Int {
        return arrayContact.size
    }
}