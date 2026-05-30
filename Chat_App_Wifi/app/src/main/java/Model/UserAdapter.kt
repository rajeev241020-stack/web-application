package Model

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.os.unregisterForAllProfilingResults
import androidx.recyclerview.widget.RecyclerView
import com.example.chat_app_wifi.Chat_Actvity
import com.example.chat_app_wifi.databinding.UserItemBinding

class UserAdapter(
    private val userList: ArrayList<User>,val onClick:(User)-> Unit) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    class UserViewHolder(val binding: UserItemBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UserViewHolder {

        val binding = UserItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return UserViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return userList.size
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {

        val user = userList[position]

        holder.binding.userName.text = user.name
        holder.itemView.setOnClickListener {
            onClick(user)
        }
    }

}