package com.example.campominado.network

import com.example.campominado.model.Partida
import retrofit2.Call
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    @FormUrlEncoded
    @POST("salvar.php")
    fun salvar(

        @Field("nome") nome:String,

        @Field("pontos") pontos:Int

    ): Call<Void>

    @GET("listar.php")
    fun listar(): Call<List<Partida>>

}