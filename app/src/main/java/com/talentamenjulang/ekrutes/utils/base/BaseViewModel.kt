package com.talentamenjulang.ekrutes.utils.base

import androidx.lifecycle.LifecycleObserver
import androidx.lifecycle.ViewModel
import io.reactivex.disposables.CompositeDisposable

/**
 * Created by Yudi Kurniyawan on 11/01/2021
 */
abstract class BaseViewModel: ViewModel(), LifecycleObserver {

    val compositeDisposable by lazy { CompositeDisposable() }

    override fun onCleared() {
        with(compositeDisposable) {
            clear()
            dispose()
        }
        super.onCleared()
    }
}