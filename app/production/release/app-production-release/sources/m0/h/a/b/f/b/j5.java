package m0.h.a.b.f.b;

import java.util.List;
import java.util.concurrent.Callable;

public final class j5 implements Callable<List<t9>> {
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ g5 i;

    public j5(g5 g5Var, String str, String str2, String str3) {
        this.i = g5Var;
        this.f = str;
        this.g = str2;
        this.h = str3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<t9> call() {
        this.i.a.L();
        return this.i.a.E().E(this.f, this.g, this.h);
    }
}
