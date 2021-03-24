package p0;

import java.io.Serializable;
import p0.z.b.a;
import p0.z.c.i;

public final class o<T> implements g<T>, Serializable {
    public a<? extends T> f;
    public volatile Object g = r.a;
    public final Object h = this;

    public o(a aVar, Object obj, int i) {
        int i2 = i & 2;
        this.f = aVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p0.g
    public T getValue() {
        T t;
        T t2 = (T) this.g;
        r rVar = r.a;
        if (t2 != rVar) {
            return t2;
        }
        synchronized (this.h) {
            t = (T) this.g;
            if (t == rVar) {
                a<? extends T> aVar = this.f;
                if (aVar != null) {
                    Object invoke = aVar.invoke();
                    this.g = invoke;
                    this.f = null;
                    t = invoke;
                } else {
                    i.e();
                    throw null;
                }
            }
        }
        return t;
    }

    public String toString() {
        return this.g != r.a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
