package app.lorem_ipsum_generator.data.remote

import retrofit2.http.GET

interface IpsumApi {

    @GET("api/?type=meat-and-filler")
    suspend fun getLoremIpsum(): List<String>


}