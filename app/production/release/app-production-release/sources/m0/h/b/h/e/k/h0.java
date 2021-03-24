package m0.h.b.h.e.k;

import java.util.concurrent.Callable;
import m0.h.b.h.e.b;

public class h0 implements Callable<Boolean> {
    public final /* synthetic */ g0 f;

    public h0(g0 g0Var) {
        this.f = g0Var;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public Boolean call() {
        t tVar = this.f.g;
        boolean z = true;
        if (!tVar.c.b().exists()) {
            String h = tVar.h();
            if (h == null || !tVar.o.h(h)) {
                z = false;
            }
        } else {
            b.a.b("Found previous crash marker.");
            tVar.c.b().delete();
        }
        return Boolean.valueOf(z);
    }
}
