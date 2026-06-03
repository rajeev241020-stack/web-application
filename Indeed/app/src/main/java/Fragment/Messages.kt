package Fragment

import Adapter.CurrentAdapter
import Adapter.UserAdapter
import Repository.UserRepository
import ViewModel.UserViewModel
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Adapter
import android.widget.LinearLayout
import androidx.appcompat.widget.LinearLayoutCompat
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.indeed.IndeedData
import com.example.indeed.R
import com.example.indeed.databinding.FragmentMessagesBinding
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class Messages : Fragment() {
    private lateinit var binding: FragmentMessagesBinding
    private lateinit var Adapter: UserAdapter
    private lateinit var messageAdapter: CurrentAdapter
    private lateinit var viewModels: UserViewModel
    val UserList= mutableListOf<Model.UserViewModel>()
    val list = mutableListOf<IndeedData>()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentMessagesBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        viewModels = UserViewModel(UserRepository(requireContext()))
        binding.recyclerUser.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.VERTICAL, false
        )

        binding.searchUser.addTextChangedListener { text ->
            val message = text.toString()

            if (message.isEmpty()) return@addTextChangedListener
            viewModels.getFetch(message).observe(viewLifecycleOwner) { data ->
                Adapter = UserAdapter(requireContext(), data)
                binding.recyclerUser.adapter = Adapter
                Adapter.getAdapter(data)
            }
        }
        binding.recyclerUser.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.VERTICAL, false
        )
            getFetchUser()

    }
    fun getFetchUser(){
        val refer= FirebaseDatabase.getInstance().getReference("IndeedChat").orderByChild("timeStamp")
        refer.addValueEventListener(object : ValueEventListener{
            override fun onCancelled(p0: DatabaseError) {

            }

            override fun onDataChange(p0: DataSnapshot) {
                if(p0.exists()){
                    UserList.clear()
                    for(snap in p0.children){
                        val data=snap.getValue(Model.UserViewModel::class.java)
                       if(data!=null ){
                           UserList.add(data)
                       }
                    }
                    messageAdapter= CurrentAdapter(requireContext(), UserList)
                    binding.recyclerUser.adapter=messageAdapter
                }
            }
        })
    }
}