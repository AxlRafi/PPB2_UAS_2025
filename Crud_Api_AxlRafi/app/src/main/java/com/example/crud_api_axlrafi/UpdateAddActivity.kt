package com.example.crud_api_axlrafi

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.crud_api_axlrafi.databinding.ActivityUpdateAddBinding
import com.example.crud_api_axlrafi.model.DataItem
import com.example.crud_api_axlrafi.presenter.CrudView
import com.example.crud_api_axlrafi.presenter.Presenter2

class UpdateAddActivity : AppCompatActivity(), CrudView {

    private lateinit var presenter: Presenter2
    private lateinit var binding: ActivityUpdateAddBinding

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUpdateAddBinding.inflate(layoutInflater)
        setContentView(binding.root)

        presenter = Presenter2(this)

        val item = intent.getSerializableExtra("dataItem") as? DataItem

        if (item == null) {
            // MODE TAMBAH
            binding.btnAction.text = "Tambah"
            binding.btnAction.setOnClickListener {
                presenter.addData(
                    binding.etName.text.toString(),
                    binding.etPhone.text.toString(),
                    binding.etAlamat.text.toString(),
                    binding.etPekerjaan.text.toString(),
                    binding.etHobi.text.toString()
                )
            }
        } else {
            // MODE UPDATE
            binding.btnAction.text = "Update"

            binding.etName.setText(item.staffName)
            binding.etPhone.setText(item.staffHp)
            binding.etAlamat.setText(item.staffAlamat)
            binding.etPekerjaan.setText(item.staffPekerjaan)
            binding.etHobi.setText(item.staffHobi)

            binding.btnAction.setOnClickListener {
                presenter.updateData(
                    item.staffId ?: "",
                    binding.etName.text.toString(),
                    binding.etPhone.text.toString(),
                    binding.etAlamat.text.toString(),
                    binding.etPekerjaan.text.toString(),
                    binding.etHobi.text.toString()
                )
            }
        }
    }

    override fun successAdd(msg: String) {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    override fun onSuccessUpdate(msg: String) {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    override fun errorAdd(msg: String) {}
    override fun onErrorUpdate(msg: String) {}
    override fun onSuccessGet(data: List<DataItem>?) {}
    override fun onFailedGet(msg: String) {}
    override fun onSuccessDelete(msg: String) {}
    override fun onErrorDelete(msg: String) {}
}
