package com.csdev.ekrutes.industriui.jobtalent

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.transition.AutoTransition
import android.transition.TransitionManager
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.TextView.OnEditorActionListener
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSnapHelper
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.csdev.ekrutes.R
import com.csdev.ekrutes.data.model.ListEvent
import com.csdev.ekrutes.data.model.Lowongan
import com.csdev.ekrutes.data.remote.NetworkState
import com.csdev.ekrutes.industriui.detailevent.DetailEventActivity
import com.csdev.ekrutes.industriui.detaillowongan.DetaiLowonganActivity
import com.csdev.ekrutes.industriui.filterlowongan.FilterActivity
import com.csdev.ekrutes.industriui.listevent.ListEventActivity
import com.csdev.ekrutes.utils.Helper.snackBar
import com.csdev.ekrutes.utils.base.BaseFragment
import com.csdev.ekrutes.utils.ext.delay
import com.csdev.ekrutes.utils.ext.dismissProgressDialog
import com.csdev.ekrutes.utils.ext.showProgressDialog
import com.csdev.ekrutes.utils.ext.startActivityWithFade
import io.reactivex.disposables.CompositeDisposable
import kotlinx.android.synthetic.main.job_talent_fragment.*
import org.koin.androidx.viewmodel.ext.android.viewModel


/**
 * Created by Yudi Kurniyawan on 12/01/2021
 */
class JobTalentFragment : BaseFragment(), SwipeRefreshLayout.OnRefreshListener {
    private var idKota = 0
    private var idJenjang = 0
    private var gajiDari = 0
    private var gajiSampai = 0
    private val codeFilter = 221
    private var judul = ""

    private lateinit var jobsAdapter: JobsAdapter
    private lateinit var linearLayoutManager: LinearLayoutManager
    private var isLastPage = false
    private var isLoading = false
    private var isFilter = false
    private val pageSize = 15
    private var currentPage = 1

    private val viewModel by viewModel<JobTalentViewModel>()
    private val compositeDisposable by lazy { CompositeDisposable() }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.job_talent_fragment, container, false)

    override fun onInit() {
        initView()
        initViewModel()
        initData()
        initListener()
        initClick()
    }

    private fun initView(){
        swipe_container.setOnRefreshListener(this)
    }

    private fun initClick() {
        iv_qrscan.setOnClickListener {
            activity?.let { it1 -> startActivityWithFade(it1, QrScanActivity::class.java) }
        }

        efab_filter.setOnClickListener {
            val intent = Intent(activity, FilterActivity::class.java)
            startActivityForResult(intent, codeFilter)
        }

        tv_lihat_semua_event.setOnClickListener {
            val intent = Intent(activity, ListEventActivity::class.java)
            startActivity(intent)
        }

        tv_ok_remainder.setOnClickListener {
            TransitionManager.beginDelayedTransition(cl_reminder, AutoTransition())
            cl_reminder.visibility = View.GONE
            viewModel.setReminder()
        }
    }

    private fun initViewModel() {
        viewModel.reminder.observe(this, Observer {
            if (it.isEmpty()){
                TransitionManager.beginDelayedTransition(cl_reminder, AutoTransition())
                cl_reminder.visibility = View.VISIBLE
            }
        })

        viewModel.eventData.observe(this, Observer {
            if (it != null) {
                if (it.isNotEmpty()) {
                    tv_header_event.visibility = View.VISIBLE
                    tv_header_lowongan.visibility = View.VISIBLE
                    tv_lihat_semua_event.visibility = View.VISIBLE
                    rv_event_banner.visibility = View.VISIBLE
                    initAdapterEvent(it)
                } else {
                    tv_header_event.visibility = View.GONE
                    tv_header_lowongan.visibility = View.GONE
                    tv_lihat_semua_event.visibility = View.GONE
                    rv_event_banner.visibility = View.GONE
                }
            }
        })

        viewModel.homeData.observe(this, Observer {
            if (it.result != null) {
                if (it.result!!.isNotEmpty()) {
                    isLastPage = false
                    it.result?.let { data -> initAdapter(data) }
                    tv_header_lowongan.text = it.pagination!!.total.toString()+" LOWONGAN TERBARU"
                } else {
                    isLastPage = true
                }
            }
        })

        viewModel.message.observe(this, Observer {
            if (it.isNotEmpty()) {
                snackBar(requireContext(), cl_job, it)
            }
        })

        viewModel.networkStateIndustri.observe(this, Observer {
            when (it) {
                NetworkState.LOADING -> {
                    /*context?.let { it1 ->
                        showProgressDialog(
                            it1,
                            getString(R.string.str_menuunggu)
                        )
                    }*/
                }
                NetworkState.SUCCESS -> {
                    isLoading = false
                    //dismissProgressDialog()
                }
                NetworkState.FAILED -> {
                    isLoading = false
                    isLastPage = true
                    idKota = 0
                    idJenjang = 0
                    gajiSampai = 0
                    gajiDari = 0
                    //dismissProgressDialog()
                }
                NetworkState.ERROR -> {
                    isLoading = false
                    idKota = 0
                    idJenjang = 0
                    gajiSampai = 0
                    gajiDari = 0
                    //dismissProgressDialog()
                }
                else -> {
                    isLoading = false
                    idKota = 0
                    idJenjang = 0
                    gajiSampai = 0
                    gajiDari = 0
                }
            }
        })

        et_cari_lowongan.setOnEditorActionListener(OnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                judul = et_cari_lowongan.text.toString()
                if (judul.length >= 3) {
                    if (idKota == 0 && idJenjang == 0) {
                        isFilter = true
                        currentPage = 1
                        viewModel.searchJobFilter(
                            judul,
                            gajiDari.toString(),
                            gajiSampai.toString(),
                            "",
                            "",
                            currentPage,
                            pageSize
                        )
                    } else if (idKota == 0){
                        isFilter = true
                        currentPage = 1
                        viewModel.searchJobFilter(
                            judul,
                            gajiDari.toString(),
                            gajiSampai.toString(),
                            "",
                            idJenjang.toString(),
                            currentPage,
                            pageSize
                        )
                    } else if (idJenjang == 0){
                        isFilter = true
                        currentPage = 1
                        viewModel.searchJobFilter(
                            judul,
                            gajiDari.toString(),
                            gajiSampai.toString(),
                            idKota.toString(),
                            "",
                            currentPage,
                            pageSize
                        )
                    } else {
                        isFilter = true
                        currentPage = 1
                        viewModel.searchJobFilter(
                            judul,
                            gajiDari.toString(),
                            gajiSampai.toString(),
                            idKota.toString(),
                            idJenjang.toString(),
                            currentPage,
                            pageSize
                        )
                    }
                } else {
                    Toast.makeText(context, "Harus lebih dari 3 karakter", Toast.LENGTH_SHORT)
                        .show()
                }
                return@OnEditorActionListener true
            }
            false
        })

        et_cari_lowongan.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun afterTextChanged(p0: Editable?) {
                judul = p0.toString()

                compositeDisposable.delay(200) {
                    if (judul.isEmpty()) {
                        isFilter = false
                        currentPage = 1
                        viewModel.getJobTalent(currentPage, pageSize)
                    }
                }
            }

        })

    }

    private fun initAdapterEvent(data: List<ListEvent>) {
        val eventBannerAdapter = EventBannerAdapter(onItemClicked = { event, _ ->
            val intent = Intent(activity, DetailEventActivity::class.java)
            intent.putExtra("idEvent", event.idEvent)
            startActivity(intent)
        }
        )

        eventBannerAdapter.setData(data)

        val snapHelper = LinearSnapHelper()
        rv_event_banner.onFlingListener = null
        if (rv_event_banner.onFlingListener == null) {
            snapHelper.attachToRecyclerView(rv_event_banner)
        }

        rv_event_banner.layoutManager =
            LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        rv_event_banner.adapter = eventBannerAdapter

    }

    private fun initAdapter(data: List<Lowongan>) {
        if (currentPage == 1) {
            jobsAdapter = JobsAdapter(onItemClicked = { lowongan, _ ->
                val myIntent = Intent(activity, DetaiLowonganActivity::class.java)
                myIntent.putExtra("id_lowongan", lowongan.idLowongan)
                myIntent.putExtra("is_hide", false)
                startActivity(myIntent)
            },
                onFavoriteClicked = { lowongan, bookmark, pos ->
                    if (bookmark) {
                        lowongan.isBookmark = 1
                        jobsAdapter.notifyItemChanged(pos)
                        viewModel.bookJobTalent(lowongan.idLowongan.toString())
                    } else {
                        lowongan.isBookmark = 0
                        jobsAdapter.notifyItemChanged(pos)
                        viewModel.deleteBookJobTalent(lowongan.idLowongan.toString())
                    }
                })
            linearLayoutManager = LinearLayoutManager(context)
            jobsAdapter.setData(data)
            rv_lowongan.apply {
                layoutManager = linearLayoutManager
                setHasFixedSize(true)
                adapter = jobsAdapter
            }
        } else {
            jobsAdapter.insertNewData(data)
        }
    }

    private fun initListener() {
        rv_lowongan.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)
                val visibleItemCount = linearLayoutManager.childCount
                val totalItemCount = linearLayoutManager.itemCount
                val firstVisibleItemPosition =
                    linearLayoutManager.findFirstVisibleItemPosition()
                if (!isLoading && !isLastPage) {
                    if (visibleItemCount + firstVisibleItemPosition >= totalItemCount
                        && firstVisibleItemPosition >= 0
                        && totalItemCount >= pageSize
                    ) {
                        isLoading = true
                        currentPage++
                        if (isFilter) {
                            if (idKota == 0 && idJenjang == 0) {
                                viewModel.searchJobFilter(
                                    judul,
                                    gajiDari.toString(),
                                    gajiSampai.toString(),
                                    "",
                                    "",
                                    currentPage,
                                    pageSize
                                )
                            } else if (idKota == 0){
                                viewModel.searchJobFilter(
                                    judul,
                                    gajiDari.toString(),
                                    gajiSampai.toString(),
                                    "",
                                    idJenjang.toString(),
                                    currentPage,
                                    pageSize
                                )
                            } else if (idJenjang == 0){
                                viewModel.searchJobFilter(
                                    judul,
                                    gajiDari.toString(),
                                    gajiSampai.toString(),
                                    idKota.toString(),
                                    "",
                                    currentPage,
                                    pageSize
                                )
                            } else {
                                viewModel.searchJobFilter(
                                    judul,
                                    gajiDari.toString(),
                                    gajiSampai.toString(),
                                    idKota.toString(),
                                    idJenjang.toString(),
                                    currentPage,
                                    pageSize
                                )
                            }
                        } else {
                            viewModel.getJobTalent(currentPage, pageSize)
                        }
                    }
                }
            }
        })
    }

    private fun initData() {
        viewModel.getReminder()
        isFilter = false
        currentPage = 1
        viewModel.getJobTalent(currentPage, pageSize)
        viewModel.getListEvent()
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == Activity.RESULT_OK) {
            if (requestCode == codeFilter) {
                gajiDari = data?.getIntExtra("gajiDari", 0) as Int
                gajiSampai = data.getIntExtra("gajiSampai", 0)
                idKota = data.getIntExtra("idKota", 0)
                idJenjang = data.getIntExtra("idJenjang", 0)

                if (judul.isEmpty() && gajiDari == 0 && gajiSampai == 0 && idKota == 0) {
                    currentPage = 1
                    viewModel.getJobTalent(currentPage, pageSize)
                    return
                }

                if (idKota == 0 && idJenjang == 0) {
                    isFilter = true
                    isLastPage = false
                    currentPage = 1
                    viewModel.searchJobFilter(
                        judul,
                        gajiDari.toString(),
                        gajiSampai.toString(),
                        "",
                        "",
                        currentPage,
                        pageSize
                    )
                } else if (idKota == 0){
                    isFilter = true
                    isLastPage = false
                    currentPage = 1
                    viewModel.searchJobFilter(
                        judul,
                        gajiDari.toString(),
                        gajiSampai.toString(),
                        "",
                        idJenjang.toString(),
                        currentPage,
                        pageSize
                    )
                } else if (idJenjang == 0){
                    isFilter = true
                    isLastPage = false
                    currentPage = 1
                    viewModel.searchJobFilter(
                        judul,
                        gajiDari.toString(),
                        gajiSampai.toString(),
                        idKota.toString(),
                        "",
                        currentPage,
                        pageSize
                    )
                } else {
                    isFilter = true
                    isLastPage = false
                    currentPage = 1
                    viewModel.searchJobFilter(
                        judul,
                        gajiDari.toString(),
                        gajiSampai.toString(),
                        idKota.toString(),
                        idJenjang.toString(),
                        currentPage,
                        pageSize
                    )
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        dismissProgressDialog()
    }

    override fun onRefresh() {
        idKota = 0
        idJenjang = 0
        jobsAdapter.clearData()
        jobsAdapter.notifyDataSetChanged()
        initData()
        swipe_container.isRefreshing = false
        et_cari_lowongan.setText(null)
    }

}