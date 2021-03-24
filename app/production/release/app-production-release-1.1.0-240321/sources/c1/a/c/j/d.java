package c1.a.c.j;

import c1.a.c.a;
import p0.z.c.i;

public final class d<T> extends c<T> {
    public T c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(a aVar, c1.a.c.h.a<T> aVar2) {
        super(aVar, aVar2);
        if (aVar != null) {
        } else {
            i.f("koin");
            throw null;
        }
    }

    @Override // c1.a.c.j.c
    public T a(b bVar) {
        T t;
        synchronized (this) {
            t = this.c;
            if (t == null) {
                t = (T) super.a(bVar);
            }
        }
        return t;
    }

    @Override // c1.a.c.j.c
    public T b(b bVar) {
        if (!(this.c != null)) {
            this.c = a(bVar);
        }
        T t = this.c;
        if (t != null) {
            return t;
        }
        throw new IllegalStateException("Single instance created couldn't return value".toString());
    }
}
