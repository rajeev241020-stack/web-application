package Model

import java.net.DatagramPacket
import java.net.DatagramSocket

class Discover {

    fun startListening(onUserFound: (String) -> Unit) {

        Thread {
            try {

                val socket = DatagramSocket(8888)

                while (true) {

                    val buffer = ByteArray(256)

                    val packet = DatagramPacket(buffer, buffer.size)

                    socket.receive(packet)

                    val message = String(packet.data, 0, packet.length)
                    println(message)
                    onUserFound(message)
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }.start()
    }

}