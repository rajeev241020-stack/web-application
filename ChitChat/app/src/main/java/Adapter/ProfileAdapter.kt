package Adapter

import Model.UserData
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.chitchat.Chat_Activity
import com.example.chitchat.R

class ProfileAdapter(val context: Context,val arrayContact: MutableList<UserData>): RecyclerView.Adapter<ProfileAdapter.ViewHolder>() {
    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val name=itemView.findViewById<TextView>(R.id.user_name)
        val email=itemView.findViewById<TextView>(R.id.user_email)
    }

    override fun onCreateViewHolder(p0: ViewGroup, p1: Int): ViewHolder {
        val view= LayoutInflater.from(context).inflate(R.layout.user_profile_layout,p0,false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(p0: ViewHolder, p1: Int) {
        val url=arrayContact[p1]
        p0.name.text=url.name?:""
        p0.email.text=url.email?:""
        p0.itemView.setOnClickListener {
            val position=p0.bindingAdapterPosition
            if(position!= RecyclerView.NO_POSITION){
                val intent= Intent(p0.itemView.context, Chat_Activity::class.java)
                intent.putExtra("name",url.name)
                intent.putExtra("id",url.key)
                ContextCompat.startActivity(context,intent,null)
            }
        }
    }

    override fun getItemCount(): Int {
        return arrayContact.size
    }
}