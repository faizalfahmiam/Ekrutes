package o0.h.a.b.f.b;

import android.text.TextUtils;
import java.util.List;
import o0.h.a.b.e.e.x9;

public final class q5 implements Runnable {
    public final /* synthetic */ n f;
    public final /* synthetic */ String g;
    public final /* synthetic */ g5 h;

    public q5(g5 g5Var, n nVar, String str) {
        this.h = g5Var;
        this.f = nVar;
        this.g = str;
    }

    public final void run() {
        k9 k9Var;
        String str;
        this.h.a.L();
        k9 k9Var2 = this.h.a;
        n nVar = this.f;
        String str2 = this.g;
        c4 U = k9Var2.E().U(str2);
        if (U == null || TextUtils.isEmpty(U.M())) {
            k9Var2.i.j().m.b("No app data available; dropping event", str2);
            return;
        }
        Boolean t = k9Var2.t(U);
        if (t == null) {
            if (!"_ui".equals(nVar.f)) {
                k9Var2.i.j().i.b("Could not find package. appId", w3.s(str2));
            }
        } else if (!t.booleanValue()) {
            k9Var2.i.j().f.b("App version does not match; dropping event. appId", w3.s(str2));
            return;
        }
        String v = U.v();
        String M = U.M();
        long N = U.N();
        String O = U.O();
        long P = U.P();
        long Q = U.Q();
        boolean T = U.T();
        String H = U.H();
        long g2 = U.g();
        boolean h2 = U.h();
        boolean i = U.i();
        String y = U.y();
        Boolean j = U.j();
        long S = U.S();
        List<String> k = U.k();
        if (x9.b()) {
            k9Var = k9Var2;
            if (k9Var2.i.g.s(U.o(), p.f17o0)) {
                str = U.B();
                k9Var.v(nVar, new w9(str2, v, M, N, O, P, Q, (String) null, T, false, H, g2, 0L, 0, h2, i, false, y, j, S, k, str));
            }
        } else {
            k9Var = k9Var2;
        }
        str = null;
        k9Var.v(nVar, new w9(str2, v, M, N, O, P, Q, (String) null, T, false, H, g2, 0L, 0, h2, i, false, y, j, S, k, str));
    }
}
