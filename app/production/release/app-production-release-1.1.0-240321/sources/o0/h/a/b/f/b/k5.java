package o0.h.a.b.f.b;

import java.util.List;
import java.util.concurrent.Callable;

public final class k5 implements Callable<List<t9>> {
    public final /* synthetic */ w9 f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ g5 i;

    public k5(g5 g5Var, w9 w9Var, String str, String str2) {
        this.i = g5Var;
        this.f = w9Var;
        this.g = str;
        this.h = str2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<t9> call() {
        this.i.a.L();
        return this.i.a.E().E(this.f.f, this.g, this.h);
    }
}
