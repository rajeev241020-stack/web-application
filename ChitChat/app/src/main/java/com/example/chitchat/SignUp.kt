package com.example.chitchat

import Model.UserData
import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.chitchat.databinding.ActivitySignUpBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class SignUp : AppCompatActivity() {
    private val binding: ActivitySignUpBinding by lazy {
        ActivitySignUpBinding.inflate(layoutInflater)
    }
    private lateinit var database: DatabaseReference
    private lateinit var Auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        initialization()
    binding.signUp.setOnClickListener {
        val name=binding.name.text.toString().trim()
        val email=binding.email.text.toString().trim()
        val password=binding.password.text.toString().trim()
        val number=binding.number.text.toString().trim()
        if(TextUtils.isEmpty(name) ||TextUtils.isEmpty(password) ||TextUtils.isEmpty(email) ||TextUtils.isEmpty(number)){
            if(TextUtils.isEmpty(name) ){
                binding.number.error="name is empty"
                }
            if(TextUtils.isEmpty(password) ){
                binding.number.error="name is empty"
            }
            if(TextUtils.isEmpty(number) ){
                binding.number.error="name is empty"
            }
            if(TextUtils.isEmpty(email) ){
                binding.number.error="name is empty"
            }
            }else {
            Auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val key = database.push().key!!
                    val user = UserData(key, name, email, password, number)
                    database.child(key).setValue(user).addOnSuccessListener {
                     startActivity(Intent(this@SignUp, Home_Screen::class.java))
                        finish()
                    }
                }
            }
        }

    }
    }
    fun initialization(){
        database= FirebaseDatabase.getInstance().getReference("ChatUser")
        Auth= Firebase.auth
    }
}