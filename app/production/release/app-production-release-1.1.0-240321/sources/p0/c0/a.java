package p0.c0;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

public final class a<T> implements h<T> {
    public final AtomicReference<h<T>> a;

    public a(h<? extends T> hVar) {
        this.a = new AtomicReference<>(hVar);
    }

    @Override // p0.c0.h
    public Iterator<T> iterator() {
        h<T> andSet = this.a.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
