package o0.h.a.b.f.b;

import java.util.Objects;
import o0.h.a.b.b.p.c;

public final class y8 implements Runnable {
    public final /* synthetic */ long f;
    public final /* synthetic */ w8 g;

    public y8(w8 w8Var, long j) {
        this.g = w8Var;
        this.f = j;
    }

    public final void run() {
        w8 w8Var = this.g;
        long j = this.f;
        w8Var.b();
        w8Var.y();
        w8Var.j().n.b("Activity paused, time", Long.valueOf(j));
        x8 x8Var = w8Var.f;
        if (x8Var.b.a.g.o(p.f18p0)) {
            Objects.requireNonNull((c) x8Var.b.a.n);
            a9 a9Var = new a9(x8Var, System.currentTimeMillis(), j);
            x8Var.a = a9Var;
            x8Var.b.c.postDelayed(a9Var, 2000);
        }
        if (w8Var.a.g.A().booleanValue()) {
            w8Var.e.c.c();
        }
        f9 f9Var = w8Var.d;
        if (!f9Var.a.a.g.o(p.D0)) {
            f9Var.a.l().w.a(true);
        }
    }
}
