package com.csdev.ekrutes.industriui.editprofiletalent.cv

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.lifecycle.Observer
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import com.csdev.ekrutes.utils.FileUtils
import com.csdev.ekrutes.utils.base.BaseActivity
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import com.csdev.ekrutes.utils.ext.toast
import kotlinx.android.synthetic.main.profile_cv_activity.*
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import org.koin.androidx.viewmodel.ext.android.viewModel
import java.io.File


/**
 * Created by Yudi Kurniyawan on 17/01/2021
 */
class ProfileCvActivity : BaseActivity() {
    private val viewModel by viewModel<EditProfileTalentViewModel>()
    private var urlCv = "ekrutes.id"
    private var token = ""
    private val OPEN_DOCUMENT_REQUEST_CODE = 0x33

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile_cv_activity)
    }

    override fun onInit() {
        initClick()
        initViewModel()
        btn_pilih_file.setOnClickListener {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R){
                toast("Versi android R belum support untuk fitur ini, silahkan upload cv melalui platform website kami")
                if (token.isNotEmpty()) {
                    val url = "https://talent.ekrutes.id/mobile/uploadcv?token=$token"
                    val i = Intent(Intent.ACTION_VIEW)
                    i.data = Uri.parse(url)
                    startActivity(i)
                }
                /*val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                    type = "application/pdf"
                    addCategory(Intent.CATEGORY_OPENABLE)
                    flags = Intent.FLAG_GRANT_READ_URI_PERMISSION
                }
                startActivityForResult(intent, OPEN_DOCUMENT_REQUEST_CODE)*/
            } else{

            val mimeTypes = arrayOf(
                "application/msword",
                "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
                "application/pdf"
            )
            val intent = Intent(Intent.ACTION_GET_CONTENT)
            intent.addCategory(Intent.CATEGORY_OPENABLE)

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                intent.type = if (mimeTypes.size === 1) mimeTypes[0] else "*/*"
                if (mimeTypes.isNotEmpty()) {
                    intent.putExtra(Intent.EXTRA_MIME_TYPES, mimeTypes)
                }
            } else {
                var mimeTypesStr = ""
                for (mimeType in mimeTypes) {
                    mimeTypesStr += "$mimeType|"
                }
                intent.type = mimeTypesStr.substring(0, mimeTypesStr.length - 1)
            }
            startActivityForResult(Intent.createChooser(intent, "Select a file"), 111)
        }
        }
    }

    private fun initViewModel() {
        viewModel.getToken()

        viewModel.token.observe(this, Observer {
            token = it
        })

        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        })

        viewModel.urlcv.observe(this, Observer {
            if (it.urlCv != null) {
                cv_adacv.visibility = View.VISIBLE
                cv_upload.visibility = View.GONE
                tv_urlcv.text = it.namaCv
                urlCv = it.urlCv.toString()
            } else {
                cv_adacv.visibility = View.GONE
                cv_upload.visibility = View.VISIBLE
            }
        })

        viewModel.networkStateIndustri.observe(this, Observer {
            when (it) {
                NetworkState.LOADING -> {
                    showProgressDialog(
                        this,
                        getString(R.string.str_menuunggu)
                    )
                }
                NetworkState.SUCCESS -> {
                    viewModel.getAuth()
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

        viewModel.networkStateFoto.observe(this, Observer {
            when (it) {
                NetworkState.LOADING -> {
                    showProgressDialog(
                        this,
                        getString(R.string.str_menuunggu)
                    )
                }
                NetworkState.SUCCESS -> {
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

    private fun initClick() {
        toolbar.setNavigationOnClickListener {
            finish()
        }

        tv_urlcv.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse(urlCv)
            startActivity(intent)
        }

        tv_hapus_cv.setOnClickListener {
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Pemberitahuan")
            builder.setMessage("Apakah anda yakin akan menghapus/memperbaharui CV?")

            builder.setPositiveButton("Iya") { _, _ ->
                viewModel.deleteCv()
            }

            builder.setNegativeButton("Tidak") { _, _ ->

            }
            builder.show()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 111 && resultCode == RESULT_OK) {
            val selectedFile = data?.data
            val uri = FileUtils.getPath(this, selectedFile)

            val file = File(uri)
            val requestBody: RequestBody = file.asRequestBody("application/pdf".toMediaTypeOrNull())
            val fileToUpload: MultipartBody.Part = MultipartBody.Part.createFormData(
                "file_cv",
                file.name,
                requestBody
            )
            viewModel.uploadCv(fileToUpload)

        }

        if (requestCode == OPEN_DOCUMENT_REQUEST_CODE && resultCode == Activity.RESULT_OK) {
            data?.data?.let { documentUri ->
                val file = File(documentUri.toString())
                val requestBody: RequestBody = file.asRequestBody("application/pdf".toMediaTypeOrNull())
                val fileToUpload: MultipartBody.Part = MultipartBody.Part.createFormData(
                    "file_cv",
                    file.name,
                    requestBody
                )
                toast(file.name)
                viewModel.uploadCv(fileToUpload)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.getAuth()
    }
}