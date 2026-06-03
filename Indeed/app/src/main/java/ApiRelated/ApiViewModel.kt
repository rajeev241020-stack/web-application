package ApiRelated

import ApiData
import Product
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

//class ApiViewModel(val repository: ApiRepository): ViewModel() {
//    private val Product= MutableLiveData<List<Product>>()
//    val products: LiveData<List<Product>> =Product
// fun getFetch() {
//     viewModelScope.launch {
//         try {
//             val response = repository.getFetch()
//             if (response.isSuccessful){
//                 response.body()?.let {
//                         Product.postValue(it.products)
//                     }
//         }
//             }
//             catch (e: Exception) {
//          e.printStackTrace()
//         }
//     }
// }
//}