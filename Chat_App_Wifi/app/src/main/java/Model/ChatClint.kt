package Model
import android.util.Log
import java.io.PrintWriter
import java.net.Socket


    class ChatClient {

        fun sendMessage(ip: String, message: String) {

            Thread {
                try {

                    val socket = Socket(ip, 8888)
                    val writer = socket.getOutputStream().bufferedWriter()

                    writer.write(message)
                    writer.newLine()
                    writer.flush()

                    socket.close()

                } catch (e: Exception) {
                    e.printStackTrace()
                    Log.e("CHAT_CLIENT", "Error: ${e.message}")
                }

            }.start()
        }
    }