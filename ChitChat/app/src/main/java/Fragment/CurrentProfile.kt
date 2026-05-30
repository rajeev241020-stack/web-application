package Fragment

import Adapter.CurrentAdapter
import Adapter.MessageAdapter
import Model.UserData
import ViewModel.ChatModel
import ViewModel.UserModel
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.chitchat.R
import com.example.chitchat.databinding.FragmentCurrentProfileBinding
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class CurrentProfile : Fragment() {
   private lateinit var binding: FragmentCurrentProfileBinding
    private lateinit var Adapter: CurrentAdapter
val list=mutableListOf<UserModel>()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
     binding= FragmentCurrentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.toolBarBack.setNavigationOnClickListener {
            requireActivity().onBackPressed()
        }
        binding.recyclerCurrentProfile.layoutManager= LinearLayoutManager(requireContext(),
            LinearLayoutManager.VERTICAL,false)
       getChatRetrieve()


    }
        fun getChatRetrieve(){
            val querys= FirebaseDatabase.getInstance().getReference("ProfileChat").orderByChild("timeStamp")
            querys.addValueEventListener(object : ValueEventListener{
                override fun onCancelled(p0: DatabaseError) {

                }
                override fun onDataChange(p0: DataSnapshot) {
                    if(p0.exists()){
                        list.clear()
                        for(snap in p0.children){
                            val data=snap.getValue(UserModel::class.java)
                            data?.let {
                                list.add(it)
                            }
                        }
                        Adapter= CurrentAdapter(requireContext(),list)
                        binding.recyclerCurrentProfile.adapter=Adapter
                        Adapter.notifyDataSetChanged()
                    }
                }
            })

    }


}