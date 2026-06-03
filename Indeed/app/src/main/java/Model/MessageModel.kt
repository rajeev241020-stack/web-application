package Model

class MessageModel(
    val message: String="",
    val messageKey: String="",
    val messageId: String="",
    val messageTimeStamp: Long= System.currentTimeMillis()
)