package com.example.crud_api_axlrafi.presenter

import com.example.crud_api_axlrafi.model.ResultStatus
import com.example.crud_api_axlrafi.network.NetworkConfig
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class Presenter2(private val view: CrudView) {

    // ADD DATA
    fun addData(
        name: String,
        hp: String,
        alamat: String,
        pekerjaan: String,
        hobi: String
    ) {
        NetworkConfig.getService()
            .addStaff(name, hp, alamat, pekerjaan, hobi)
            .enqueue(object : Callback<ResultStatus> {
                override fun onResponse(
                    call: Call<ResultStatus>,
                    response: Response<ResultStatus>
                ) {
                    if (response.isSuccessful) {
                        view.successAdd(response.body()?.pesan ?: "")
                    } else {
                        view.errorAdd("Gagal menambah data")
                    }
                }

                override fun onFailure(call: Call<ResultStatus>, t: Throwable) {
                    view.errorAdd(t.message ?: "Error")
                }
            })
    }

    // UPDATE DATA
    fun updateData(
        id: String,
        name: String,
        hp: String,
        alamat: String,
        pekerjaan: String,
        hobi: String
    ) {
        NetworkConfig.getService()
            .updateStaff(id, name, hp, alamat, pekerjaan, hobi)
            .enqueue(object : Callback<ResultStatus> {
                override fun onResponse(
                    call: Call<ResultStatus>,
                    response: Response<ResultStatus>
                ) {
                    if (response.isSuccessful) {
                        view.onSuccessUpdate(response.body()?.pesan ?: "")
                    } else {
                        view.onErrorUpdate("Gagal update data")
                    }
                }

                override fun onFailure(call: Call<ResultStatus>, t: Throwable) {
                    view.onErrorUpdate(t.message ?: "Error")
                }
            })
    }
}
