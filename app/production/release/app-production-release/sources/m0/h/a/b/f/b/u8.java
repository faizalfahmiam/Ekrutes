package m0.h.a.b.f.b;

import java.util.ArrayList;

public final class u8 implements Runnable {
    public final /* synthetic */ k9 f;
    public final /* synthetic */ Runnable g;

    public u8(k9 k9Var, Runnable runnable) {
        this.f = k9Var;
        this.g = runnable;
    }

    public final void run() {
        this.f.L();
        k9 k9Var = this.f;
        Runnable runnable = this.g;
        k9Var.O();
        if (k9Var.m == null) {
            k9Var.m = new ArrayList();
        }
        k9Var.m.add(runnable);
        this.f.K();
    }
}
