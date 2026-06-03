package Adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.indeed.Chat_Activity
import com.example.indeed.IndeedData
import com.example.indeed.R

class UserAdapter(val context: Context,var arrayContact: MutableList<IndeedData>): RecyclerView.Adapter<UserAdapter.ViewHolder>() {
    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val name=itemView.findViewById<TextView>(R.id.userName)
        val address=itemView.findViewById<TextView>(R.id.user_address)
    }

    override fun onCreateViewHolder(p0: ViewGroup, p1: Int): ViewHolder {
        val view= LayoutInflater.from(context).inflate(R.layout.user_layout,p0,false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(p0: ViewHolder, p1: Int) {
        val url=arrayContact[p1]
        p0.name.text=url.name?:""
        p0.address.text=url.address?:""
        p0.itemView.setOnClickListener {
            val intent = Intent(p0.itemView.context, Chat_Activity::class.java)
            intent.putExtra("id",url.id)
            intent.putExtra("name",url.name)
            ContextCompat.startActivity(p0.itemView.context, intent, null)
        }
    }
    fun getAdapter(list: MutableList<IndeedData>){
        this.arrayContact=list
        notifyDataSetChanged()
    }

    override fun getItemCount(): Int {
        return arrayContact.size
    }
}