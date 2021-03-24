package m0.h.a.b.f.b;

import java.lang.Thread;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class x4 extends y5 {
    public static final AtomicLong k = new AtomicLong(Long.MIN_VALUE);
    public b5 c;
    public b5 d;
    public final PriorityBlockingQueue<y4<?>> e = new PriorityBlockingQueue<>();
    public final BlockingQueue<y4<?>> f = new LinkedBlockingQueue();
    public final Thread.UncaughtExceptionHandler g = new z4(this, "Thread death: Uncaught exception on worker thread");
    public final Thread.UncaughtExceptionHandler h = new z4(this, "Thread death: Uncaught exception on network thread");
    public final Object i = new Object();
    public final Semaphore j = new Semaphore(2);

    public x4(a5 a5Var) {
        super(a5Var);
    }

    @Override // m0.h.a.b.f.b.v5
    public final void a() {
        if (Thread.currentThread() != this.d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // m0.h.a.b.f.b.v5
    public final void b() {
        if (Thread.currentThread() != this.c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // m0.h.a.b.f.b.y5
    public final boolean q() {
        return false;
    }

    public final <T> T s(AtomicReference<T> atomicReference, long j2, String str, Runnable runnable) {
        synchronized (atomicReference) {
            h().v(runnable);
            try {
                atomicReference.wait(j2);
            } catch (InterruptedException unused) {
                j().i.a(str.length() != 0 ? "Interrupted waiting for ".concat(str) : new String("Interrupted waiting for "));
                return null;
            }
        }
        T t = atomicReference.get();
        if (t == null) {
            j().i.a(str.length() != 0 ? "Timed out waiting for ".concat(str) : new String("Timed out waiting for "));
        }
        return t;
    }

    public final <V> Future<V> t(Callable<V> callable) {
        n();
        y4<?> y4Var = new y4<>(this, callable, false, "Task exception on worker thread");
        if (Thread.currentThread() == this.c) {
            if (!this.e.isEmpty()) {
                j().i.a("Callable skipped the worker queue.");
            }
            y4Var.run();
        } else {
            u(y4Var);
        }
        return y4Var;
    }

    public final void u(y4<?> y4Var) {
        synchronized (this.i) {
            this.e.add(y4Var);
            b5 b5Var = this.c;
            if (b5Var == null) {
                b5 b5Var2 = new b5(this, "Measurement Worker", this.e);
                this.c = b5Var2;
                b5Var2.setUncaughtExceptionHandler(this.g);
                this.c.start();
            } else {
                synchronized (b5Var.f) {
                    b5Var.f.notifyAll();
                }
            }
        }
    }

    public final void v(Runnable runnable) {
        n();
        Objects.requireNonNull(runnable, "null reference");
        u(new y4<>(this, runnable, "Task exception on worker thread"));
    }

    public final void w(Runnable runnable) {
        n();
        y4<?> y4Var = new y4<>(this, runnable, "Task exception on network thread");
        synchronized (this.i) {
            this.f.add(y4Var);
            b5 b5Var = this.d;
            if (b5Var == null) {
                b5 b5Var2 = new b5(this, "Measurement Network", this.f);
                this.d = b5Var2;
                b5Var2.setUncaughtExceptionHandler(this.h);
                this.d.start();
            } else {
                synchronized (b5Var.f) {
                    b5Var.f.notifyAll();
                }
            }
        }
    }

    public final boolean x() {
        return Thread.currentThread() == this.c;
    }
}
