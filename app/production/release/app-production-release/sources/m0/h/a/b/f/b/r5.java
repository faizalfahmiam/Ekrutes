package m0.h.a.b.f.b;

import java.util.List;
import java.util.concurrent.Callable;

public final class r5 implements Callable<List<t9>> {
    public final /* synthetic */ w9 f;
    public final /* synthetic */ g5 g;

    public r5(g5 g5Var, w9 w9Var) {
        this.g = g5Var;
        this.f = w9Var;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<t9> call() {
        this.g.a.L();
        return this.g.a.E().C(this.f.f);
    }
}
