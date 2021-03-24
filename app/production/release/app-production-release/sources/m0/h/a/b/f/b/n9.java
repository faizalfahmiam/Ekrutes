package m0.h.a.b.f.b;

import java.util.concurrent.Callable;

public final class n9 implements Callable<String> {
    public final /* synthetic */ w9 f;
    public final /* synthetic */ k9 g;

    public n9(k9 k9Var, w9 w9Var) {
        this.g = k9Var;
        this.f = w9Var;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public final String call() {
        return this.g.A(this.f).s();
    }
}
