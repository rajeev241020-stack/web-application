package com.example.resume

import RoomDataBase.RoomApplication
import RoomDataBase.RoomViewModel
import RoomDataBase.RoomViewModelFactory
import android.os.Bundle
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResult
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.resume.databinding.ActivityHomeBinding
import com.example.resume.databinding.ActivityReadBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.compareTo

class Read_Activity : AppCompatActivity() {
    private val viewModels: RoomViewModel by viewModels {
        RoomViewModelFactory((application as RoomApplication).ApplicationRepository)
    }
    private val binding: ActivityReadBinding by lazy {
        ActivityReadBinding.inflate(layoutInflater)
    }
    private lateinit var Adapter: RoomAdapter
var quantity=0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
binding.recyclerRoom.layoutManager= LinearLayoutManager(this@Read_Activity, LinearLayoutManager.VERTICAL,
    false)
        Adapter= RoomAdapter(this@Read_Activity,{holder,data->
            holder.quantity.text=data.quantity.toString()
          holder.increment.setOnClickListener {
              quantity= data.quantity +1
              viewModels.getUpdate(data.id,quantity)
          }
            holder.decrement.setOnClickListener {
                if (data.quantity > 1) {
                    quantity = data.quantity - 1
                    viewModels.getUpdate(data.id, quantity)
                }
            }

        })
        viewModels.readData.observe(this@Read_Activity, {
           Adapter.getAdapter(it)
            binding.recyclerRoom.adapter=Adapter
        })


        binding.searchRoom.setOnQueryTextListener(object : SearchView.OnQueryTextListener {

            override fun onQueryTextSubmit(query: String?): Boolean {
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {

                val q = newText ?: ""

                viewModels.getSearch(q)
                    .observe(this@Read_Activity) { list ->
                    Adapter.getAdapter(list)
                }

                return true
            }
        })


        }
    }
