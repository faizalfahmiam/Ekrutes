package p0.a.a.a.u0.m;

import p0.a.a.a.u0.l.b;
import p0.a.a.a.u0.l.g;
import p0.a.a.a.u0.l.j;
import p0.a.a.a.u0.m.l1.f;
import p0.z.b.a;
import p0.z.c.i;

public final class g0 extends k1 {
    public final g<d0> g;
    public final j h;
    public final a<d0> i;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: p0.z.b.a<? extends p0.a.a.a.u0.m.d0> */
    /* JADX WARN: Multi-variable type inference failed */
    public g0(j jVar, a<? extends d0> aVar) {
        if (jVar != null) {
            this.h = jVar;
            this.i = aVar;
            this.g = jVar.a(aVar);
            return;
        }
        i.f("storageManager");
        throw null;
    }

    @Override // p0.a.a.a.u0.m.d0
    public d0 Y0(f fVar) {
        if (fVar != null) {
            return new g0(this.h, new f0(this, fVar));
        }
        i.f("kotlinTypeRefiner");
        throw null;
    }

    @Override // p0.a.a.a.u0.m.k1
    public d0 a1() {
        return (d0) this.g.invoke();
    }

    @Override // p0.a.a.a.u0.m.k1
    public boolean b1() {
        b.h hVar = (b.h) this.g;
        return (hVar.h == b.n.NOT_COMPUTED || hVar.h == b.n.COMPUTING) ? false : true;
    }
}
