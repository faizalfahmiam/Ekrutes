package o0.h.b.h.e.k;

import java.util.concurrent.Callable;

public class i implements Callable<Void> {
    public final /* synthetic */ Runnable f;

    public i(h hVar, Runnable runnable) {
        this.f = runnable;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public Void call() {
        this.f.run();
        return null;
    }
}
