package Fragment

import Adapter.ApiAdapter
import ApiData
import ApiRelated.ApiRepository

import ApiRelated.RetrofitInstance
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.indeed.R
import com.example.indeed.databinding.FragmentMyJobsBinding
import com.google.android.material.button.MaterialButton
import com.google.android.material.chip.ChipGroup
import okhttp3.Callback
import retrofit2.Call
import retrofit2.Response

class My_Jobs : Fragment() {
 private lateinit var binding: FragmentMyJobsBinding
    private lateinit var Adapter: ApiAdapter
//    private val ViewModel: ApiViewModel by lazy {
//     ApiViewModel(ApiRepository())
// }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
     binding= FragmentMyJobsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.chip.setOnCheckedStateChangeListener(object : ChipGroup.OnCheckedStateChangeListener{
            override fun onCheckedChanged(p0: ChipGroup, p1: List<Int?>) {
                val isChecked=p1[0]
                when(isChecked){
                    R.id.saved->{

                    }
                    R.id.applied->{

                    }
                    R.id.interviews->{

                    }
                    R.id.archived->{

                    }
                }
            }
        })
        RetrofitInstance.Api.getFetch().enqueue(object: retrofit2.Callback<ApiData>{
            override fun onFailure(p0: Call<ApiData?>, p1: Throwable) {

            }

            override fun onResponse(p0: Call<ApiData?>, p1: Response<ApiData?>) {
                Adapter= ApiAdapter(requireContext(),p1.body()!!.products)
                binding.recyclerView.adapter=Adapter
            }
        })
        binding.recyclerView.layoutManager= LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL,false)
}
}