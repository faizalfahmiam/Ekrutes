package o0.h.a.b.f.b;

import android.os.SystemClock;
import java.util.Objects;
import o0.h.a.b.b.p.c;

public final class c9 extends g {
    public final /* synthetic */ d9 e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c9(d9 d9Var, x5 x5Var) {
        super(x5Var);
        this.e = d9Var;
    }

    @Override // o0.h.a.b.f.b.g
    public final void a() {
        d9 d9Var = this.e;
        d9Var.d.b();
        Objects.requireNonNull((c) d9Var.d.a.n);
        d9Var.a(false, false, SystemClock.elapsedRealtime());
        a n = d9Var.d.n();
        Objects.requireNonNull((c) d9Var.d.a.n);
        n.u(SystemClock.elapsedRealtime());
    }
}
