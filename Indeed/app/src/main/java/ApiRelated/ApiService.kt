package ApiRelated


import ApiData
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("products")
    fun getFetch(): Call<ApiData>
}