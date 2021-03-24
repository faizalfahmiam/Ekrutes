package p0.a0;

import p0.a.j;
import p0.z.c.i;

public abstract class a<T> implements b<Object, T> {
    public T a;

    public a(T t) {
        this.a = t;
    }

    @Override // p0.a0.b
    public void a(Object obj, j<?> jVar, T t) {
        if (jVar == null) {
            i.f("property");
            throw null;
        } else if (c(jVar, this.a, t)) {
            this.a = t;
        }
    }

    @Override // p0.a0.b
    public T b(Object obj, j<?> jVar) {
        if (jVar != null) {
            return this.a;
        }
        i.f("property");
        throw null;
    }

    public boolean c(j<?> jVar, T t, T t2) {
        return true;
    }
}
