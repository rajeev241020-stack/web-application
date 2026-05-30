package com.example.resume


import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.resume.databinding.ActivityFirebaseRetriveBinding
import com.firebase.ui.database.FirebaseRecyclerOptions
import com.google.firebase.Firebase
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class Firebase_Retrieve : AppCompatActivity() {
    private val binding: ActivityFirebaseRetriveBinding by lazy {
        ActivityFirebaseRetriveBinding.inflate(layoutInflater)
    }
    private lateinit var database: DatabaseReference
    private lateinit var Adapter: FirebaseAdapter
    var quantity=0
     val viewModels= FirebaseViewModel(FirebaseRepository())
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
initialization()

      val option= FirebaseRecyclerOptions.Builder<ResumeData>()
          .setQuery(database, ResumeData::class.java)
          .build()
        binding.RecyclerViewFirebase.layoutManager= LinearLayoutManager(this@Firebase_Retrieve,
            LinearLayoutManager.VERTICAL,false)
        Adapter= FirebaseAdapter(this@Firebase_Retrieve,option,{holder,data->
            holder.increment.setOnClickListener {
                quantity=data.quantity +1
                holder.quantityt.text=quantity.toString()
                getUpdate(data.id,quantity)
            }
            holder.decriment.setOnClickListener {
                if (data.quantity > 1) {
                    quantity = data.quantity - 1
                    holder.quantityt.text = quantity.toString()
                    getUpdate(data.id, quantity)
                }else{
                    getDelete(data.id)
                }
            }
        })
        binding.RecyclerViewFirebase.adapter=Adapter
        Adapter.startListening()

        binding.editSearch.addTextChangedListener { task->
            if(task.isNullOrEmpty()){
                return@addTextChangedListener
            }
         getSearch(task.toString())

            binding.editSearch.text.clear()
        }
    }
    fun initialization(){
        database= FirebaseDatabase.getInstance().getReference("ResumeData")
    }

    override fun onStart() {
        super.onStart()
        if(::Adapter.isInitialized){
            Adapter.startListening()
        }
    }

    override fun onStop() {
        super.onStop()
        if(::Adapter.isInitialized){
            Adapter.stopListening()
        }
    }
    fun getUpdate(id: String,quantity: Int){
        val map= HashMap<String, Any>()
        map["quantity"]=quantity
        FirebaseDatabase.getInstance().getReference("ResumeData").child(id).updateChildren(map).addOnSuccessListener {
            Toast.makeText(this@Firebase_Retrieve,"reset Data", Toast.LENGTH_LONG).show()
        }
    }
    fun getDelete(id: String){
        FirebaseDatabase.getInstance().getReference("ResumeData").child(id).removeValue()

    }
    fun getSearch(query: String){

       val db= FirebaseDatabase.getInstance().getReference("ResumeData")
            val Query=db.orderByChild("name").startAt(query).endAt(query+"\uf8ff")
        val option= FirebaseRecyclerOptions.Builder<ResumeData>()
            .setQuery(Query, ResumeData::class.java)
            .build()
        Adapter= FirebaseAdapter(this@Firebase_Retrieve,option,{holder,url->
        })
        binding.RecyclerViewFirebase.adapter=Adapter
        Adapter.notifyDataSetChanged()
        Adapter.updateOptions(option)
        Adapter.startListening()
    }
}