package n0.a.a.a.u0.d.a.b0;

import n0.a.a.a.u0.d.a.b0.o.e;
import n0.g;
import n0.z.c.i;

public final class h {
    public final g a;
    public final e b;
    public final c c;
    public final m d;
    public final g<e> e;

    public h(c cVar, m mVar, g<e> gVar) {
        if (cVar == null) {
            i.f("components");
            throw null;
        } else if (mVar == null) {
            i.f("typeParameterResolver");
            throw null;
        } else if (gVar != null) {
            this.c = cVar;
            this.d = mVar;
            this.e = gVar;
            this.a = gVar;
            this.b = new e(this, mVar);
        } else {
            i.f("delegateForDefaultTypeQualifiers");
            throw null;
        }
    }

    public final e a() {
        return (e) this.a.getValue();
    }
}
