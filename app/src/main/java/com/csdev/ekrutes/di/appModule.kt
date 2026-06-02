package com.csdev.ekrutes.di

import androidx.room.Room
import com.csdev.ekrutes.BuildConfig
import com.csdev.ekrutes.data.local.LocalDb
import com.csdev.ekrutes.data.local.LocalSource
import com.csdev.ekrutes.data.pref.PrefSource
import com.csdev.ekrutes.data.remote.RemoteInterface
import com.csdev.ekrutes.data.remote.RemoteSource
import com.csdev.ekrutes.data.repository.EkrutesRepository
import com.csdev.ekrutes.generalui.list.ListViewModel
import com.csdev.ekrutes.generalui.onboarding.OnBoardingViewModel
import com.csdev.ekrutes.generalui.splash.SplashViewModel
import com.csdev.ekrutes.industriui.bookmarktalent.BookmarkViewModel
import com.csdev.ekrutes.industriui.detailartikel.DetailArtikelViewModel
import com.csdev.ekrutes.industriui.historytes.HistoryTesViewModel
import com.csdev.ekrutes.industriui.detailevent.DetailEventViewModel
import com.csdev.ekrutes.industriui.detaillowongan.DetailLowonganViewModel
import com.csdev.ekrutes.industriui.detailpesan.DetailPesanViewModel
import com.csdev.ekrutes.industriui.detailskor.DetailSkorViewModel
import com.csdev.ekrutes.industriui.detailtes.DetailTesViewModel
import com.csdev.ekrutes.industriui.detailwawancara.DetailWawancaraViewModel
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import com.csdev.ekrutes.industriui.hometalent.HomeTalentViewModel
import com.csdev.ekrutes.industriui.jobtalent.JobTalentViewModel
import com.csdev.ekrutes.industriui.kirimlamaran.KirimLamaranViewModel
import com.csdev.ekrutes.industriui.lamarantalent.LamaranViewModel
import com.csdev.ekrutes.industriui.listevent.ListEventViewModel
import com.csdev.ekrutes.industriui.listnotifikasi.ListNotifikasiViewModel
import com.csdev.ekrutes.industriui.lowonganevent.LowonganEventViewModel
import com.csdev.ekrutes.industriui.profiletalent.ProfileTalentViewModel
import com.csdev.ekrutes.industriui.registertalent.RegisterTalentViewModel
import com.csdev.ekrutes.industriui.testtalent.TestTalentViewModel
import com.csdev.ekrutes.industriui.testtalent.daftartes.DaftarTesViewModel
import com.csdev.ekrutes.industriui.undangantes.UndanganTesViewModel
import com.csdev.ekrutes.industriui.wawancaratalent.WawancaraViewModel
import com.csdev.ekrutes.industriui.webviewtes.WebviewViewModel
import com.csdev.ekrutes.utils.AppConstants
import com.csdev.ekrutes.utils.ext.baseUrl
import io.reactivex.schedulers.Schedulers
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Created by Yudi Kurniyawan on 11/01/2021
 */

val networkModule = module {
    single {
        OkHttpClient().newBuilder()
            .connectTimeout(AppConstants.NETWORK_TIMEOUT, TimeUnit.SECONDS)
            .readTimeout(AppConstants.NETWORK_TIMEOUT, TimeUnit.SECONDS)
            .writeTimeout(AppConstants.NETWORK_TIMEOUT, TimeUnit.SECONDS)
            .addInterceptor(
                if (BuildConfig.DEBUG) {
                    HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.HEADERS)
                    HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
                } else {
                    HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.NONE)
                }

            )
            .build()
    }

    single {
        Retrofit.Builder()
            .baseUrl(baseUrl())
            .client(get<OkHttpClient>())
            .addCallAdapterFactory(RxJava2CallAdapterFactory.createWithScheduler(Schedulers.io()))
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single {
        get<Retrofit>().create(RemoteInterface::class.java)
    }

}

val databaseModule = module {
    single {
        Room.databaseBuilder(get(), LocalDb::class.java, "ekrutes_db")
            .fallbackToDestructiveMigration().build()
    }
    single { get<LocalDb>().localDao() }
}

val dataSourceModule = module {
    single {
        RemoteSource(get())
    }
}

val persistenceModule = module {
    single { PrefSource() }
}

val localModule = module {
    single { LocalSource(get()) }
}

val repositoryModule = module {
    single { EkrutesRepository(get(), get(), get()) }
}

val viewModelModule = module {
    viewModel { SplashViewModel(get())}
    viewModel { OnBoardingViewModel(get())}
    viewModel { RegisterTalentViewModel(get())}
    viewModel { BookmarkViewModel(get())}
    viewModel { LamaranViewModel(get())}
    viewModel { WawancaraViewModel(get())}
    viewModel { HomeTalentViewModel(get())}
    viewModel { JobTalentViewModel(get()) }
    viewModel { EditProfileTalentViewModel(get()) }
    viewModel { ListViewModel(get()) }
    viewModel { ProfileTalentViewModel(get()) }
    viewModel { DetailLowonganViewModel(get()) }
    viewModel { KirimLamaranViewModel(get()) }
    viewModel { DetailWawancaraViewModel(get()) }
    viewModel { HistoryTesViewModel(get()) }
    viewModel { TestTalentViewModel(get()) }
    viewModel { DetailTesViewModel(get()) }
    viewModel { UndanganTesViewModel(get()) }
    viewModel { WebviewViewModel(get()) }
    viewModel { DetailEventViewModel(get()) }
    viewModel { LowonganEventViewModel(get()) }
    viewModel { ListEventViewModel(get()) }
    viewModel { ListNotifikasiViewModel(get()) }
    viewModel { DetailPesanViewModel(get()) }
    viewModel { DetailArtikelViewModel(get()) }
    viewModel { DaftarTesViewModel(get()) }
    viewModel { DetailSkorViewModel(get()) }
}

val appModule =
    listOf(networkModule, databaseModule, dataSourceModule, persistenceModule, localModule, repositoryModule, viewModelModule)