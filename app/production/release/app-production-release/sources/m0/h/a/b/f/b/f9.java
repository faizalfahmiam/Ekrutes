package m0.h.a.b.f.b;

import android.app.ActivityManager;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Objects;
import m0.h.a.b.b.p.c;
import m0.h.a.b.e.e.s8;

public final class f9 {
    public final /* synthetic */ w8 a;

    public f9(w8 w8Var) {
        this.a = w8Var;
    }

    public final void a() {
        this.a.b();
        j4 l = this.a.l();
        Objects.requireNonNull((c) this.a.a.n);
        if (l.t(System.currentTimeMillis())) {
            this.a.l().r.a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                this.a.j().n.a("Detected application was in foreground");
                Objects.requireNonNull((c) this.a.a.n);
                c(System.currentTimeMillis(), false);
            }
        }
    }

    public final void b(long j, boolean z) {
        this.a.b();
        this.a.y();
        if (this.a.l().t(j)) {
            this.a.l().r.a(true);
        }
        this.a.l().u.b(j);
        if (this.a.l().r.b()) {
            c(j, z);
        }
    }

    public final void c(long j, boolean z) {
        this.a.b();
        if (this.a.a.d()) {
            this.a.l().u.b(j);
            Objects.requireNonNull((c) this.a.a.n);
            this.a.j().n.b("Session started, time", Long.valueOf(SystemClock.elapsedRealtime()));
            Long valueOf = Long.valueOf(j / 1000);
            this.a.o().E("auto", "_sid", valueOf, j);
            this.a.l().r.a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", valueOf.longValue());
            if (this.a.a.g.o(p.f25q0) && z) {
                bundle.putLong("_aib", 1);
            }
            this.a.o().y("auto", "_s", j, bundle);
            if (s8.b() && this.a.a.g.o(p.f30v0)) {
                String a2 = this.a.l().z.a();
                if (!TextUtils.isEmpty(a2)) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("_ffr", a2);
                    this.a.o().y("auto", "_ssr", j, bundle2);
                }
            }
        }
    }
}
