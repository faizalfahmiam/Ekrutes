package m0.h.a.b.f.b;

import java.util.Objects;

public final class h5 implements Runnable {
    public final /* synthetic */ fa f;
    public final /* synthetic */ g5 g;

    public h5(g5 g5Var, fa faVar) {
        this.g = g5Var;
        this.f = faVar;
    }

    public final void run() {
        this.g.a.L();
        if (this.f.h.g() == null) {
            k9 k9Var = this.g.a;
            fa faVar = this.f;
            Objects.requireNonNull(k9Var);
            w9 b = k9Var.b(faVar.f);
            if (b != null) {
                k9Var.z(faVar, b);
                return;
            }
            return;
        }
        k9 k9Var2 = this.g.a;
        fa faVar2 = this.f;
        Objects.requireNonNull(k9Var2);
        w9 b2 = k9Var2.b(faVar2.f);
        if (b2 != null) {
            k9Var2.o(faVar2, b2);
        }
    }
}
