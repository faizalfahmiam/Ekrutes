package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import m0.h.a.a.j.b;
import m0.h.a.a.j.i;
import m0.h.a.a.j.n;
import m0.h.a.a.j.s.h.e;
import m0.h.a.a.j.s.h.g;
import m0.h.a.a.j.s.h.l;
import m0.h.a.a.j.v.a;

public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int f = 0;

    public boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        n.b(getApplicationContext());
        i.a a = i.a();
        a.b(string);
        a.c(a.b(i));
        if (string2 != null) {
            ((b.C0054b) a).b = Base64.decode(string2, 0);
        }
        l lVar = n.a().d;
        lVar.e.execute(new g(lVar, a.a(), i2, new e(this, jobParameters)));
        return true;
    }

    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
