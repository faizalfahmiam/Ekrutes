package com.google.android.gms.measurement;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import m0.h.a.b.f.b.a5;
import m0.h.a.b.f.b.k9;
import m0.h.a.b.f.b.p8;
import m0.h.a.b.f.b.r8;
import m0.h.a.b.f.b.t8;
import m0.h.a.b.f.b.u8;
import m0.h.a.b.f.b.w3;

@TargetApi(24)
public final class AppMeasurementJobService extends JobService implements t8 {
    public p8<AppMeasurementJobService> f;

    @Override // m0.h.a.b.f.b.t8
    public final void a(Intent intent) {
    }

    @Override // m0.h.a.b.f.b.t8
    @TargetApi(24)
    public final void b(JobParameters jobParameters, boolean z) {
        jobFinished(jobParameters, false);
    }

    @Override // m0.h.a.b.f.b.t8
    public final boolean c(int i) {
        throw new UnsupportedOperationException();
    }

    public final p8<AppMeasurementJobService> d() {
        if (this.f == null) {
            this.f = new p8<>(this);
        }
        return this.f;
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

    public final boolean onStartJob(JobParameters jobParameters) {
        p8<AppMeasurementJobService> d = d();
        w3 j = a5.a(d.a, null, null).j();
        String string = jobParameters.getExtras().getString("action");
        j.n.b("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        r8 r8Var = new r8(d, j, jobParameters);
        k9 a = k9.a(d.a);
        a.h().v(new u8(a, r8Var));
        return true;
    }

    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    public final boolean onUnbind(Intent intent) {
        d().a(intent);
        return true;
    }
}
