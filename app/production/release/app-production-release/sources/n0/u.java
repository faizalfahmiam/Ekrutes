package n0;

import java.io.Serializable;
import n0.z.b.a;
import n0.z.c.i;

public final class u<T> implements g<T>, Serializable {
    public a<? extends T> f;
    public Object g = r.a;

    public u(a<? extends T> aVar) {
        this.f = aVar;
    }

    @Override // n0.g
    public T getValue() {
        if (this.g == r.a) {
            a<? extends T> aVar = this.f;
            if (aVar != null) {
                this.g = aVar.invoke();
                this.f = null;
            } else {
                i.e();
                throw null;
            }
        }
        return (T) this.g;
    }

    public String toString() {
        return this.g != r.a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
