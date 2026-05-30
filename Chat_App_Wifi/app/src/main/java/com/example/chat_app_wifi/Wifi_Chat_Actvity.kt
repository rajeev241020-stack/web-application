package com.example.chat_app_wifi

import Model.ChatAdapter
import Model.ChatClient
import Model.ChatServer
import Model.Discover
import Model.DiscoveryManager
import Model.MessageData
import Model.User
import Model.UserAdapter
import Model.UserData
import android.R.attr.name
import android.content.Intent
import android.net.wifi.WifiManager
import android.os.Bundle
import android.text.format.Formatter
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.chat_app_wifi.databinding.ActivityWifiChatActvityBinding
import java.io.File

class Wifi_Chat_Actvity : AppCompatActivity() {

    private val binding by lazy {
        ActivityWifiChatActvityBinding.inflate(layoutInflater)
    }

    private lateinit var discover: Discover
    private lateinit var discoveryManager: DiscoveryManager
    private lateinit var userAdapter: UserAdapter

    private val userList = ArrayList<User>()
    private var isBroadcastStarted = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        initialization()
        setupUI()
        setupDiscovery()
    }

    private fun setupUI() {

        binding.userRecyclerView.layoutManager = LinearLayoutManager(this)

        userAdapter = UserAdapter(userList) { user ->
            val intent = Intent(this, Chat_Actvity::class.java)
            intent.putExtra("object", user)
            startActivity(intent)
            Toast.makeText(this, "Chat with ${user.name}", Toast.LENGTH_SHORT).show()
        }

        binding.userRecyclerView.adapter = userAdapter
        binding.visibilityButton.setOnClickListener {

            val name = binding.userNameEditText.text.toString()

            if (name.isEmpty()) {
                Toast.makeText(this, "Enter name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!isBroadcastStarted) {

                val wifiManager =
                    applicationContext.getSystemService(WIFI_SERVICE) as WifiManager

                val ip = Formatter.formatIpAddress(
                    wifiManager.connectionInfo.ipAddress
                )

                discoveryManager.sendBroadcast("$name|$ip")

                isBroadcastStarted = true
                Toast.makeText(this, "You are visible", Toast.LENGTH_SHORT).show()
            }
        }
    }
    private fun setupDiscovery() {

        discover.startListening { data ->

            runOnUiThread {

                val parts = data.split("|")

                if (parts.size == 2) {

                    val name = parts[0]
                    val ip = parts[1]

                    if (userList.none { it.ip == ip }) {

                        userList.add(User(name, ip))
                        userAdapter.notifyItemInserted(userList.size - 1)
                    }
                }
            }
        }
    }
    private fun initialization() {
        discover = Discover()
        discoveryManager = DiscoveryManager()
    }
}