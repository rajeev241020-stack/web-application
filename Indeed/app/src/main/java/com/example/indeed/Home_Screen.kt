package com.example.indeed

import Fragment.Messages
import Fragment.My_Jobs
import Fragment.Profile
import android.media.audiofx.NoiseSuppressor
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.MenuItem
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.activity.addCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.indeed.databinding.ActivityHomeScreenBinding

class Home_Screen : AppCompatActivity() {
    private val binding: ActivityHomeScreenBinding by lazy {
        ActivityHomeScreenBinding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        supportActionBar?.hide()
        onBackPressedDispatcher.addCallback(object : OnBackPressedCallback(true){
            override fun handleOnBackPressed() {
                if(supportFragmentManager.backStackEntryCount==0){
                    supportFragmentManager.popBackStack()
                    binding.bottomNavigation.selectedItemId = R.id.home
                }

            }
        })
      binding.toolbar.setOnMenuItemClickListener(object : Toolbar.OnMenuItemClickListener{
          override fun onMenuItemClick(p0: MenuItem?): Boolean {
              when(p0?.itemId){
                 R.id.notification->{
      supportFragmentManager.beginTransaction().replace(R.id.fragment_container,
          Notification_Fragment()).addToBackStack(null).commit()
                 }
              }
              return true
          }
      })

        binding.bottomNavigation.setOnItemSelectedListener {menuItem ->
            when(menuItem.itemId){
                R.id.profile->{
                    binding.fragmentContainer.visibility=View.VISIBLE
                    supportFragmentManager.beginTransaction().replace(R.id.fragment_container,
                        Profile()).commit()
                }
                R.id.my_jobs->{

                    binding.fragmentContainer.visibility=View.VISIBLE
                        supportFragmentManager.beginTransaction().replace(R.id.fragment_container,
                            My_Jobs()).commit()

                }
                R.id.message->{

                    binding.fragmentContainer.visibility=View.VISIBLE
                    supportFragmentManager.beginTransaction().replace(R.id.fragment_container,
                        Messages()
                    ).commit()
                }
                R.id.home->{
                    binding.fragmentContainer.visibility=View.GONE
                    binding.progressBar.visibility= View.VISIBLE
                    binding.indeedLayout.visibility=View.GONE
                    Handler(Looper.getMainLooper()).postDelayed({
                        binding.progressBar.visibility= View.GONE
                        binding.indeedLayout.visibility=View.VISIBLE
                    },3000)
                }
            }
            true
        }

        Handler(Looper.getMainLooper()).postDelayed({
            binding.progressBar.visibility= View.GONE
            binding.indeedLayout.visibility=View.VISIBLE
        },3000)

    }
}