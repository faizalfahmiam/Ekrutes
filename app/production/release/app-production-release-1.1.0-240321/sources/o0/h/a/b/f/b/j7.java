package o0.h.a.b.f.b;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import com.karumi.dexter.BuildConfig;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import o0.h.a.b.b.p.c;
import o0.h.a.b.e.e.e9;
import o0.h.a.b.e.e.p9;
import o0.h.a.b.e.e.q9;

public final class j7 extends c5 {
    public volatile k7 c;
    public k7 d;
    public k7 e;
    public final Map<Activity, k7> f = new ConcurrentHashMap();
    public Activity g;
    public volatile boolean h;
    public volatile k7 i;
    public k7 j;
    public boolean k;
    public final Object l = new Object();
    public String m;

    public j7(a5 a5Var) {
        super(a5Var);
    }

    public static void B(k7 k7Var, Bundle bundle, boolean z) {
        if (bundle != null && k7Var != null && (!bundle.containsKey("_sc") || z)) {
            String str = k7Var.a;
            if (str != null) {
                bundle.putString("_sn", str);
            } else {
                bundle.remove("_sn");
            }
            String str2 = k7Var.b;
            if (str2 != null) {
                bundle.putString("_sc", str2);
            } else {
                bundle.remove("_sc");
            }
            bundle.putLong("_si", k7Var.c);
        } else if (bundle != null && k7Var == null && z) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    public static String y(String str) {
        String[] split = str.split("\\.");
        String str2 = split.length > 0 ? split[split.length - 1] : BuildConfig.FLAVOR;
        return str2.length() > 100 ? str2.substring(0, 100) : str2;
    }

    public final void A(Activity activity, k7 k7Var, boolean z) {
        k7 k7Var2;
        k7 k7Var3 = this.c == null ? this.d : this.c;
        if (k7Var.b == null) {
            k7Var2 = new k7(k7Var.a, activity != null ? y(activity.getClass().getCanonicalName()) : null, k7Var.c, k7Var.e);
        } else {
            k7Var2 = k7Var;
        }
        this.d = this.c;
        this.c = k7Var2;
        Objects.requireNonNull((c) this.a.n);
        h().v(new l7(this, k7Var2, k7Var3, SystemClock.elapsedRealtime(), z));
    }

    public final void C(k7 k7Var, k7 k7Var2, long j2, boolean z, Bundle bundle) {
        boolean z2;
        String str;
        long j3;
        k7 k7Var3;
        b();
        boolean z3 = false;
        if (this.a.g.o(p.U)) {
            z2 = z && this.e != null;
            if (z2) {
                D(this.e, true, j2);
            }
        } else {
            if (z && (k7Var3 = this.e) != null) {
                D(k7Var3, true, j2);
            }
            z2 = false;
        }
        if (k7Var2 == null || k7Var2.c != k7Var.c || !s9.q0(k7Var2.b, k7Var.b) || !s9.q0(k7Var2.a, k7Var.a)) {
            z3 = true;
        }
        if (z3) {
            Bundle bundle2 = new Bundle();
            if (this.a.g.o(p.D0)) {
                if (bundle == null) {
                    bundle2 = new Bundle();
                }
            }
            B(k7Var, bundle2, true);
            if (k7Var2 != null) {
                String str2 = k7Var2.a;
                if (str2 != null) {
                    bundle2.putString("_pn", str2);
                }
                String str3 = k7Var2.b;
                if (str3 != null) {
                    bundle2.putString("_pc", str3);
                }
                bundle2.putLong("_pi", k7Var2.c);
            }
            if (this.a.g.o(p.U) && z2) {
                if (!((p9) q9.g.a()).a() || !this.a.g.o(p.W) || !e9.b() || !this.a.g.o(p.A0)) {
                    j3 = t().e.b();
                } else {
                    d9 d9Var = t().e;
                    j3 = j2 - d9Var.b;
                    d9Var.b = j2;
                }
                if (j3 > 0) {
                    e().F(bundle2, j3);
                }
            }
            if (this.a.g.o(p.D0)) {
                if (!this.a.g.A().booleanValue()) {
                    bundle2.putLong("_mt", 1);
                }
                if (k7Var.e) {
                    str = "app";
                    f6 o = o();
                    Objects.requireNonNull(o.a);
                    o.b();
                    Objects.requireNonNull((c) o.a.n);
                    o.y(str, "_vs", System.currentTimeMillis(), bundle2);
                }
            }
            str = "auto";
            f6 o2 = o();
            Objects.requireNonNull(o2.a);
            o2.b();
            Objects.requireNonNull((c) o2.a.n);
            o2.y(str, "_vs", System.currentTimeMillis(), bundle2);
        }
        this.e = k7Var;
        if (this.a.g.o(p.D0) && k7Var.e) {
            this.j = k7Var;
        }
        s7 q = q();
        q.b();
        q.u();
        q.B(new z7(q, k7Var));
    }

    public final void D(k7 k7Var, boolean z, long j2) {
        a n = n();
        Objects.requireNonNull((c) this.a.n);
        n.u(SystemClock.elapsedRealtime());
        if (t().x(k7Var != null && k7Var.d, z, j2) && k7Var != null) {
            k7Var.d = false;
        }
    }

    public final void E(String str, k7 k7Var) {
        b();
        synchronized (this) {
            String str2 = this.m;
            if (str2 == null || str2.equals(str)) {
                this.m = str;
            }
        }
    }

    public final k7 F(Activity activity) {
        Objects.requireNonNull(activity, "null reference");
        k7 k7Var = this.f.get(activity);
        if (k7Var == null) {
            k7 k7Var2 = new k7(null, y(activity.getClass().getCanonicalName()), e().u0());
            this.f.put(activity, k7Var2);
            k7Var = k7Var2;
        }
        return (this.a.g.o(p.D0) && this.i != null) ? this.i : k7Var;
    }

    @Override // o0.h.a.b.f.b.c5
    public final boolean w() {
        return false;
    }

    public final k7 x(boolean z) {
        u();
        b();
        if (!this.a.g.o(p.D0) || !z) {
            return this.e;
        }
        k7 k7Var = this.e;
        return k7Var != null ? k7Var : this.j;
    }

    public final void z(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (this.a.g.A().booleanValue() && bundle != null && (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) != null) {
            this.f.put(activity, new k7(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
        }
    }
}
