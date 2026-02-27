package br.edu.ifsp.scl.sdm.dummyproducts.api

import br.edu.ifsp.scl.sdm.dummyproducts.model.Photo
import retrofit2.http.GET


interface PhotoService {
    @GET("photos")
    suspend fun getPhotos(): List<Photo>
}