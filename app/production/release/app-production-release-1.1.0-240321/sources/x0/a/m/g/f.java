package x0.a.m.g;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import x0.a.j.b;
import x0.a.m.b.a;

/* JADX WARN: Incorrect class signature, class is equals to this class: Lx0/a/m/g/f;Ljava/util/concurrent/Callable<Ljava/lang/Void;>; */
public final class f extends AtomicReference implements Callable<Void>, b {
    public static final FutureTask<Void> h;
    public static final FutureTask<Void> i;
    public final Runnable f;
    public Thread g;

    static {
        Runnable runnable = a.a;
        h = new FutureTask<>(runnable, null);
        i = new FutureTask<>(runnable, null);
    }

    public f(Runnable runnable) {
        this.f = runnable;
    }

    public final void a(Future future) {
        Future future2;
        do {
            future2 = (Future) get();
            if (future2 != h) {
                if (future2 == i) {
                    future.cancel(this.g != Thread.currentThread());
                    return;
                }
            } else {
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public Void call() {
        this.g = Thread.currentThread();
        try {
            this.f.run();
            return null;
        } finally {
            lazySet(h);
            this.g = null;
        }
    }

    @Override // x0.a.j.b
    public final void f() {
        FutureTask<Void> futureTask;
        Future future = (Future) get();
        if (future != h && future != (futureTask = i) && compareAndSet(future, futureTask) && future != null) {
            future.cancel(this.g != Thread.currentThread());
        }
    }
}
