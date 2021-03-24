package o0.h.a.b.h;

import java.util.concurrent.CountDownLatch;

public final class k implements l {
    public final CountDownLatch a = new CountDownLatch(1);

    public k(f0 f0Var) {
    }

    @Override // o0.h.a.b.h.b
    public final void b() {
        this.a.countDown();
    }

    @Override // o0.h.a.b.h.e
    public final void c(Object obj) {
        this.a.countDown();
    }

    @Override // o0.h.a.b.h.d
    public final void d(Exception exc) {
        this.a.countDown();
    }
}
