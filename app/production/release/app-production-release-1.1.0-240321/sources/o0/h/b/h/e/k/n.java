package o0.h.b.h.e.k;

import java.util.concurrent.Callable;

public class n implements Callable<Void> {
    public final /* synthetic */ t f;

    public n(t tVar) {
        this.f = tVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public Void call() {
        t.b(this.f);
        return null;
    }
}
