package com.example.chitchat

import android.content.DialogInterface
import android.content.Intent
import android.hardware.biometrics.BiometricPrompt
import android.os.Bundle
import android.text.TextUtils
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.biometric.BiometricManager
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.GetCredentialResponse
import androidx.lifecycle.lifecycleScope
import com.example.chitchat.databinding.ActivityLogInScreenBinding
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.auth
import kotlinx.coroutines.launch
import java.util.concurrent.Executor
import java.util.concurrent.Executors


class Log_In_Screen : AppCompatActivity() {
    private val binding: ActivityLogInScreenBinding by lazy {
        ActivityLogInScreenBinding.inflate(layoutInflater)
    }
    private lateinit var credential: CredentialManager
    private lateinit var Auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        initialization()
       binding.lauoutGoogle.setOnClickListener {
           getSignIn()
       }
        binding.logIn.setOnClickListener {
            val email=binding.email.text.toString().trim()
            val password=binding.password.text.toString().trim()
            if(TextUtils.isEmpty(email)|| TextUtils.isEmpty(password)){
                if(TextUtils.isEmpty(email)){
                    binding.email.error="invalid email"
                }
                if(TextUtils.isEmpty(password)){
                    binding.password.error="invalid password"
                }
            }
            else{
                Auth.signInWithEmailAndPassword(email,password).addOnCompleteListener {task ->
                    if(task.isSuccessful){
                        startActivity(Intent(this@Log_In_Screen, Home_Screen::class.java))
                        finish()
                    }
                }
            }
        }
       binding.layoutFingerprint.setOnClickListener {
           val biometricManager= BiometricManager.from(this@Log_In_Screen)
           when(biometricManager.canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_STRONG)){
               BiometricManager.BIOMETRIC_SUCCESS->{
                   getBioMetricSignIn()
           }

               BiometricManager.BIOMETRIC_ERROR_NO_HARDWARE->{
                   Toast.makeText(this@Log_In_Screen,"Biometric error hardware not support", Toast.LENGTH_LONG).show()
               }

               BiometricManager.BIOMETRIC_ERROR_HW_UNAVAILABLE->{
                   Toast.makeText(this@Log_In_Screen,"Biometric not available", Toast.LENGTH_LONG).show()
               }

               BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED->{
                   Toast.makeText(this@Log_In_Screen,"Biometric not enrolled", Toast.LENGTH_LONG).show()
               }
           }
       }
        binding.signUp.setOnClickListener {
            startActivity(Intent(this@Log_In_Screen, SignUp::class.java))
        }
    }
    fun initialization(){
        credential= CredentialManager.create(this@Log_In_Screen)
        Auth= Firebase.auth
    }
    fun getSignIn(){
      val option= GetGoogleIdOption.Builder()
          .setServerClientId(getString(R.string.web_clint))
          .setFilterByAuthorizedAccounts(true)
          .setAutoSelectEnabled(true)
          .build()

        val request= GetCredentialRequest.Builder()
            .addCredentialOption(option)
            .build()
        lifecycleScope.launch {
            try {
                val result =
                    credential.getCredential(context = this@Log_In_Screen, request = request)
                getHandleSignIn(result)
            }catch (e: Exception){
                Toast.makeText(this@Log_In_Screen,e.message, Toast.LENGTH_LONG).show()
            }
        }
    }

    fun getHandleSignIn(result: GetCredentialResponse) {
        val Credential=result.credential
        if(Credential is CustomCredential && Credential.type== GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL){
            val googleIdTokenCredential= GoogleIdTokenCredential.createFrom(Credential.data)
            getCredential(googleIdTokenCredential.idToken)
        }
    }
  fun  getCredential(idToken: String){
     val credentials= GoogleAuthProvider.getCredential(idToken,null)
      Auth.signInWithCredential(credentials).addOnCompleteListener(this){
          try {
              startActivity(Intent(this@Log_In_Screen, Home_Screen::class.java))
              finish()
          }catch (e: Exception){
              Toast.makeText(this@Log_In_Screen,e.message, Toast.LENGTH_LONG).show()
          }
      }
  }
    fun getBioMetricSignIn(){
        val executor: Executor= ContextCompat.getMainExecutor(this@Log_In_Screen)
        val biometricprompt= androidx.biometric.BiometricPrompt(this@Log_In_Screen,executor,object : androidx.biometric.BiometricPrompt.AuthenticationCallback(){
            override fun onAuthenticationSucceeded(result: androidx.biometric.BiometricPrompt.AuthenticationResult) {
                startActivity(Intent(this@Log_In_Screen, Home_Screen::class.java))
                finish()
            }

            override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {

            }

            override fun onAuthenticationFailed() {

            }
        })
        val  prompt= androidx.biometric.BiometricPrompt.PromptInfo.Builder()
            .setTitle("Biometric Authentication")
            .setSubtitle("app access from the biometric print")
            .setNegativeButtonText("Chancel")
            .build()
        biometricprompt.authenticate(prompt)

    }

    override fun onStart() {
        super.onStart()
        val currentUser: FirebaseUser?=Auth.currentUser
        if(currentUser!=null){
            startActivity(Intent(this@Log_In_Screen, Home_Screen::class.java))
            finish()
        }
    }
}