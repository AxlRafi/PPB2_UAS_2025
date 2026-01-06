package com.example.crud_api_axlrafi

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.crud_api_axlrafi.adapter.DataAdapter
import com.example.crud_api_axlrafi.databinding.ActivityMainBinding
import com.example.crud_api_axlrafi.model.DataItem
import com.example.crud_api_axlrafi.presenter.CrudView
import com.example.crud_api_axlrafi.presenter.Presenter

class MainActivity : AppCompatActivity(), CrudView {

    private lateinit var presenter: Presenter
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        presenter = Presenter(this)
        presenter.getData()

        // Tombol Tambah (Hijau)
        binding.btnTambah.setOnClickListener {
            startActivity(Intent(this, UpdateAddActivity::class.java))
        }
    }

    override fun onSuccessGet(data: List<DataItem>?) {
        binding.rvCategory.adapter = DataAdapter(data, object : DataAdapter.onClickItem {

            // --- KLIK ITEM (UPDATE) ---
            override fun clicked(item: DataItem?) {
                // 1. Debug Toast: Pastikan klik terdeteksi
                Toast.makeText(this@MainActivity, "Mengedit: ${item?.staffName}", Toast.LENGTH_SHORT).show()

                // 2. Intent Pindah Halaman
                val intent = Intent(this@MainActivity, UpdateAddActivity::class.java)
                intent.putExtra("dataItem", item) // Syarat: DataItem harus Serializable
                startActivity(intent)
            }

            // --- KLIK HAPUS (DELETE) ---
            override fun delete(item: DataItem?) {
                AlertDialog.Builder(this@MainActivity)
                    .setTitle("Konfirmasi")
                    .setMessage("Yakin ingin menghapus ${item?.staffName}?")
                    .setPositiveButton("Hapus") { _, _ ->
                        presenter.hapusData(item?.staffId)
                    }
                    .setNegativeButton("Batal") { dialog, _ ->
                        dialog.dismiss()
                    }
                    .show()
            }
        })
    }

    override fun onFailedGet(msg: String) {
        Toast.makeText(this, "Gagal koneksi: $msg", Toast.LENGTH_LONG).show()
    }

    override fun onSuccessDelete(msg: String) {
        Toast.makeText(this, "Berhasil dihapus", Toast.LENGTH_SHORT).show()
        presenter.getData() // Refresh otomatis setelah hapus
    }

    override fun onErrorDelete(msg: String) {
        Toast.makeText(this, "Gagal menghapus: $msg", Toast.LENGTH_SHORT).show()
    }

    override fun successAdd(msg: String) {}
    override fun errorAdd(msg: String) {}
    override fun onSuccessUpdate(msg: String) {}
    override fun onErrorUpdate(msg: String) {}

    // Refresh otomatis saat kembali dari halaman Edit/Tambah
    override fun onResume() {
        super.onResume()
        presenter.getData()
    }
}