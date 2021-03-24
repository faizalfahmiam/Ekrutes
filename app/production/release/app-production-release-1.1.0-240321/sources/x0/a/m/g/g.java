package x0.a.m.g;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;
import x0.a.j.b;
import x0.a.m.a.a;

public final class g extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, b {
    public static final Object g = new Object();
    public static final Object h = new Object();
    public static final Object i = new Object();
    public static final Object j = new Object();
    public final Runnable f;

    public g(Runnable runnable, a aVar) {
        super(3);
        this.f = runnable;
        lazySet(0, aVar);
    }

    public void a(Future<?> future) {
        Object obj;
        do {
            obj = get(1);
            if (obj != j) {
                if (obj == h) {
                    future.cancel(false);
                    return;
                } else if (obj == i) {
                    future.cancel(true);
                    return;
                }
            } else {
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        run();
        return null;
    }

    @Override // x0.a.j.b
    public void f() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5 = j;
        while (true) {
            Object obj6 = get(1);
            if (obj6 == obj5 || obj6 == (obj3 = h) || obj6 == (obj4 = i)) {
                break;
            }
            boolean z = get(2) != Thread.currentThread();
            if (z) {
                obj3 = obj4;
            }
            if (compareAndSet(1, obj6, obj3)) {
                if (obj6 != null) {
                    ((Future) obj6).cancel(z);
                }
            }
        }
        do {
            obj = get(0);
            if (obj == obj5 || obj == (obj2 = g) || obj == null) {
                return;
            }
        } while (!compareAndSet(0, obj, obj2));
        ((a) obj).a(this);
    }

    public void run() {
        Object obj;
        Object obj2;
        Object obj3 = i;
        Object obj4 = h;
        Object obj5 = g;
        Object obj6 = j;
        lazySet(2, Thread.currentThread());
        try {
            this.f.run();
        } catch (Throwable th) {
            lazySet(2, null);
            Object obj7 = get(0);
            if (!(obj7 == obj5 || !compareAndSet(0, obj7, obj6) || obj7 == null)) {
                ((a) obj7).a(this);
            }
            do {
                obj2 = get(1);
                if (obj2 == obj4 || obj2 == obj3) {
                    throw th;
                }
            } while (!compareAndSet(1, obj2, obj6));
            throw th;
        }
        lazySet(2, null);
        Object obj8 = get(0);
        if (!(obj8 == obj5 || !compareAndSet(0, obj8, obj6) || obj8 == null)) {
            ((a) obj8).a(this);
        }
        do {
            obj = get(1);
            if (obj == obj4 || obj == obj3) {
                return;
            }
        } while (!compareAndSet(1, obj, obj6));
    }
}
