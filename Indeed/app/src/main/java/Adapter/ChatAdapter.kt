package Adapter

import Model.ChatData
import Model.MessageModel
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.indeed.R
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

class ChatAdapter(val context: Context, val arrayList: ArrayList<MessageModel>, val Delete:( MessageModel)-> Unit): RecyclerView.Adapter<ChatAdapter.ViewHolder>(){
    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
       val receiverContainer=itemView.findViewById<LinearLayout>(R.id.layout_receiver)
        val senderContainer=itemView.findViewById<LinearLayout>(R.id.layout_sender)
        val reciver=itemView.findViewById<TextView>(R.id.receiver)
        val sender=itemView.findViewById<TextView>(R.id.sender)
        val timeSender=itemView.findViewById<TextView>(R.id.chat_time_sender)
        val timeReceiver=itemView.findViewById<TextView>(R.id.chat_time_receiver)
        val deleteReceiver=itemView.findViewById<ImageView>(R.id.delete_receiver)
        val deleteSender=itemView.findViewById<ImageView>(R.id.delete_sender)
    }

    override fun onCreateViewHolder(p0: ViewGroup, p1: Int): ViewHolder {
    val view= LayoutInflater.from(context).inflate(R.layout.layout_chat,p0,false)
    return ViewHolder(view)
    }
    override fun onBindViewHolder(p0: ViewHolder, p1: Int) {
        val url=arrayList[p1]
        val time=url.messageTimeStamp
        if(url.messageId!= Firebase.auth.currentUser?.uid){
            p0.reciver.text=url.message?:""
            p0.receiverContainer.visibility= View.VISIBLE
            p0.senderContainer.visibility= View.GONE
            val date=java.text.SimpleDateFormat("hh:mm a",java.util.Locale.getDefault())
            p0.timeReceiver.text=date.format(java.util.Date(time))
            p0.receiverContainer.setOnLongClickListener {
                p0.reciver.visibility= View.GONE
                p0.timeReceiver.visibility= View.GONE
                p0.deleteReceiver.visibility= View.VISIBLE
                true
            }
            p0.deleteReceiver.setOnClickListener {
                Delete(url)
            }
        }
        else{
            p0.sender.text=url.message
            p0.senderContainer.visibility= View.VISIBLE
            p0.receiverContainer.visibility= View.GONE
            val date=java.text.SimpleDateFormat("hh:mm a",java.util.Locale.getDefault())
            p0.timeSender.text=date.format(java.util.Date(time))
            p0.senderContainer.setOnLongClickListener {
                p0.sender.visibility= View.GONE
                p0.timeSender.visibility=View.GONE
                p0.deleteSender.visibility= View.VISIBLE
                true
            }
            p0.deleteSender.setOnClickListener {
                Delete(url)
            }
        }
    }
    override fun getItemCount(): Int {
        return arrayList.size
    }
}