package s0.a.a;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s0.a.r;

public abstract class c<T> extends i {
    public static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_consensus");
    private volatile Object _consensus = b.a;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // s0.a.a.i
    public final Object a(Object obj) {
        Object obj2 = this._consensus;
        Object obj3 = b.a;
        if (obj2 == obj3) {
            obj2 = c(obj);
            boolean z = r.a;
            Object obj4 = this._consensus;
            if (obj4 != obj3) {
                obj2 = obj4;
            } else if (!a.compareAndSet(this, obj3, obj2)) {
                obj2 = this._consensus;
            }
        }
        b(obj, obj2);
        return obj2;
    }

    public abstract void b(T t, Object obj);

    public abstract Object c(T t);
}
