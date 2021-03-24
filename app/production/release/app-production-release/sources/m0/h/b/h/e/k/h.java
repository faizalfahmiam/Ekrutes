package m0.h.b.h.e.k;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import m0.h.a.b.b.p.d;

public class h {
    public final ExecutorService a;
    public m0.h.a.b.h.h<Void> b = d.d(null);
    public final Object c = new Object();
    public ThreadLocal<Boolean> d = new ThreadLocal<>();

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            h.this.d.set(Boolean.TRUE);
        }
    }

    public h(ExecutorService executorService) {
        this.a = executorService;
        executorService.submit(new a());
    }

    public void a() {
        if (!Boolean.TRUE.equals(this.d.get())) {
            throw new IllegalStateException("Not running on background worker thread as intended.");
        }
    }

    public <T> m0.h.a.b.h.h<T> b(Callable<T> callable) {
        m0.h.a.b.h.h hVar;
        synchronized (this.c) {
            hVar = (m0.h.a.b.h.h<TContinuationResult>) this.b.f(this.a, new j(this, callable));
            this.b = hVar.f(this.a, new k(this));
        }
        return hVar;
    }

    public <T> m0.h.a.b.h.h<T> c(Callable<m0.h.a.b.h.h<T>> callable) {
        m0.h.a.b.h.h hVar;
        synchronized (this.c) {
            hVar = (m0.h.a.b.h.h<TContinuationResult>) this.b.g(this.a, new j(this, callable));
            this.b = hVar.f(this.a, new k(this));
        }
        return hVar;
    }
}
