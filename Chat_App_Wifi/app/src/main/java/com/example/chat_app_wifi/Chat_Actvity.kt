package com.example.chat_app_wifi

import Model.ChatAdapter
import Model.ChatClient
import Model.ChatServer
import Model.Discover
import Model.DiscoveryManager
import Model.MessageData
import Model.User
import Model.UserAdapter
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.chat_app_wifi.databinding.ActivityChatActvityBinding
import com.example.chat_app_wifi.databinding.ActivityWifiChatActvityBinding
import java.io.File

class Chat_Actvity : AppCompatActivity() {
    private val binding: ActivityChatActvityBinding by lazy {
        ActivityChatActvityBinding.inflate(layoutInflater)
    }
    private lateinit var server: ChatServer
    private lateinit var client: ChatClient
    private lateinit var discover: Discover
    private lateinit var discoveryManager: DiscoveryManager
    private lateinit var chatAdapter: ChatAdapter
    private lateinit var userAdapter: UserAdapter
    private val userList = ArrayList<User>()
    private var isBroadcastStarted = false
    private var isSending = false
    var selectedIp: String? = null
    private val messageList = ArrayList<MessageData>()
    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
initialization()
        val data=intent.getSerializableExtra("object",User::class.java)
        selectedIp=data?.ip
        binding.chatRecyclerView.layoutManager = LinearLayoutManager(this)
        chatAdapter = ChatAdapter(messageList)
        binding.chatRecyclerView.adapter = chatAdapter
        binding.sendButton.setOnClickListener {

            if (isSending) return@setOnClickListener
            isSending = true

            val message = binding.messageEditText.text.toString()

            val ip = selectedIp

            if (ip == null) {
                Toast.makeText(this, "Select user first", Toast.LENGTH_SHORT).show()
                isSending = false
                return@setOnClickListener
            }

            client.sendMessage(ip, message)
            binding.messageEditText.text.clear()

            isSending = false
        }
        setupServer()
        loadChatHistory()
    }
    private fun setupServer() {

        server.startServer { message ->

            runOnUiThread {

                messageList.add(MessageData(message))
                chatAdapter.notifyItemInserted(messageList.size - 1)

                binding.chatRecyclerView.scrollToPosition(messageList.size - 1)

                saveChat(message)
            }
        }
    }
    private fun saveChat(message: String) {
        val file = File(filesDir, "chat_history.txt")
        file.appendText("$message\n")
    }

    private fun loadChatHistory() {

        val file = File(filesDir, "chat_history.txt")

        if (file.exists()) {

            file.readLines().forEach {
                messageList.add(MessageData(it))
            }
            chatAdapter.notifyDataSetChanged()
        }
    }
    private fun initialization() {
        discover = Discover()
        discoveryManager = DiscoveryManager()
        server = ChatServer()
        client = ChatClient()
    }

}