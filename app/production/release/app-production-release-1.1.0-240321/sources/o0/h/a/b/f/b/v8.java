package o0.h.a.b.f.b;

import java.util.Objects;
import o0.h.a.b.b.p.c;

public final class v8 implements Runnable {
    public final /* synthetic */ long f;
    public final /* synthetic */ w8 g;

    public v8(w8 w8Var, long j) {
        this.g = w8Var;
        this.f = j;
    }

    public final void run() {
        w8 w8Var = this.g;
        long j = this.f;
        w8Var.b();
        w8Var.y();
        w8Var.j().n.b("Activity resumed, time", Long.valueOf(j));
        if (w8Var.a.g.o(p.D0)) {
            if (w8Var.a.g.A().booleanValue() || w8Var.l().w.b()) {
                d9 d9Var = w8Var.e;
                d9Var.d.b();
                d9Var.c.c();
                d9Var.a = j;
                d9Var.b = j;
            }
            w8Var.f.a();
        } else {
            w8Var.f.a();
            if (w8Var.a.g.A().booleanValue()) {
                d9 d9Var2 = w8Var.e;
                d9Var2.d.b();
                d9Var2.c.c();
                d9Var2.a = j;
                d9Var2.b = j;
            }
        }
        f9 f9Var = w8Var.d;
        f9Var.a.b();
        if (f9Var.a.a.d()) {
            if (!f9Var.a.a.g.o(p.D0)) {
                f9Var.a.l().w.a(false);
            }
            Objects.requireNonNull((c) f9Var.a.a.n);
            f9Var.b(System.currentTimeMillis(), false);
        }
    }
}
