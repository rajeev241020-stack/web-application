package com.example.resume

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.firebase.ui.database.FirebaseRecyclerAdapter
import com.firebase.ui.database.FirebaseRecyclerOptions
import com.google.firebase.FirebaseOptions

class FirebaseAdapter(val context: Context,val options: FirebaseRecyclerOptions<ResumeData>,val CallBack:(ViewHolder, ResumeData)-> Unit):
    FirebaseRecyclerAdapter<ResumeData, FirebaseAdapter.ViewHolder>(options) {
    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val name=itemView.findViewById<TextView>(R.id.name_title)
        val email=itemView.findViewById<TextView>(R.id.email_title)
        val increment=itemView.findViewById<ImageView>(R.id.increment_button)
        val decriment=itemView.findViewById<ImageView>(R.id.decrement_button)
        val quantityt=itemView.findViewById<TextView>(R.id.quantity_text)
    }

    override fun onCreateViewHolder(p0: ViewGroup, p1: Int): ViewHolder {
      val view= LayoutInflater.from(context).inflate(R.layout.room_layout,p0,false)
      return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, p1: Int, p2: ResumeData) {
        val url=p2
        holder.name.text=url.name
           holder.email.text= url.email?:""
           holder.quantityt.text=url.quantity.toString()
        val position=holder.bindingAdapterPosition
        if(position!= RecyclerView.NO_POSITION){
            CallBack(holder,url)
        }
    }
}