package m0.h.c;

import m0.h.c.c0.a;
import m0.h.c.c0.b;
import m0.h.c.c0.c;

public class w extends x<T> {
    public final /* synthetic */ x a;

    public w(x xVar) {
        this.a = xVar;
    }

    @Override // m0.h.c.x
    public T a(a aVar) {
        if (aVar.g0() != b.NULL) {
            return (T) this.a.a(aVar);
        }
        aVar.c0();
        return null;
    }

    @Override // m0.h.c.x
    public void b(c cVar, T t) {
        if (t == null) {
            cVar.N();
        } else {
            this.a.b(cVar, t);
        }
    }
}
