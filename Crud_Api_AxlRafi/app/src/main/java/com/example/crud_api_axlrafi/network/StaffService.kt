package com.example.crud_api_axlrafi.network

import com.example.crud_api_axlrafi.model.ResultStaff
import com.example.crud_api_axlrafi.model.ResultStatus
import retrofit2.Call
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST

interface StaffService {

    // GET DATA
    @GET("get-staff")
    fun getData(): Call<ResultStaff>

    // CREATE DATA (DITAMBAH PEKERJAAN & HOBI)
    @FormUrlEncoded
    @POST("add-staff")
    fun addStaff(
        @Field("name") name: String,
        @Field("hp") hp: String,
        @Field("alamat") alamat: String,
        @Field("pekerjaan") pekerjaan: String,
        @Field("hobi") hobi: String
    ): Call<ResultStatus>

    // DELETE DATA
    @FormUrlEncoded
    @POST("delete-staff")
    fun deleteStaff(
        @Field("id") id: String?
    ): Call<ResultStatus>

    // UPDATE DATA (DITAMBAH PEKERJAAN & HOBI)
    @FormUrlEncoded
    @POST("update-staff")
    fun updateStaff(
        @Field("id") id: String,
        @Field("name") name: String,
        @Field("hp") hp: String,
        @Field("alamat") alamat: String,
        @Field("pekerjaan") pekerjaan: String,
        @Field("hobi") hobi: String
    ): Call<ResultStatus>
}
