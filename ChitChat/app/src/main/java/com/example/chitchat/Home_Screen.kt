package com.example.chitchat

import Adapter.ProfileAdapter
import Fragment.CurrentProfile
import Fragment.Profile
import Repository.ProfileRepository
import ViewModel.ProfileViewModel
import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.CredentialManager
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.chitchat.databinding.ActivityHomeScreenBinding
import com.example.chitchat.databinding.ActivityLogInScreenBinding
import com.google.android.material.navigation.NavigationBarView
import com.google.android.material.navigation.NavigationView
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import kotlinx.coroutines.launch
import kotlin.jvm.Throws

class Home_Screen : AppCompatActivity() {
    private val binding: ActivityHomeScreenBinding by lazy {
        ActivityHomeScreenBinding.inflate(layoutInflater)
    }
    private lateinit var Auth: FirebaseAuth
    private lateinit var Adapter: ProfileAdapter
    private lateinit var Crdential: CredentialManager
    val viewModels= ProfileViewModel(ProfileRepository(this@Home_Screen))
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        initialization()

        val toggle= ActionBarDrawerToggle(this@Home_Screen,binding.main,binding.toolbar,R.string.start,R.string.stop)
        binding.main.addDrawerListener(toggle)
        toggle.syncState()
        val headerView=binding.navigationDrawer.getHeaderView(0)
       val logout= headerView.findViewById<ImageView>(R.id.log_out)
        logout.setOnClickListener {
            lifecycleScope.launch {
                try {
                    Firebase.auth.signOut()
                    val request = ClearCredentialStateRequest()
                    Crdential.clearCredentialState(request)
                    startActivity(
                        Intent(
                            this@Home_Screen,
                            Log_In_Screen::class.java
                        )
                    )
                    finish()
                } catch (e: Exception) {

                    Toast.makeText(
                        this@Home_Screen,
                        e.message,
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
        binding.navigationDrawer.setNavigationItemSelectedListener(object: NavigationView.OnNavigationItemSelectedListener{
            override fun onNavigationItemSelected(p0: MenuItem): Boolean {
                when(p0.itemId){
                 R.id.person->{

                 }
                    R.id.log_out->{


                    }
                }
                binding.main.closeDrawers()
                return true
            }
        })
        binding.recyclerUserProfile.layoutManager= LinearLayoutManager(this@Home_Screen,
            LinearLayoutManager.VERTICAL,false)
        viewModels.getRetrieve().observe(this@Home_Screen,{
            Adapter= ProfileAdapter(this@Home_Screen,it)
            binding.recyclerUserProfile.adapter=Adapter
        })
        binding.bottomNavigation.setOnItemSelectedListener(object : NavigationBarView.OnItemSelectedListener {
            override fun onNavigationItemSelected(p0: MenuItem): Boolean {
                when (p0.itemId) {
                    R.id.chat -> {
                        supportFragmentManager.beginTransaction().replace(
                            R.id.fragment_home,
                            CurrentProfile()
                        ).addToBackStack(null).commit()
                    }
                    R.id.profile -> {
                        supportFragmentManager.beginTransaction().replace(
                            R.id.fragment_home,
                            Profile()
                        ).addToBackStack(null).commit()
                    }
                }
                return true
            }
        })
        onBackPressedDispatcher.addCallback(object : OnBackPressedCallback(true){
            override fun handleOnBackPressed() {
                if(supportFragmentManager.backStackEntryCount>0){
                    supportFragmentManager.popBackStack()
                }
                else{
                    finish()
                }
            }

        })
    }
    fun initialization(){
        Auth= Firebase.auth
        Crdential= CredentialManager.create(this@Home_Screen)
    }
}