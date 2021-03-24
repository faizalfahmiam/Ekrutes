package o0.h.a.b.b;

import java.util.concurrent.Callable;

public final class f0 extends d0 {
    public final Callable<String> e;

    public f0(Callable callable, e0 e0Var) {
        super(false, null, null);
        this.e = callable;
    }

    @Override // o0.h.a.b.b.d0
    public final String a() {
        try {
            return this.e.call();
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }
}
