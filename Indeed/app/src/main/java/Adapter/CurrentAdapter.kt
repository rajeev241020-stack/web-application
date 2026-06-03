package Adapter


import Model.UserViewModel
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.core.os.persistableBundleOf
import androidx.recyclerview.widget.RecyclerView
import com.example.indeed.Chat_Activity
import com.example.indeed.IndeedData
import com.example.indeed.R
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.database.FirebaseDatabase

class CurrentAdapter(val context: Context,var arrayContact: MutableList<UserViewModel>): RecyclerView.Adapter<CurrentAdapter.ViewHolder>() {
    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val name=itemView.findViewById<TextView>(R.id.userName)
        val lastMessage=itemView.findViewById<TextView>(R.id.user_last_message)
        val messageTime=itemView.findViewById<TextView>(R.id.messageTime)
    }

    override fun onCreateViewHolder(p0: ViewGroup, p1: Int): ViewHolder {
        val view= LayoutInflater.from(context).inflate(R.layout.layout_current_user,p0,false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(p0: ViewHolder, p1: Int) {
        val url=arrayContact[p1]
        val currentId = Firebase.auth.currentUser?.uid
        val otherId = url.otherId.firstOrNull { it != currentId } ?: return

        FirebaseDatabase.getInstance()
            .getReference("IndeedStore")
            .child(otherId)
            .get()
            .addOnSuccessListener { snapshot ->
                if (snapshot.exists()) {
                    p0.name.text =
                        snapshot.child("name").getValue(String::class.java) ?: "Unknown"
                } else {
                    p0.name.text = "Unknown"
                }
            }
            .addOnFailureListener {
                p0.name.text = "Unknown"
            }
        FirebaseDatabase.getInstance().getReference("IndeedChat").child(url.currentId).child("Message").limitToLast(1).get().addOnSuccessListener {
            if(it.exists()){
                for(snap in it.children){
                    p0.lastMessage.text=snap.child("message").value as? String?:""
                }
            }
        }
        val time=url.timeStamp
        val date=java.text.SimpleDateFormat("hh:mm a",java.util.Locale.getDefault())
        p0.messageTime.text=date.format(java.util.Date(time))
        p0.itemView.setOnClickListener {
            val intent = Intent(p0.itemView.context, Chat_Activity::class.java)
            intent.putExtra("id", otherId)
            intent.putExtra("name", p0.name.text)
            ContextCompat.startActivity(context, intent, null)
        }
    }

    override fun getItemCount(): Int {
        return arrayContact.size
    }
}