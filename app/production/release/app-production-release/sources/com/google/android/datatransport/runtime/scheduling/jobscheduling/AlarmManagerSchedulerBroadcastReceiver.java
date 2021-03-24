package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import m0.h.a.a.j.b;
import m0.h.a.a.j.i;
import m0.h.a.a.j.n;
import m0.h.a.a.j.s.h.g;
import m0.h.a.a.j.s.h.l;
import m0.h.a.a.j.v.a;

public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    public void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int intValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        n.b(context);
        i.a a2 = i.a();
        a2.b(queryParameter);
        a2.c(a.b(intValue));
        if (queryParameter2 != null) {
            ((b.C0054b) a2).b = Base64.decode(queryParameter2, 0);
        }
        l lVar = n.a().d;
        lVar.e.execute(new g(lVar, a2.a(), i, m0.h.a.a.j.s.h.a.f));
    }
}
