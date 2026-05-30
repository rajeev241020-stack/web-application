package Adapter

import ViewModel.ChatModel
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView

import androidx.recyclerview.widget.RecyclerView
import com.example.chitchat.R
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

class MessageAdapter(val context: Context,val arrayContact: MutableList<ChatModel>): RecyclerView.Adapter<MessageAdapter.ViewHolder>() {
    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val leftConatiner=itemView.findViewById<LinearLayout>(R.id.left_container)
        val leftChat=itemView.findViewById<TextView>(R.id.left_chat)
        val rightConatiner=itemView.findViewById<LinearLayout>(R.id.right_container)
        val rightChat=itemView.findViewById<TextView>(R.id.right_chat)
        val leftTime=itemView.findViewById<TextView>(R.id.left_message_time)
        val rightTime=itemView.findViewById<TextView>(R.id.right_message_time)
    }

    override fun onCreateViewHolder(p0: ViewGroup, p1: Int): ViewHolder {
     val view= LayoutInflater.from(context).inflate(R.layout.message_layout,p0,false)
     return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, p1: Int) {
        val model=arrayContact[p1]
        val currentUser= Firebase.auth.currentUser?.uid
        if(model.id==currentUser){
            holder.leftConatiner.visibility= View.VISIBLE

            val time=model.timeStamp
            val date=java.text.SimpleDateFormat("hh:mm a",java.util.Locale.getDefault())
            holder.leftTime.text=date.format(java.util.Date(time))
            holder.leftChat.text=model.message?:""
            holder.rightConatiner.visibility= View.GONE
        }
        else{
            holder.leftConatiner.visibility= View.GONE

            val time=model.timeStamp
            val date=java.text.SimpleDateFormat("hh:mm a",java.util.Locale.getDefault())
            holder.rightTime.text=date.format(java.util.Date(time))
            holder.rightConatiner.visibility= View.VISIBLE
            holder.rightChat.text=model.message?:""
        }
    }

    override fun getItemCount(): Int {
        return arrayContact.size
    }
}