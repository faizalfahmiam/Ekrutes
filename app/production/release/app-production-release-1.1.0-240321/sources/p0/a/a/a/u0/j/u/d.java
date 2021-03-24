package p0.a.a.a.u0.j.u;

import p0.a.a.a.u0.o.b;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.t;

public final class d extends b<p0.a.a.a.u0.b.b, p0.a.a.a.u0.b.b> {
    public final /* synthetic */ t a;
    public final /* synthetic */ l b;

    public d(t tVar, l lVar) {
        this.a = tVar;
        this.b = lVar;
    }

    @Override // p0.a.a.a.u0.o.d
    public Object a() {
        return this.a.f;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.a.a.a.u0.o.b, p0.a.a.a.u0.o.d
    public void b(p0.a.a.a.u0.b.b bVar) {
        T t = (T) bVar;
        if (t == null) {
            i.f("current");
            throw null;
        } else if (this.a.f == null && ((Boolean) this.b.i(t)).booleanValue()) {
            this.a.f = t;
        }
    }

    @Override // p0.a.a.a.u0.o.d
    public boolean c(Object obj) {
        if (((p0.a.a.a.u0.b.b) obj) != null) {
            return this.a.f == null;
        }
        i.f("current");
        throw null;
    }
}
