package com.example.indeed

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextUtils
import android.text.TextWatcher
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.indeed.databinding.ActivitySignUpBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class Sign_Up : AppCompatActivity() {
    private val binding: ActivitySignUpBinding by lazy {
        ActivitySignUpBinding.inflate(layoutInflater)
    }
    private lateinit var Auth: FirebaseAuth
    private lateinit var database: DatabaseReference
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        supportActionBar?.hide()
        initialization()
        addTextChangeListener()
        binding.submit.setOnClickListener {
            val name = binding.name.text.toString().trim()
            val email = binding.email.text.toString().trim()
            val password = binding.password.text.toString().trim()
            val number = binding.phone.text.toString().trim()
            val address = binding.address.text.toString().trim()
            val day = binding.date.text.toString().trim()
            val month = binding.month.text.toString().trim()
            val year = binding.year.text.toString().trim()

            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(email) || TextUtils.isEmpty(password) || TextUtils.isEmpty(
                    number
                ) || TextUtils.isEmpty(address)
            ) {
                if (TextUtils.isEmpty(name)) {
                    binding.name.error = "name empty"
                }
                if (TextUtils.isEmpty(email)) {
                    binding.email.error = "email empty"
                }
                if (TextUtils.isEmpty(password)) {
                    binding.password.error = "password empty"
                }
                if (TextUtils.isEmpty(number)) {
                    binding.phone.error = "number empty"
                }
                if (TextUtils.isEmpty(address)) {
                    binding.address.error = "address empty"
                }
            } else {
                Auth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(this) { task ->
                        if (task.isSuccessful) {
                            val key = database.push().key!!
                            val map = HashMap<String, Any>()
                            map["name"] = name
                            map["email"] = email
                            map["password"] = password
                            map["number"] = number
                            map["address"] = address
                            val User = IndeedData(
                                key,
                                name.lowercase(),
                                email,
                                password,
                                number,
                                address,
                                dob = "${day + "/" + month + "/" + year}"
                            )
                            database.child(key).setValue(User).addOnSuccessListener {
                                startActivity(Intent(this@Sign_Up, Home_Screen::class.java))
                                finish()
                                Toast.makeText(this@Sign_Up, "set data", Toast.LENGTH_LONG).show()
                            }.addOnFailureListener {
                                Toast.makeText(this@Sign_Up, "not set data", Toast.LENGTH_LONG)
                                    .show()
                            }
                        }
                    }
            }


        }
    }
    fun initialization() {
        Auth = Firebase.auth
        database = FirebaseDatabase.getInstance().getReference("IndeedStore")
    }
    fun addTextChangeListener(){
        binding.date.addTextChangedListener(TextSwitch(binding.date))
        binding.month.addTextChangedListener(TextSwitch(binding.month))
        binding.year.addTextChangedListener(TextSwitch(binding.year))
    }
    inner class TextSwitch(val view: View): TextWatcher{
        override fun afterTextChanged(p0: Editable?) {
          val query=p0.toString()
            when(view.id){
                R.id.date->{
                    if(query.length==2){
                        binding.month.requestFocus()
                    }
                }
                R.id.month->{
                    if(query.length==2){
                        binding.year.requestFocus()
                    }
                    else if(query.isEmpty()){
                        binding.date.requestFocus()
                    }
                }
                R.id.year->{
                    if(query.length==4){
                        binding.year.requestFocus()
                    }else if(query.isEmpty()){
                        binding.month.requestFocus()
                    }
                }
            }
        }

        override fun beforeTextChanged(
            p0: CharSequence?,
            p1: Int,
            p2: Int,
            p3: Int
        ) {

        }

        override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

        }
    }

    override fun onStart() {
        super.onStart()
        val currentUser: FirebaseUser?=Auth.currentUser
        if(currentUser!=null){
            startActivity(Intent(this@Sign_Up, Home_Screen::class.java))
            finish()
        }
    }
}