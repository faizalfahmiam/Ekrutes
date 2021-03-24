package p0;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p0.z.b.a;

public final class n<T> implements g<T>, Serializable {
    public static final AtomicReferenceFieldUpdater<n<?>, Object> h = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "g");
    public volatile a<? extends T> f;
    private volatile Object g = r.a;

    public n(a<? extends T> aVar) {
        this.f = aVar;
    }

    @Override // p0.g
    public T getValue() {
        T t = (T) this.g;
        r rVar = r.a;
        if (t != rVar) {
            return t;
        }
        a<? extends T> aVar = this.f;
        if (aVar != null) {
            T t2 = (T) aVar.invoke();
            if (h.compareAndSet(this, rVar, t2)) {
                this.f = null;
                return t2;
            }
        }
        return (T) this.g;
    }

    public String toString() {
        return this.g != r.a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
