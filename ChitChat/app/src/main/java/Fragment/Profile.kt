package Fragment

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import com.example.chitchat.R
import com.example.chitchat.databinding.FragmentCurrentProfileBinding
import com.example.chitchat.databinding.FragmentProfileBinding

class Profile : Fragment() {
  private lateinit var binding: FragmentProfileBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
       binding= FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
//        binding.imageChange.setOnClickListener {
//
//            if (binding.imageChange.tag == "image1") {
//                binding.imageChange.setBackgroundResource(R.drawable.drick)
//                binding.imageChange.tag = "image2"
//            } else {
//                binding.imageChange.setBackgroundResource(R.drawable.cup_cake)
//                binding.imageChange.tag = "image1"
//            }
//        }
    }
}