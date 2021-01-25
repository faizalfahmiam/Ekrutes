package com.talentamenjulang.ekrutes.di

import androidx.room.Room
import com.talentamenjulang.ekrutes.BuildConfig
import com.talentamenjulang.ekrutes.data.local.LocalDb
import com.talentamenjulang.ekrutes.data.local.LocalSource
import com.talentamenjulang.ekrutes.data.pref.PrefSource
import com.talentamenjulang.ekrutes.data.remote.RemoteInterface
import com.talentamenjulang.ekrutes.data.remote.RemoteSource
import com.talentamenjulang.ekrutes.data.repository.EkrutesRepository
import com.talentamenjulang.ekrutes.generalui.list.ListViewModel
import com.talentamenjulang.ekrutes.generalui.onboarding.OnBoardingViewModel
import com.talentamenjulang.ekrutes.generalui.splash.SplashViewModel
import com.talentamenjulang.ekrutes.industriui.bookmarktalent.BookmarkViewModel
import com.talentamenjulang.ekrutes.industriui.detaillowongan.DetailLowonganViewModel
import com.talentamenjulang.ekrutes.industriui.detailwawancara.DetailWawancaraViewModel
import com.talentamenjulang.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel
import com.talentamenjulang.ekrutes.industriui.hometalent.HomeTalentViewModel
import com.talentamenjulang.ekrutes.industriui.jobtalent.JobTalentViewModel
import com.talentamenjulang.ekrutes.industriui.kirimlamaran.KirimLamaranViewModel
import com.talentamenjulang.ekrutes.industriui.lamarantalent.LamaranViewModel
import com.talentamenjulang.ekrutes.industriui.profiletalent.ProfileTalentViewModel
import com.talentamenjulang.ekrutes.industriui.registertalent.RegisterTalentViewModel
import com.talentamenjulang.ekrutes.industriui.wawancaratalent.WawancaraViewModel
import com.talentamenjulang.ekrutes.utils.AppConstants
import com.talentamenjulang.ekrutes.utils.ext.baseUrl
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
}

val appModule =
    listOf(networkModule, databaseModule, dataSourceModule, persistenceModule, localModule, repositoryModule, viewModelModule)