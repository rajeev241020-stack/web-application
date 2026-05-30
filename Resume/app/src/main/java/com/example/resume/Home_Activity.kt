package com.example.resume


import RoomDataBase.RoomApplication
import RoomDataBase.RoomTable
import RoomDataBase.RoomViewModel
import RoomDataBase.RoomViewModelFactory
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextUtils
import android.text.TextWatcher
import android.view.View
import android.widget.TextSwitcher
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.resume.databinding.ActivityHomeBinding

class Home_Activity : AppCompatActivity() {
    private val binding: ActivityHomeBinding by lazy {
        ActivityHomeBinding.inflate(layoutInflater)
    }
    private val ViewModels: RoomViewModel by viewModels {
        RoomViewModelFactory((application as RoomApplication).ApplicationRepository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
getTextData()

     binding.submitButton.setOnClickListener {
         val name = binding.editName.text.toString().trim()
         val email = binding.editEmail.text.toString().trim()
         val password = binding.editPassword.text.toString().trim()
         val date = binding.userDate.text.toString().trim()
         val month = binding.userMonth.text.toString().trim()
         val year = binding.UserYear.text.toString().trim()
         if (TextUtils.isEmpty(name) || TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) {
             if (TextUtils.isEmpty(name)) {
                 binding.editName.error = "invalid name"
             }
             if (TextUtils.isEmpty(email)) {
                 binding.editEmail.error = "invalid name"
             }
             if (TextUtils.isEmpty(password)) {
                 binding.editPassword.error = "invalid name"
             }

         }else{
             val user= RoomTable(
                 id = 0,
                 name = name,
                 email = email,
                 password = password,
                 gender = if (binding.maleGender.isChecked) {
                     "Male"
                 } else {
                     "Female"
                 },
                 dob = date + "/" + month + "/" + year, quantity = 1
             )
             ViewModels.getInsert(user)
             binding.editEmail.text?.clear()
             binding.editName.text?.clear()
             binding.editPassword.text?.clear()
             binding.userDate.text.clear()
             binding.userMonth.text.clear()
             binding.UserYear.text.clear()
             startActivity(Intent(this@Home_Activity, Read_Activity::class.java))
         }
     }



    }
    fun getTextData(){
     binding.userDate.addTextChangedListener(addTextChangeListesners(binding.userDate))
        binding.userMonth.addTextChangedListener(addTextChangeListesners(binding.userMonth))
        binding.UserYear.addTextChangedListener(addTextChangeListesners(binding.UserYear))
    }

    inner class addTextChangeListesners(val view: View): TextWatcher{
        override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

        }

        override fun afterTextChanged(p0: Editable?) {
            val query=p0.toString()
            when(view.id){
                R.id.user_date->{
                    if(query.length==2){
                        binding.userMonth.requestFocus()
                    }
                }
                R.id.user_month->{
                    if(query.length==2){
                        binding.UserYear.requestFocus()
                    }
                    else if(query.isEmpty()){
                        binding.userDate.requestFocus()
                    }
                }
                R.id.User_year->{
                    if(query.length==4){
                        binding.UserYear.requestFocus()
                    }else if (query.isEmpty()){
                        binding.userMonth.requestFocus()
                    }
                }

            }
        }

        override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

        }

    }
}