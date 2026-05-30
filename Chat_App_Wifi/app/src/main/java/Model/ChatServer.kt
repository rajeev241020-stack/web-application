package Model

import android.util.Log
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.ServerSocket
class ChatServer {

    fun startServer(onMessage: (String) -> Unit) {

        Thread {

            try {

                val serverSocket = ServerSocket(8888)

                while (true) {

                    val socket = serverSocket.accept()

                    val reader = socket.getInputStream().bufferedReader()

                    val msg = reader.readLine()

                    Log.d("CHAT_SERVER", "Received: $msg")

                    onMessage(msg)

                    socket.close()
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }

        }.start()
    }
}