package o0.h.a.b.f.b;

import android.os.Handler;
import java.util.Objects;
import o0.h.a.b.b.p.c;
import o0.h.a.b.e.e.dc;

public abstract class g {
    public static volatile Handler d;
    public final x5 a;
    public final Runnable b;
    public volatile long c;

    public g(x5 x5Var) {
        Objects.requireNonNull(x5Var, "null reference");
        this.a = x5Var;
        this.b = new i(this, x5Var);
    }

    public abstract void a();

    public final void b(long j) {
        c();
        if (j >= 0) {
            Objects.requireNonNull((c) this.a.i());
            this.c = System.currentTimeMillis();
            if (!d().postDelayed(this.b, j)) {
                this.a.j().f.b("Failed to schedule delayed post. time", Long.valueOf(j));
            }
        }
    }

    public final void c() {
        this.c = 0;
        d().removeCallbacks(this.b);
    }

    public final Handler d() {
        Handler handler;
        if (d != null) {
            return d;
        }
        synchronized (g.class) {
            if (d == null) {
                d = new dc(this.a.k().getMainLooper());
            }
            handler = d;
        }
        return handler;
    }
}
