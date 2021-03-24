package m0.h.a.b.f.b;

import java.util.Objects;
import m0.h.a.b.b.p.c;

public final class j9 implements Runnable {
    public final /* synthetic */ p9 f;
    public final /* synthetic */ k9 g;

    public j9(k9 k9Var, p9 p9Var) {
        this.g = k9Var;
        this.f = p9Var;
    }

    public final void run() {
        k9 k9Var = this.g;
        k9Var.i.h().b();
        e eVar = new e(k9Var);
        eVar.n();
        k9Var.c = eVar;
        k9Var.i.g.c = k9Var.a;
        x9 x9Var = new x9(k9Var);
        x9Var.n();
        k9Var.f = x9Var;
        i7 i7Var = new i7(k9Var);
        i7Var.n();
        k9Var.h = i7Var;
        h9 h9Var = new h9(k9Var);
        h9Var.n();
        k9Var.e = h9Var;
        k9Var.d = new h4(k9Var);
        if (k9Var.n != k9Var.o) {
            k9Var.i.j().f.c("Not all upload components initialized", Integer.valueOf(k9Var.n), Integer.valueOf(k9Var.o));
        }
        k9Var.j = true;
        k9 k9Var2 = this.g;
        k9Var2.i.h().b();
        k9Var2.E().j0();
        if (k9Var2.i.q().e.a() == 0) {
            n4 n4Var = k9Var2.i.q().e;
            Objects.requireNonNull((c) k9Var2.i.n);
            n4Var.b(System.currentTimeMillis());
        }
        k9Var2.R();
    }
}
