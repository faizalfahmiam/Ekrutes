package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.iid.FirebaseInstanceId;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import m0.h.a.a.g;
import m0.h.a.b.b.p.d;
import m0.h.a.b.h.e0;
import m0.h.a.b.h.h;
import m0.h.a.b.h.x;
import m0.h.a.c.a;
import m0.h.b.c;
import m0.h.b.m.d1;
import m0.h.b.m.r;
import m0.h.b.q.e;
import m0.h.b.q.p;
import m0.h.b.r.f;

public class FirebaseMessaging {
    @SuppressLint({"FirebaseUnknownNullness"})
    public static g d;
    public final Context a;
    public final FirebaseInstanceId b;
    public final h<e> c;

    public FirebaseMessaging(c cVar, FirebaseInstanceId firebaseInstanceId, f fVar, m0.h.b.l.c cVar2, m0.h.b.o.g gVar, g gVar2) {
        d = gVar2;
        this.b = firebaseInstanceId;
        cVar.a();
        Context context = cVar.a;
        this.a = context;
        r rVar = new r(context);
        Executor D = a.D("Firebase-Messaging-Rpc-Task");
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new m0.h.a.b.b.p.i.a("Firebase-Messaging-Topics-Io"));
        int i = e.j;
        h<e> c2 = d.c(scheduledThreadPoolExecutor, new m0.h.b.q.d(context, scheduledThreadPoolExecutor, firebaseInstanceId, rVar, new d1(cVar, rVar, D, fVar, cVar2, gVar)));
        this.c = c2;
        e0 e0Var = (e0) c2;
        e0Var.b.b(new x(a.D("Firebase-Messaging-Trigger-Topics-Io"), new p(this)));
        e0Var.r();
    }

    @Keep
    public static synchronized FirebaseMessaging getInstance(c cVar) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            cVar.a();
            firebaseMessaging = (FirebaseMessaging) cVar.d.a(FirebaseMessaging.class);
        }
        return firebaseMessaging;
    }
}
