package ApiRelated


import ApiData
import retrofit2.Call
import retrofit2.Response

class ApiRepository {
   suspend fun getFetch(): Call<ApiData> {
        return RetrofitInstance.Api.getFetch()
    }
}