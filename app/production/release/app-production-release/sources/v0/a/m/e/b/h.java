package v0.a.m.e.b;

import java.util.concurrent.atomic.AtomicInteger;
import v0.a.f;
import v0.a.m.c.a;

public final class h<T> extends AtomicInteger implements a<T>, Runnable {
    public final f<? super T> f;
    public final T g;

    public h(f<? super T> fVar, T t) {
        this.f = fVar;
        this.g = t;
    }

    public void clear() {
        lazySet(3);
    }

    @Override // v0.a.j.b
    public void f() {
        set(3);
    }

    public boolean isEmpty() {
        return get() != 1;
    }

    public boolean j(T t) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public T l() {
        if (get() != 1) {
            return null;
        }
        lazySet(3);
        return this.g;
    }

    @Override // v0.a.m.c.a
    public int m(int i) {
        if ((i & 1) == 0) {
            return 0;
        }
        lazySet(1);
        return 1;
    }

    public void run() {
        if (get() == 0 && compareAndSet(0, 2)) {
            this.f.d(this.g);
            if (get() == 2) {
                lazySet(3);
                this.f.a();
            }
        }
    }
}
