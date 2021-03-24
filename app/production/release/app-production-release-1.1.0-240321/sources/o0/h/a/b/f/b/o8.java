package o0.h.a.b.f.b;

import java.util.Objects;

public final class o8 implements Runnable {
    public final /* synthetic */ o3 f;
    public final /* synthetic */ j8 g;

    public o8(j8 j8Var, o3 o3Var) {
        this.g = j8Var;
        this.f = o3Var;
    }

    public final void run() {
        synchronized (this.g) {
            this.g.a = false;
            if (!this.g.c.C()) {
                this.g.c.j().m.a("Connected to remote service");
                s7 s7Var = this.g.c;
                o3 o3Var = this.f;
                s7Var.b();
                Objects.requireNonNull(o3Var, "null reference");
                s7Var.d = o3Var;
                s7Var.G();
                s7Var.I();
            }
        }
    }
}
