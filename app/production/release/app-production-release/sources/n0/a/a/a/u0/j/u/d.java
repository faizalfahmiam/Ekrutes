package n0.a.a.a.u0.j.u;

import n0.a.a.a.u0.o.b;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.t;

public final class d extends b<n0.a.a.a.u0.b.b, n0.a.a.a.u0.b.b> {
    public final /* synthetic */ t a;
    public final /* synthetic */ l b;

    public d(t tVar, l lVar) {
        this.a = tVar;
        this.b = lVar;
    }

    @Override // n0.a.a.a.u0.o.d
    public Object a() {
        return this.a.f;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.a.a.a.u0.o.b, n0.a.a.a.u0.o.d
    public void b(n0.a.a.a.u0.b.b bVar) {
        T t = (T) bVar;
        if (t == null) {
            i.f("current");
            throw null;
        } else if (this.a.f == null && ((Boolean) this.b.i(t)).booleanValue()) {
            this.a.f = t;
        }
    }

    @Override // n0.a.a.a.u0.o.d
    public boolean c(Object obj) {
        if (((n0.a.a.a.u0.b.b) obj) != null) {
            return this.a.f == null;
        }
        i.f("current");
        throw null;
    }
}
