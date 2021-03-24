package o0.h.a.b.e.e;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import o0.h.a.b.f.b.d6;

public class h {
    public static volatile h i;
    public static Boolean j;
    public final String a;
    public final o0.h.a.b.b.p.b b;
    public final ExecutorService c;
    public final o0.h.a.b.f.a.a d;
    public List<Pair<d6, c>> e;
    public int f;
    public boolean g;
    public gc h;

    public abstract class a implements Runnable {
        public final long f = System.currentTimeMillis();
        public final long g;
        public final boolean h;

        public a(boolean z) {
            Objects.requireNonNull((o0.h.a.b.b.p.c) h.this.b);
            Objects.requireNonNull((o0.h.a.b.b.p.c) h.this.b);
            this.g = SystemClock.elapsedRealtime();
            this.h = z;
        }

        public abstract void a();

        public void b() {
        }

        public void run() {
            if (h.this.g) {
                b();
                return;
            }
            try {
                a();
            } catch (Exception e) {
                h.this.b(e, false, this.h);
                b();
            }
        }
    }

    public class b implements Application.ActivityLifecycleCallbacks {
        public b() {
        }

        public final void onActivityCreated(Activity activity, Bundle bundle) {
            h hVar = h.this;
            hVar.c.execute(new e0(this, activity, bundle));
        }

        public final void onActivityDestroyed(Activity activity) {
            h hVar = h.this;
            hVar.c.execute(new j0(this, activity));
        }

        public final void onActivityPaused(Activity activity) {
            h hVar = h.this;
            hVar.c.execute(new f0(this, activity));
        }

        public final void onActivityResumed(Activity activity) {
            h hVar = h.this;
            hVar.c.execute(new g0(this, activity));
        }

        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            ec ecVar = new ec();
            h hVar = h.this;
            hVar.c.execute(new h0(this, activity, ecVar));
            Bundle I = ecVar.I(50);
            if (I != null) {
                bundle.putAll(I);
            }
        }

        public final void onActivityStarted(Activity activity) {
            h hVar = h.this;
            hVar.c.execute(new d0(this, activity));
        }

        public final void onActivityStopped(Activity activity) {
            h hVar = h.this;
            hVar.c.execute(new i0(this, activity));
        }
    }

    public static class c extends b {
        public final d6 a;

        public c(d6 d6Var) {
            this.a = d6Var;
        }

        @Override // o0.h.a.b.e.e.c
        public final int a() {
            return System.identityHashCode(this.a);
        }

        @Override // o0.h.a.b.e.e.c
        public final void k(String str, String str2, Bundle bundle, long j) {
            this.a.a(str, str2, bundle, j);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0077  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public h(android.content.Context r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, android.os.Bundle r13) {
        /*
        // Method dump skipped, instructions count: 198
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.e.e.h.<init>(android.content.Context, java.lang.String, java.lang.String, java.lang.String, android.os.Bundle):void");
    }

    public static h a(Context context, String str, String str2, String str3, Bundle bundle) {
        Objects.requireNonNull(context, "null reference");
        if (i == null) {
            synchronized (h.class) {
                if (i == null) {
                    i = new h(context, null, null, null, bundle);
                }
            }
        }
        return i;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0031  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void d(android.content.Context r7) {
        /*
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Class<o0.h.a.b.e.e.h> r1 = o0.h.a.b.e.e.h.class
            monitor-enter(r1)
            java.lang.Boolean r2 = o0.h.a.b.e.e.h.j     // Catch:{ Exception -> 0x0052 }
            if (r2 == 0) goto L_0x000b
        L_0x0009:
            monitor-exit(r1)     // Catch:{ all -> 0x0050 }
            goto L_0x005d
        L_0x000b:
            java.lang.String r2 = "app_measurement_internal_disable_startup_flags"
            o0.g.a.a.c.e(r2)
            r3 = 0
            o0.h.a.b.b.q.a r4 = o0.h.a.b.b.q.b.a(r7)     // Catch:{ NameNotFoundException -> 0x002b }
            java.lang.String r5 = r7.getPackageName()     // Catch:{ NameNotFoundException -> 0x002b }
            r6 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r4 = r4.a(r5, r6)     // Catch:{ NameNotFoundException -> 0x002b }
            if (r4 == 0) goto L_0x002b
            android.os.Bundle r4 = r4.metaData     // Catch:{ NameNotFoundException -> 0x002b }
            if (r4 != 0) goto L_0x0026
            goto L_0x002b
        L_0x0026:
            boolean r2 = r4.getBoolean(r2)     // Catch:{ NameNotFoundException -> 0x002b }
            goto L_0x002c
        L_0x002b:
            r2 = 0
        L_0x002c:
            if (r2 == 0) goto L_0x0031
            o0.h.a.b.e.e.h.j = r0
            goto L_0x0009
        L_0x0031:
            java.lang.String r2 = "com.google.android.gms.measurement.prefs"
            android.content.SharedPreferences r7 = r7.getSharedPreferences(r2, r3)
            java.lang.String r2 = "allow_remote_dynamite"
            boolean r2 = r7.getBoolean(r2, r3)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            o0.h.a.b.e.e.h.j = r2
            android.content.SharedPreferences$Editor r7 = r7.edit()
            java.lang.String r2 = "allow_remote_dynamite"
            r7.remove(r2)
            r7.apply()
            goto L_0x0009
        L_0x0050:
            r7 = move-exception
            goto L_0x005e
        L_0x0052:
            r7 = move-exception
            java.lang.String r2 = "FA"
            java.lang.String r3 = "Exception reading flag from SharedPreferences."
            android.util.Log.e(r2, r3, r7)
            o0.h.a.b.e.e.h.j = r0
            goto L_0x0009
        L_0x005d:
            return
        L_0x005e:
            monitor-exit(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.e.e.h.d(android.content.Context):void");
    }

    public static boolean e(String str, String str2) {
        boolean z;
        if (!(str2 == null || str == null)) {
            try {
                Class.forName("com.google.firebase.analytics.FirebaseAnalytics");
                z = true;
            } catch (ClassNotFoundException unused) {
                z = false;
            }
            if (!z) {
                return true;
            }
        }
        return false;
    }

    public final void b(Exception exc, boolean z, boolean z2) {
        this.g |= z;
        if (z) {
            Log.w(this.a, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z2) {
            this.c.execute(new x(this, "Error with data collection. Data lost.", exc));
        }
        Log.w(this.a, "Error with data collection. Data lost.", exc);
    }

    public final void c(String str, String str2, Bundle bundle) {
        this.c.execute(new c0(this, null, str, str2, bundle, true, true));
    }
}
