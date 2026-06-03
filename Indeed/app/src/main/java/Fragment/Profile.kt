package Fragment

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.Animation
import androidx.appcompat.app.ActionBar
import androidx.lifecycle.lifecycleScope
import com.example.indeed.Home_Screen
import com.example.indeed.R
import com.example.indeed.Sign_Up
import com.example.indeed.databinding.FragmentProfileBinding
import com.google.android.material.animation.AnimationUtils
import com.google.android.material.navigation.NavigationView
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.launch

class Profile : Fragment() {
 private lateinit var binding: FragmentProfileBinding
    private lateinit var Auth: FirebaseAuth
    private lateinit var database: DatabaseReference
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
  binding= FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        initialization()
        binding.toolbar.setNavigationOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
       val uid=Auth.currentUser?.email?:return
        binding.userEmail.text=uid
        database.get().addOnSuccessListener { task ->
            for (snap in task.children) {
                val name = snap.child("name").value as? String ?: ""
                val number = snap.child("number").value as? String ?: ""
                val address = snap.child("address").value as? String ?: ""
                binding.userName.text = name
                binding.userNumber.text = number
                binding.userAddress.text = address

            }
        }

       val translate= android.view.animation.AnimationUtils.loadAnimation(requireActivity(),R.anim.animation)
        binding.toolbar.setOnMenuItemClickListener { menuItem ->
            when(menuItem.itemId){
                R.id.log_out->{

                    Auth.signOut()
                    startActivity(Intent(requireActivity(), Sign_Up::class.java))
                }
            }
            true
        }
    }
    suspend fun getAnimation(view: View,animation: Animation){
        view.startAnimation(animation.apply {
            duration=1300
        })
    }
    fun initialization(){
        Auth= Firebase.auth
        database= FirebaseDatabase.getInstance().getReference("IndeedStore")
    }
}