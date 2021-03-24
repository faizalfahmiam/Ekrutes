package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;
import android.util.SparseArray;
import java.util.Objects;
import o0.h.a.b.f.b.a5;
import o0.h.a.b.f.b.g5;
import o0.h.a.b.f.b.k9;
import o0.h.a.b.f.b.p8;
import o0.h.a.b.f.b.s8;
import o0.h.a.b.f.b.t8;
import o0.h.a.b.f.b.u8;
import o0.h.a.b.f.b.w3;
import u0.n.a.a;

public final class AppMeasurementService extends Service implements t8 {
    public p8<AppMeasurementService> f;

    @Override // o0.h.a.b.f.b.t8
    public final void a(Intent intent) {
        SparseArray<PowerManager.WakeLock> sparseArray = a.a;
        int intExtra = intent.getIntExtra("androidx.contentpager.content.wakelockid", 0);
        if (intExtra != 0) {
            SparseArray<PowerManager.WakeLock> sparseArray2 = a.a;
            synchronized (sparseArray2) {
                PowerManager.WakeLock wakeLock = sparseArray2.get(intExtra);
                if (wakeLock != null) {
                    wakeLock.release();
                    sparseArray2.remove(intExtra);
                } else {
                    Log.w("WakefulBroadcastReceiv.", "No active wake lock id #" + intExtra);
                }
            }
        }
    }

    @Override // o0.h.a.b.f.b.t8
    public final void b(JobParameters jobParameters, boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override // o0.h.a.b.f.b.t8
    public final boolean c(int i) {
        return stopSelfResult(i);
    }

    public final p8<AppMeasurementService> d() {
        if (this.f == null) {
            this.f = new p8<>(this);
        }
        return this.f;
    }

    public final IBinder onBind(Intent intent) {
        p8<AppMeasurementService> d = d();
        Objects.requireNonNull(d);
        if (intent == null) {
            d.b().f.a("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new g5(k9.a(d.a));
        }
        d.b().i.b("onBind received unknown action", action);
        return null;
    }

    public final void onCreate() {
        super.onCreate();
        a5.a(d().a, null, null).j().n.a("Local AppMeasurementService is starting up");
    }

    public final void onDestroy() {
        a5.a(d().a, null, null).j().n.a("Local AppMeasurementService is shutting down");
        super.onDestroy();
    }

    public final void onRebind(Intent intent) {
        d().c(intent);
    }

    public final int onStartCommand(Intent intent, int i, int i2) {
        p8<AppMeasurementService> d = d();
        w3 j = a5.a(d.a, null, null).j();
        if (intent == null) {
            j.i.a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        j.n.c("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            return 2;
        }
        s8 s8Var = new s8(d, i2, j, intent);
        k9 a = k9.a(d.a);
        a.h().v(new u8(a, s8Var));
        return 2;
    }

    public final boolean onUnbind(Intent intent) {
        d().a(intent);
        return true;
    }
}
