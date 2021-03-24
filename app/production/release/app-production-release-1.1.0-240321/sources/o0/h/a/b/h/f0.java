package o0.h.a.b.h;

import java.util.concurrent.Callable;

public final class f0 implements Runnable {
    public final /* synthetic */ e0 f;
    public final /* synthetic */ Callable g;

    public f0(e0 e0Var, Callable callable) {
        this.f = e0Var;
        this.g = callable;
    }

    public final void run() {
        try {
            this.f.p(this.g.call());
        } catch (Exception e) {
            this.f.o(e);
        }
    }
}
