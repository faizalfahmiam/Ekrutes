package m0.h.b.q;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import m0.h.a.b.b.p.d;
import m0.h.a.b.b.p.i.a;
import m0.h.a.b.h.e0;
import m0.h.a.b.h.h;
import m0.h.a.b.h.i;
import m0.h.a.b.h.t;
import m0.h.b.c;
import m0.h.b.m.f0;
import m0.h.b.m.g0;
import m0.h.b.m.y;

@SuppressLint({"UnwrappedWakefulBroadcastReceiver"})
public abstract class l extends Service {
    public final ExecutorService f;
    public Binder g;
    public final Object h = new Object();
    public int i;
    public int j = 0;

    public l() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a("Firebase-Messaging-Intent-Handle"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f = Executors.unconfigurableExecutorService(threadPoolExecutor);
    }

    public abstract void b(Intent intent);

    public final h<Void> c(Intent intent) {
        boolean z;
        if ("com.google.firebase.messaging.NOTIFICATION_OPEN".equals(intent.getAction())) {
            PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("pending_intent");
            if (pendingIntent != null) {
                try {
                    pendingIntent.send();
                } catch (PendingIntent.CanceledException unused) {
                    Log.e("FirebaseMessaging", "Notification pending intent canceled");
                }
            }
            if (u.c(intent)) {
                if ("1".equals(intent.getStringExtra("google.c.a.tc"))) {
                    c b = c.b();
                    b.a();
                    m0.h.b.f.a.a aVar = (m0.h.b.f.a.a) b.d.a(m0.h.b.f.a.a.class);
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Received event with track-conversion=true. Setting user property and reengagement event");
                    }
                    if (aVar != null) {
                        String stringExtra = intent.getStringExtra("google.c.a.c_id");
                        aVar.a("fcm", "_ln", stringExtra);
                        Bundle bundle = new Bundle();
                        bundle.putString("source", "Firebase");
                        bundle.putString("medium", "notification");
                        bundle.putString("campaign", stringExtra);
                        aVar.c("fcm", "_cmp", bundle);
                    } else {
                        Log.w("FirebaseMessaging", "Unable to set user property for conversion tracking:  analytics library is missing");
                    }
                } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Received event with track-conversion=false. Do not set user property");
                }
                u.b("_no", intent);
            }
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return d.d(null);
        }
        i iVar = new i();
        this.f.execute(new n(this, intent, iVar));
        return iVar.a;
    }

    /* renamed from: d */
    public final void a(Intent intent) {
        if (intent != null) {
            synchronized (g0.b) {
                if (g0.c != null && intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false)) {
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    g0.c.b();
                }
            }
        }
        synchronized (this.h) {
            int i2 = this.j - 1;
            this.j = i2;
            if (i2 == 0) {
                stopSelfResult(this.i);
            }
        }
    }

    public final synchronized IBinder onBind(Intent intent) {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "Service received bind request");
        }
        if (this.g == null) {
            this.g = new f0(new k(this));
        }
        return this.g;
    }

    public void onDestroy() {
        this.f.shutdown();
        super.onDestroy();
    }

    public final int onStartCommand(Intent intent, int i2, int i3) {
        synchronized (this.h) {
            this.i = i3;
            this.j++;
        }
        Intent poll = y.a().d.poll();
        if (poll == null) {
            a(intent);
            return 2;
        }
        h<Void> c = c(poll);
        if (c.l()) {
            a(intent);
            return 2;
        }
        e0 e0Var = (e0) c;
        e0Var.b.b(new t(m.a, new o(this, intent)));
        e0Var.r();
        return 3;
    }
}
