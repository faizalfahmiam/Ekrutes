package o0.h.a.b.f.b;

import android.os.Bundle;

public final /* synthetic */ class z8 implements Runnable {
    public final a9 f;

    public z8(a9 a9Var) {
        this.f = a9Var;
    }

    public final void run() {
        a9 a9Var = this.f;
        x8 x8Var = a9Var.h;
        long j = a9Var.f;
        long j2 = a9Var.g;
        x8Var.b.b();
        x8Var.b.j().m.a("Application going to the background");
        boolean z = true;
        if (x8Var.b.a.g.o(p.D0)) {
            x8Var.b.l().w.a(true);
        }
        Bundle bundle = new Bundle();
        if (!x8Var.b.a.g.A().booleanValue()) {
            x8Var.b.e.c.c();
            if (x8Var.b.a.g.o(p.f19s0)) {
                d9 d9Var = x8Var.b.e;
                d9Var.b = j2;
                bundle.putLong("_et", j2 - d9Var.b);
                j7.B(x8Var.b.r().x(true), bundle, true);
            } else {
                z = false;
            }
            x8Var.b.x(false, z, j2);
        }
        x8Var.b.o().y("auto", "_ab", j, bundle);
    }
}
