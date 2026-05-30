package com.example.resume

import RoomDataBase.RoomTable
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class RoomAdapter(val context: Context,val onClick:(ViewHolder,RoomTable)->Unit): RecyclerView.Adapter<RoomAdapter.ViewHolder>() {
    var arrayContact: List<RoomTable> =emptyList()
    inner class ViewHolder(item: View): RecyclerView.ViewHolder(item){
        val name=item.findViewById<TextView>(R.id.name_title)
        val email=item.findViewById<TextView>(R.id.email_title)
        val increment=item.findViewById<ImageView>(R.id.increment_button)
        val decrement=item.findViewById<ImageView>(R.id.decrement_button)
        val quantity=item.findViewById<TextView>(R.id.quantity_text)
    }

    override fun onCreateViewHolder(p0: ViewGroup, p1: Int): ViewHolder {
      val view= LayoutInflater.from(context).inflate(R.layout.room_layout,p0,false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(p0: ViewHolder, p1: Int) {
        val url=arrayContact[p1]
        p0.name.text=url.name
        p0.email.text=url.email
       onClick(p0,url)
        p0.itemView.setOnClickListener {
            ContextCompat.startActivity(p0.itemView.context, Intent(p0.itemView.context,
                Home_Activity::class.java),null)
        }
    }

    override fun getItemCount(): Int {
        return arrayContact.size
    }
    fun getAdapter(list: List<RoomTable>){
        this.arrayContact=list
        notifyDataSetChanged()
    }
}