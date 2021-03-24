package o0.h.a.b.f.b;

import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import o0.h.a.b.e.e.l9;

public final class n6 implements Runnable {
    public final /* synthetic */ long f;
    public final /* synthetic */ f6 g;

    public n6(f6 f6Var, long j) {
        this.g = f6Var;
        this.f = j;
    }

    public final void run() {
        f6 f6Var = this.g;
        long j = this.f;
        f6Var.b();
        Objects.requireNonNull(f6Var.a);
        f6Var.u();
        f6Var.j().m.a("Resetting analytics data (FE)");
        w8 t = f6Var.t();
        t.b();
        d9 d9Var = t.e;
        d9Var.c.c();
        d9Var.a = 0;
        d9Var.b = 0;
        boolean d = f6Var.a.d();
        j4 l = f6Var.l();
        l.j.b(j);
        if (!TextUtils.isEmpty(l.l().z.a())) {
            l.z.b(null);
        }
        if (l9.b() && l.a.g.o(p.f23w0)) {
            l.u.b(0);
        }
        if (!l.a.g.x()) {
            l.v(!d);
        }
        l.A.b(null);
        l.B.b(0);
        l.C.b(null);
        s7 q = f6Var.q();
        q.b();
        Objects.requireNonNull(q.a);
        q.u();
        w9 x = q.x(false);
        q.F();
        q.s().z();
        q.B(new v7(q, x));
        if (l9.b() && f6Var.a.g.o(p.f23w0)) {
            f6Var.t().d.a();
        }
        f6Var.i = !d;
        s7 q2 = this.g.q();
        AtomicReference atomicReference = new AtomicReference();
        q2.b();
        q2.u();
        q2.B(new u7(q2, atomicReference, q2.x(false)));
    }
}
