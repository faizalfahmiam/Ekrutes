package com.csdev.ekrutes.industriui.editprofiletalent.informasipribadi

import android.annotation.SuppressLint
import android.app.Activity
import android.app.AlertDialog
import android.content.ContentValues
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.lifecycle.Observer
import com.bumptech.glide.Glide
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.InformasiPribadi
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.generalui.list.ListActivity
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import com.csdev.ekrutes.utils.AppConstants.REQUEST_CODE_IMAGE_CAPTURE
import com.csdev.ekrutes.utils.AppConstants.REQUEST_CODE_IMAGE_GALLERY
import com.csdev.ekrutes.utils.Compressors
import com.csdev.ekrutes.utils.Helper.showDatePicker
import com.csdev.ekrutes.utils.ValidationHelper
import com.csdev.ekrutes.utils.ValidationHelper.isValidEmail
import com.csdev.ekrutes.utils.ValidationHelper.isValidNama
import com.csdev.ekrutes.utils.ValidationHelper.isValidTelepon
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import com.github.dhaval2404.imagepicker.ImagePicker
import kotlinx.android.synthetic.main.profile_informasi_pribadi_activity.*
import kotlinx.android.synthetic.main.profile_informasi_pribadi_activity.et_email
import org.koin.androidx.viewmodel.ext.android.viewModel
import java.io.File

/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class ProfileInformasiPribadiActivity : BaseActivity() {

    private val viewModel by viewModel<EditProfileTalentViewModel>()
    private lateinit var informasiPribadi: InformasiPribadi
    private var idProvinsi = 0
    private var idKota = 0
    private var idKecamatan = 0
    private var jenisKelamin = 0

    private val codeProvinsi = 201
    private val codeKota = 202
    private val codeKecamatan = 203
    private val codeJenisKelamin = 204

    private var mCameraFile: File? = null
    private var mGalleryFile: File? = null

    private lateinit var foto: File
    private var stringUri: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile_informasi_pribadi_activity)
    }

    override fun onInit() {
        initViewModel()
        initData()
        initClick()
    }

    private fun initViewModel() {
        viewModel.dataInfoPribadi.observe(this, Observer {
            if (it != null) {
                informasiPribadi = it
                initView(informasiPribadi)
            }
        })

        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        })

        viewModel.networkStateFoto.observe(this, Observer {
            when (it) {
                NetworkState.LOADING -> {
                    showProgressDialog(this, getString(R.string.str_menuunggu))
                }
                NetworkState.SUCCESS -> {
                    viewModel.getInfoPribadi()
                    dismissProgressDialog()
                }
                NetworkState.FAILED -> {
                    dismissProgressDialog()
                }
                NetworkState.ERROR -> {
                    dismissProgressDialog()
                }
                else -> {

                }
            }
        })
    }

    private fun initData() {
        viewModel.getInfoPribadi()
    }

    @SuppressLint("SetTextI18n")
    private fun initView(informasiPribadi: InformasiPribadi) {
        et_namadepan.setText(informasiPribadi.namaDepan)
        et_namabelakang.setText(informasiPribadi.namaBelakang)

        if (informasiPribadi.tanggalLahir != null) {
            et_tanggallahir.setText(informasiPribadi.tanggalLahir)
        }

        if (informasiPribadi.jenisKelamin != null) {
            jenisKelamin = informasiPribadi.jenisKelamin.toInt()
            if (jenisKelamin == 1) {
                et_jeniskelamin.setText("Pria")
            } else {
                et_jeniskelamin.setText("Wanita")
            }
        }

        et_provinsi.setText(informasiPribadi.namaProvinsi)
        et_kota.setText(informasiPribadi.namaKota)
        et_kecamatan.setText(informasiPribadi.namaKecamatan)
        et_alamat.setText(informasiPribadi.alamatLengkap)
        et_email.setText(informasiPribadi.email)
        et_nohp.setText(informasiPribadi.notelpon)

        idProvinsi = informasiPribadi.idProvinsi
        idKota = informasiPribadi.idKota
        idKecamatan = informasiPribadi.idKecamatan

        Glide.with(this)
            .load(informasiPribadi.urlFotoProfile)
            .into(civ_foto)

        viewModel.setFoto(informasiPribadi.urlFotoProfile)

    }

    private fun updateInformasiPribadi() {
        val namadepan = et_namadepan.text.toString().trim()
        val namabelakang = et_namabelakang.text.toString().trim()
        val tanggallahir = et_tanggallahir.text.toString().trim()
        val alamat = et_alamat.text.toString().trim()
        val email = et_email.text.toString().trim()
        val nohp = et_nohp.text.toString().trim()
        val idprovinsi = idProvinsi
        val idkota = idKota
        val idkecamatan = idKecamatan
        val jeniskelamin = jenisKelamin

        if (namadepan.isEmpty()) {
            Toast.makeText(this, "Nama depan tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (!isValidNama(namadepan)){
            Toast.makeText(this, "Nama depan hanya boleh menggunakan huruf", Toast.LENGTH_SHORT).show()
            return
        }

        if (namabelakang.isEmpty()) {
            Toast.makeText(this, "Nama belakang tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (!isValidNama(namabelakang)){
            Toast.makeText(this, "Nama belakang hanya boleh menggunakan huruf", Toast.LENGTH_SHORT).show()
            return
        }


        if (tanggallahir.isEmpty()) {
            Toast.makeText(this, "Nama belakang tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (jeniskelamin == 0) {
            Toast.makeText(this, "Jenis kelamin tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (idprovinsi == 0) {
            Toast.makeText(this, "Provinsi tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (idkota == 0) {
            Toast.makeText(this, "Kota tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (idkecamatan == 0) {
            Toast.makeText(this, "Kecamatan tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (alamat.isEmpty()) {
            Toast.makeText(this, "Alamat lengkap tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (email.isEmpty()) {
            Toast.makeText(this, "Email tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (!isValidEmail(email)) {
            Toast.makeText(this, "Format email salah", Toast.LENGTH_SHORT).show()
            return
        }

        if (nohp.isEmpty()) {
            Toast.makeText(this, "No. telepon tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (nohp.length < 9) {
            Toast.makeText(this, "No. Telepon tidak boleh kurang dari 9 karakter", Toast.LENGTH_SHORT).show()
            return
        }

        if (!isValidTelepon(nohp)) {
            Toast.makeText(this, "No. Telepon tidak valid", Toast.LENGTH_SHORT).show()
            return
        }

        viewModel.updateInfoTalent(
            namadepan,
            namabelakang,
            tanggallahir,
            alamat,
            email,
            nohp,
            idProvinsi.toString(),
            idKota.toString(),
            idKecamatan.toString(),
            jenisKelamin.toString()
        )

        viewModel.setName("$namadepan $namabelakang")

    }

    private fun initClick() {
        toolbar.setNavigationOnClickListener {
            finish()
        }

        et_tanggallahir.setOnClickListener {
            showDatePicker(this, et_tanggallahir)
        }

        et_jeniskelamin.setOnClickListener {
            val intent = Intent(this, ListActivity::class.java)
            intent.putExtra("type", "jeniskelamin")
            intent.putExtra("search", 1)
            startActivityForResult(intent, codeJenisKelamin)
        }

        et_provinsi.setOnClickListener {
            val intent = Intent(this, ListActivity::class.java)
            intent.putExtra("type", "provinsi")
            intent.putExtra("search", 0)
            startActivityForResult(intent, codeProvinsi)
        }

        et_kota.setOnClickListener {
            val intent = Intent(this, ListActivity::class.java)
            intent.putExtra("type", "kota")
            intent.putExtra("search", 0)
            intent.putExtra("id_provinsi", idProvinsi)
            startActivityForResult(intent, codeKota)
        }

        et_kecamatan.setOnClickListener {
            val intent = Intent(this, ListActivity::class.java)
            intent.putExtra("type", "kecamatan")
            intent.putExtra("search", 0)
            intent.putExtra("id_kota", idKota)
            startActivityForResult(intent, codeKecamatan)
        }

        civ_upload_foto.setOnClickListener {
            showImagePickerDialog()
        }

        btn_simpan.setOnClickListener {
            updateInformasiPribadi()
        }

    }

    fun pickCameraImage() {
        ImagePicker.with(this)
            // User can only capture image from Camera
            .cameraOnly()
            // Image size will be less than 1024 KB
            .compress(1024)
            //.saveDir(File(Environment.getExternalStorageDirectory(), "ImagePicker"))
            //.saveDir(File(cacheDir, "ImagePicker"))
            .saveDir(getExternalFilesDir("ImagePicker")!!)
            .start(REQUEST_CODE_IMAGE_CAPTURE)
    }

    fun pickGalleryImage() {
        ImagePicker.with(this)
            // Crop Image(User can choose Aspect Ratio)
            .crop()
            // User can only select image from Gallery
            .galleryOnly()

            .galleryMimeTypes(  //no gif images at all
                mimeTypes = arrayOf(
                    "image/png",
                    "image/jpg",
                    "image/jpeg"
                )
            )
            // Image resolution will be less than 1080 x 1920
            .maxResultSize(1080, 1920)
            .start(REQUEST_CODE_IMAGE_GALLERY)
    }

    private fun showImagePickerDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Choose photo")
            .setItems(resources.getTextArray(R.array.label_image_picker_items)) { dialog, which ->
                if (which == 0) {
                    pickGalleryImage()
                } else {
                    pickCameraImage()
                }
            }
        builder.show()
    }


    private fun fotoDariGaleri() {
        val i = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
        startActivityForResult(i, REQUEST_CODE_IMAGE_GALLERY)
    }

    private fun fotoDariCamera() {
        try {
            val uri: Uri
            val contentValues = ContentValues()
            contentValues.put(MediaStore.Images.Media.TITLE, "")
            contentValues.put(MediaStore.Images.Media.DESCRIPTION, "")
            uri = contentResolver.insert(
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                contentValues
            )!!
            stringUri = uri.toString()
            val i = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            if (i.resolveActivity(packageManager) != null) {
                i.putExtra(MediaStore.EXTRA_OUTPUT, uri)
                startActivityForResult(i, REQUEST_CODE_IMAGE_CAPTURE)
            }
        } catch (e: Exception) {
            Log.d("uploadCamera", e.localizedMessage as String)
        }
    }


    private fun updateFoto(foto: File) {
        viewModel.postUpdateFoto(foto)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == Activity.RESULT_OK) {
            if (requestCode == codeJenisKelamin) {
                jenisKelamin = data?.getIntExtra("id", 0) as Int
                et_jeniskelamin.setText(data.getStringExtra("text"))
            }
            if (requestCode == codeProvinsi) {
                idProvinsi = data?.getIntExtra("id", 0) as Int
                idKota = 0
                idKecamatan = 0

                et_provinsi.setText(data.getStringExtra("text"))

                et_kota.text = null
                et_kota.hint = resources.getString(R.string.str_kota_kabupaten)
                et_kota.isEnabled = true

                et_kecamatan.text = null
                et_kecamatan.hint = resources.getString(R.string.str_kecamatan)
                et_kecamatan.isEnabled = false
            }
            if (requestCode == codeKota) {
                idKota = data?.getIntExtra("id", 0) as Int
                idKecamatan = 0

                et_kota.setText(data.getStringExtra("text"))

                et_kecamatan.text = null
                et_kecamatan.hint = resources.getString(R.string.str_kecamatan)
                et_kecamatan.isEnabled = true
            }
            if (requestCode == codeKecamatan) {
                idKecamatan = data?.getIntExtra("id", 0) as Int
                et_kecamatan.setText(data.getStringExtra("text"))
            }
            if (requestCode == REQUEST_CODE_IMAGE_GALLERY) {
                    mGalleryFile = ImagePicker.getFile(data)!!
                    Glide.with(this)
                        .load(mGalleryFile)
                        .into(civ_foto)

                    updateFoto(mGalleryFile as File)
            }
            if (requestCode == REQUEST_CODE_IMAGE_CAPTURE) {
                    mCameraFile = ImagePicker.getFile(data)!!

                    Glide.with(this)
                        .load(mCameraFile)
                        .into(civ_foto)

                    updateFoto(mCameraFile as File)
            }

        }
    }
}