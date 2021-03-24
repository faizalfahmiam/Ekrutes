package o0.h.a.b.f.b;

import android.os.Bundle;
import java.util.Map;

public final class a extends b2 {
    public final Map<String, Long> b = new u0.e.a();
    public final Map<String, Integer> c = new u0.e.a();
    public long d;

    public a(a5 a5Var) {
        super(a5Var);
    }

    public final void u(long j) {
        k7 x = r().x(false);
        for (String str : this.b.keySet()) {
            x(str, j - this.b.get(str).longValue(), x);
        }
        if (!this.b.isEmpty()) {
            v(j - this.d, x);
        }
        y(j);
    }

    public final void v(long j, k7 k7Var) {
        if (k7Var == null) {
            j().n.a("Not logging ad exposure. No active activity");
        } else if (j < 1000) {
            j().n.b("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j);
            j7.B(k7Var, bundle, true);
            o().B("am", "_xa", bundle);
        }
    }

    public final void w(String str, long j) {
        if (str == null || str.length() == 0) {
            j().f.a("Ad unit id must be a non-empty string");
        } else {
            h().v(new a1(this, str, j));
        }
    }

    public final void x(String str, long j, k7 k7Var) {
        if (k7Var == null) {
            j().n.a("Not logging ad unit exposure. No active activity");
        } else if (j < 1000) {
            j().n.b("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j));
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j);
            j7.B(k7Var, bundle, true);
            o().B("am", "_xu", bundle);
        }
    }

    public final void y(long j) {
        for (String str : this.b.keySet()) {
            this.b.put(str, Long.valueOf(j));
        }
        if (!this.b.isEmpty()) {
            this.d = j;
        }
    }

    public final void z(String str, long j) {
        if (str == null || str.length() == 0) {
            j().f.a("Ad unit id must be a non-empty string");
        } else {
            h().v(new z(this, str, j));
        }
    }
}
