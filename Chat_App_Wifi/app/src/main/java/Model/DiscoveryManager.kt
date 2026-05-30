package Model
import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.InetAddress

class DiscoveryManager {

    fun sendBroadcast(username: String) {

        Thread {

            try {

                val socket = DatagramSocket()

                socket.broadcast = true

                while (true) {

                    val data = username.toByteArray()

                    val packet = DatagramPacket(
                        data,
                        data.size,
                        InetAddress.getByName("255.255.255.255"),
                        8888
                    )

                    socket.send(packet)

                    Thread.sleep(3000)
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }

        }.start()
    }
}