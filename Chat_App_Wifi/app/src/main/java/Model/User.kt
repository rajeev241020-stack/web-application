package Model

import java.io.Serializable


data class User(
    val name: String,
    val ip: String
): Serializable