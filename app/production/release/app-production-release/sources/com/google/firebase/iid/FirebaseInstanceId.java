package com.google.firebase.iid;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Keep;
import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import javax.annotation.concurrent.GuardedBy;
import m0.h.a.b.h.h;
import m0.h.b.c;
import m0.h.b.k.b;
import m0.h.b.k.d;
import m0.h.b.m.a0;
import m0.h.b.m.b0;
import m0.h.b.m.d1;
import m0.h.b.m.e0;
import m0.h.b.m.r;
import m0.h.b.m.u0;
import m0.h.b.m.v;
import m0.h.b.m.v0;
import m0.h.b.m.w;
import m0.h.b.m.w0;
import m0.h.b.m.x0;
import m0.h.b.m.y0;
import m0.h.b.m.z0;
import m0.h.b.o.g;
import m0.h.b.r.f;

public class FirebaseInstanceId {
    public static final long i = TimeUnit.HOURS.toSeconds(8);
    public static b0 j;
    public static final Pattern k = Pattern.compile("\\AA[\\w-]{38}\\z");
    @GuardedBy("FirebaseInstanceId.class")
    public static ScheduledExecutorService l;
    public final Executor a;
    public final c b;
    public final r c;
    public final d1 d;
    public final w e;
    public final g f;
    @GuardedBy("this")
    public boolean g = false;
    public final a h;

    public class a {
        public boolean a;
        public final d b;
        @GuardedBy("this")
        public boolean c;
        @GuardedBy("this")
        public b<m0.h.b.a> d;
        @GuardedBy("this")
        public Boolean e;

        public a(d dVar) {
            this.b = dVar;
        }

        public final synchronized boolean a() {
            b();
            Boolean bool = this.e;
            if (bool != null) {
                return bool.booleanValue();
            }
            return this.a && FirebaseInstanceId.this.b.f();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0033, code lost:
            if (r1.serviceInfo != null) goto L_0x000d;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final synchronized void b() {
            /*
                r4 = this;
                monitor-enter(r4)
                boolean r0 = r4.c     // Catch:{ all -> 0x0056 }
                if (r0 == 0) goto L_0x0007
                monitor-exit(r4)
                return
            L_0x0007:
                r0 = 1
                java.lang.String r1 = "com.google.firebase.messaging.FirebaseMessaging"
                java.lang.Class.forName(r1)     // Catch:{ ClassNotFoundException -> 0x000f }
            L_0x000d:
                r3 = 1
                goto L_0x0036
            L_0x000f:
                com.google.firebase.iid.FirebaseInstanceId r1 = com.google.firebase.iid.FirebaseInstanceId.this
                m0.h.b.c r1 = r1.b
                r1.a()
                android.content.Context r1 = r1.a
                android.content.Intent r2 = new android.content.Intent
                java.lang.String r3 = "com.google.firebase.MESSAGING_EVENT"
                r2.<init>(r3)
                java.lang.String r3 = r1.getPackageName()
                r2.setPackage(r3)
                android.content.pm.PackageManager r1 = r1.getPackageManager()
                r3 = 0
                android.content.pm.ResolveInfo r1 = r1.resolveService(r2, r3)
                if (r1 == 0) goto L_0x0036
                android.content.pm.ServiceInfo r1 = r1.serviceInfo
                if (r1 == 0) goto L_0x0036
                goto L_0x000d
            L_0x0036:
                r4.a = r3
                java.lang.Boolean r1 = r4.c()
                r4.e = r1
                if (r1 != 0) goto L_0x0052
                boolean r1 = r4.a
                if (r1 == 0) goto L_0x0052
                m0.h.b.m.a1 r1 = new m0.h.b.m.a1
                r1.<init>(r4)
                r4.d = r1
                m0.h.b.k.d r2 = r4.b
                java.lang.Class<m0.h.b.a> r3 = m0.h.b.a.class
                r2.a(r3, r1)
            L_0x0052:
                r4.c = r0
                monitor-exit(r4)
                return
            L_0x0056:
                r0 = move-exception
                monitor-exit(r4)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.iid.FirebaseInstanceId.a.b():void");
        }

        public final Boolean c() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            c cVar = FirebaseInstanceId.this.b;
            cVar.a();
            Context context = cVar.a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }
    }

    public FirebaseInstanceId(c cVar, r rVar, Executor executor, Executor executor2, d dVar, f fVar, m0.h.b.l.c cVar2, g gVar) {
        if (r.b(cVar) != null) {
            synchronized (FirebaseInstanceId.class) {
                if (j == null) {
                    cVar.a();
                    j = new b0(cVar.a);
                }
            }
            this.b = cVar;
            this.c = rVar;
            this.d = new d1(cVar, rVar, executor, fVar, cVar2, gVar);
            this.a = executor2;
            this.h = new a(dVar);
            this.e = new w(executor);
            this.f = gVar;
            executor2.execute(new v0(this));
            return;
        }
        throw new IllegalStateException("FirebaseInstanceId failed to initialize, FirebaseApp is missing project ID");
    }

    public static FirebaseInstanceId b() {
        return getInstance(c.b());
    }

    public static void f(c cVar) {
        cVar.a();
        m0.g.a.a.c.f(cVar.c.g, "Please set your project ID. A valid Firebase project ID is required to communicate with Firebase server APIs: It identifies your project with Google.");
        cVar.a();
        m0.g.a.a.c.f(cVar.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.");
        cVar.a();
        m0.g.a.a.c.f(cVar.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.");
        cVar.a();
        m0.g.a.a.c.b(cVar.c.b.contains(":"), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        cVar.a();
        m0.g.a.a.c.b(k.matcher(cVar.c.a).matches(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    public static void g(Runnable runnable, long j2) {
        synchronized (FirebaseInstanceId.class) {
            if (l == null) {
                l = new ScheduledThreadPoolExecutor(1, new m0.h.a.b.b.p.i.a("FirebaseInstanceId"));
            }
            l.schedule(runnable, j2, TimeUnit.SECONDS);
        }
    }

    @Keep
    public static FirebaseInstanceId getInstance(c cVar) {
        f(cVar);
        cVar.a();
        return (FirebaseInstanceId) cVar.d.a(FirebaseInstanceId.class);
    }

    public static boolean m() {
        if (!Log.isLoggable("FirebaseInstanceId", 3)) {
            return Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseInstanceId", 3);
        }
        return true;
    }

    public String a() {
        f(this.b);
        o();
        return q();
    }

    public h<m0.h.b.m.a> c() {
        f(this.b);
        return d(r.b(this.b), "*");
    }

    public final h<m0.h.b.m.a> d(String str, String str2) {
        if (str2.isEmpty() || str2.equalsIgnoreCase("fcm") || str2.equalsIgnoreCase("gcm")) {
            str2 = "*";
        }
        return m0.h.a.b.b.p.d.d(null).g(this.a, new u0(this, str, str2));
    }

    public final synchronized void e(long j2) {
        g(new e0(this, Math.min(Math.max(30L, j2 << 1), i)), j2);
        this.g = true;
    }

    public final synchronized void h(boolean z) {
        this.g = z;
    }

    public final boolean i(a0 a0Var) {
        if (a0Var != null) {
            return (System.currentTimeMillis() > (a0Var.c + a0.d) ? 1 : (System.currentTimeMillis() == (a0Var.c + a0.d) ? 0 : -1)) > 0 || !this.c.d().equals(a0Var.b);
        }
    }

    public final h j(String str, String str2) {
        h<m0.h.b.m.a> hVar;
        String q = q();
        a0 k2 = k(str, str2);
        if (!i(k2)) {
            return m0.h.a.b.b.p.d.d(new m0.h.b.m.d(q, k2.a));
        }
        w wVar = this.e;
        z0 z0Var = new z0(this, q, str, str2);
        synchronized (wVar) {
            Pair<String, String> pair = new Pair<>(str, str2);
            hVar = wVar.b.get(pair);
            if (hVar == null) {
                if (Log.isLoggable("FirebaseInstanceId", 3)) {
                    String valueOf = String.valueOf(pair);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 24);
                    sb.append("Making new request for: ");
                    sb.append(valueOf);
                    Log.d("FirebaseInstanceId", sb.toString());
                }
                FirebaseInstanceId firebaseInstanceId = z0Var.a;
                String str3 = z0Var.b;
                String str4 = z0Var.c;
                String str5 = z0Var.d;
                d1 d1Var = firebaseInstanceId.d;
                Objects.requireNonNull(d1Var);
                hVar = d1Var.c(d1Var.a(str3, str4, str5, new Bundle())).n(firebaseInstanceId.a, new y0(firebaseInstanceId, str4, str5, str3)).g(wVar.a, new v(wVar, pair));
                wVar.b.put(pair, hVar);
            } else if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String valueOf2 = String.valueOf(pair);
                StringBuilder sb2 = new StringBuilder(valueOf2.length() + 29);
                sb2.append("Joining ongoing request for: ");
                sb2.append(valueOf2);
                Log.d("FirebaseInstanceId", sb2.toString());
            }
        }
        return hVar;
    }

    public final a0 k(String str, String str2) {
        a0 a2;
        b0 b0Var = j;
        String r = r();
        synchronized (b0Var) {
            a2 = a0.a(b0Var.a.getString(b0.d(r, str, str2), null));
        }
        return a2;
    }

    public final String l() {
        String b2 = r.b(this.b);
        f(this.b);
        if (Looper.getMainLooper() != Looper.myLooper()) {
            try {
                return ((m0.h.b.m.a) m0.h.a.b.b.p.d.b(d(b2, "*"), 30000, TimeUnit.MILLISECONDS)).a();
            } catch (ExecutionException e2) {
                Throwable cause = e2.getCause();
                if (cause instanceof IOException) {
                    if ("INSTANCE_ID_RESET".equals(cause.getMessage())) {
                        n();
                    }
                    throw ((IOException) cause);
                } else if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                } else {
                    throw new IOException(e2);
                }
            } catch (InterruptedException | TimeoutException unused) {
                throw new IOException("SERVICE_NOT_AVAILABLE");
            }
        } else {
            throw new IOException("MAIN_THREAD");
        }
    }

    public final synchronized void n() {
        j.b();
        if (this.h.a()) {
            p();
        }
    }

    public final void o() {
        if (i(k(r.b(this.b), "*"))) {
            p();
        }
    }

    public final synchronized void p() {
        if (!this.g) {
            e(0);
        }
    }

    public final String q() {
        try {
            j.c(this.b.c());
            h<String> d2 = this.f.d();
            m0.g.a.a.c.i(d2, "Task must not be null");
            CountDownLatch countDownLatch = new CountDownLatch(1);
            d2.b(x0.a, new w0(countDownLatch));
            countDownLatch.await(30000, TimeUnit.MILLISECONDS);
            if (d2.m()) {
                return d2.i();
            }
            if (d2.k()) {
                throw new CancellationException("Task is already canceled");
            } else if (d2.l()) {
                throw new IllegalStateException(d2.h());
            } else {
                throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
            }
        } catch (InterruptedException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public final String r() {
        c cVar = this.b;
        cVar.a();
        return "[DEFAULT]".equals(cVar.b) ? BuildConfig.FLAVOR : this.b.c();
    }
}
