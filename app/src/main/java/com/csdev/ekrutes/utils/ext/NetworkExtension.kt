package com.csdev.ekrutes.utils.ext

import com.csdev.ekrutes.App
import com.csdev.ekrutes.utils.Helper.logout
import io.reactivex.Observable
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.schedulers.Schedulers
import retrofit2.HttpException

/**
 * Created by Yudi Kurniyawan on 27/09/2020
 */
fun <T> CompositeDisposable.route(
    observable: Observable<T>, io: ((T) -> Unit)? = null,
    main: ((T) -> Unit)? = null,
    error: ((throwable: Throwable, code: Int, httpException : HttpException) -> Unit)? = null
) {

    add(
        observable
            .subscribeOn(Schedulers.io())
            .doOnNext {
                io?.invoke(it)
            }
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe({
                main?.invoke(it)
            }, {
                if (it is HttpException) {
                    val httpException = it
                    val code = httpException.code()

                    if (code == 401){
                        App.context?.let { it1 -> logout(it1, false) }
                    }

                    error?.invoke(it, code, httpException)

                }
            })

    )
}