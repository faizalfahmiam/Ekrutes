package m0.h.b.h.e.k;

import java.util.concurrent.Callable;
import m0.h.a.b.h.h;
import m0.h.b.h.e.s.e;

public class f0 implements Callable<h<Void>> {
    public final /* synthetic */ e f;
    public final /* synthetic */ g0 g;

    public f0(g0 g0Var, e eVar) {
        this.g = g0Var;
        this.f = eVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public h<Void> call() {
        return g0.a(this.g, this.f);
    }
}
