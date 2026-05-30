package ViewModel

import com.google.firebase.Timestamp

class MessageModel(
    val message: String="",
    val messageId: String="",
    val messageTimestamp: Long= System.currentTimeMillis(),
    val messageKey: String=""
) {
}