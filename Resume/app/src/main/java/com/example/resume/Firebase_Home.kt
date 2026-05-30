package com.example.resume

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
import com.example.resume.databinding.ActivityFirebaseHomeBinding
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class Firebase_Home : AppCompatActivity() {
    private val binding: ActivityFirebaseHomeBinding by lazy {
        ActivityFirebaseHomeBinding.inflate(layoutInflater)
    }
    private lateinit var database: DatabaseReference
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        initialization()
        binding.submitButton.setOnClickListener {
            val name = binding.editName.text.toString().trim()
            val email = binding.editEmail.text.toString().trim()
            val password = binding.editPassword.text.toString().trim()
            val date = binding.userDate.text.toString()
            val month = binding.userMonth.text.toString()
            val year = binding.UserYear.text.toString()
            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(password) || TextUtils.isEmpty(email)) {
                if (TextUtils.isEmpty(name)) {
                    binding.editName.error = "it is empty"
                }
                if (TextUtils.isEmpty(email)) {
                    binding.editEmail.error = "it is empty"
                }
                if (TextUtils.isEmpty(password)) {
                    binding.editPassword.error = "it is empty"
                }
            }
            else {
                val key=database.push().key!!
                val user= FirebaseData(id=key,name=name,email=email, password = password, gender =if(binding.maleGender.isChecked){
                     "Male"
                }else{
                    "Female"
                }, dob = "${date +"/"+month+"/"+year}", quantity = 1)
             database.child(key).setValue(user).addOnSuccessListener {
                 Toast.makeText(this@Firebase_Home,"set data", Toast.LENGTH_LONG).show()
                 startActivity(Intent(this@Firebase_Home, Firebase_Retrieve::class.java))
                 finish()
             }.addOnFailureListener {
                 Toast.makeText(this@Firebase_Home,"not set on firebase", Toast.LENGTH_LONG).show()
             }
            }
        }
        SetAddtextChangeListener()
    }
    fun initialization(){
        database= FirebaseDatabase.getInstance().getReference("ResumeData")
    }
    fun SetAddtextChangeListener(){
        binding.userDate.addTextChangedListener(getAddTextChangeListener(binding.userDate))
        binding.userMonth.addTextChangedListener(getAddTextChangeListener(binding.userMonth))
        binding.UserYear.addTextChangedListener(getAddTextChangeListener(binding.UserYear))

    }
    inner class getAddTextChangeListener(val View: View): TextWatcher{
        override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
            val query=p0.toString()
            when(View.id){
                R.id.user_date-> {
                    if (query.length == 2) {
                        binding.userMonth.requestFocus()
                    }
                }
                    R.id.user_month-> {
                        if (query.length == 2) {
                            binding.UserYear.requestFocus()
                        } else if (query.isEmpty()) {
                            binding.userDate.requestFocus()
                        }
                    }
                        R.id.User_year->{
                        if (query.length == 4) {
                            binding.UserYear.requestFocus()
                        }else if(query.isEmpty()){
                            binding.userMonth.requestFocus()
                    }
                }
            }
        }

        override fun afterTextChanged(p0: Editable?) {

        }

        override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

        }
    }
}