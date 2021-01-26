package com.talentamenjulang.ekrutes.industriui.bookmarktalent

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.talentamenjulang.ekrutes.R
import com.talentamenjulang.ekrutes.data.model.Lowongan
import com.talentamenjulang.ekrutes.data.remote.NetworkState
import com.talentamenjulang.ekrutes.utils.base.BaseFragment
import com.talentamenjulang.ekrutes.utils.ext.dismissProgressDialog
import com.talentamenjulang.ekrutes.utils.ext.showProgressDialog
import kotlinx.android.synthetic.main.bookmark_talent_fragment.*
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Created by Yudi Kurniyawan on 14/01/2021
 */
class BookmarkTalentFragment : BaseFragment() {
    private val viewModel by viewModel<BookmarkViewModel>()
    private lateinit var adapter: BookmarkAdapter
    private var lowongan_: List<Lowongan> = ArrayList()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.bookmark_talent_fragment, container, false)

    override fun onInit() {
        handleBackPressed()
        initToolbarClick()
        lowongan_ = ArrayList()
        setupUI()
        initViewModel()
    }

    private fun setupUI() {
        rv_bookmark.layoutManager = LinearLayoutManager(context)
        adapter = BookmarkAdapter(arrayListOf(), viewModel)
        rv_bookmark.adapter = adapter
    }

    private fun renderList(lowongan: List<Lowongan>) {
        adapter.addData(lowongan)
        adapter.notifyDataSetChanged()
    }

    @SuppressLint("SetTextI18n")
    private fun initViewModel() {
        viewModel.homeData.observe(this, Observer {
            if (it.isNotEmpty()) {
                tv_lowongan_disimpan.text = it.size.toString() + " Lowongan Disimpan"
                renderList(it)
            }
        })
        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
            }
        })

        viewModel.networkStateIndustri.observe(this, Observer {
            when (it) {
                NetworkState.LOADING -> {
                    context?.let { it1 ->
                        showProgressDialog(
                            it1,
                            getString(R.string.str_menuunggu)
                        )
                    }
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

        viewModel.getListBookmark()
    }


    private fun initToolbarClick() {
        toolbar.setNavigationOnClickListener {
            findNavController().popBackStack()
        }
    }

    private fun handleBackPressed() {
        val onBackPressedCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                findNavController().popBackStack()
            }
        }
        requireActivity().onBackPressedDispatcher.addCallback(this, onBackPressedCallback)
    }

    override fun onResume() {
        super.onResume()
        handleBackPressed()
    }
}