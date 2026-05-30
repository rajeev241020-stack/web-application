package ViewModel

class UserModel(
    val currentId: String="",
    val otherId: ArrayList<String> = arrayListOf(),
    val timeStamp: Long= System.currentTimeMillis(),
    val lastId: String=""
)