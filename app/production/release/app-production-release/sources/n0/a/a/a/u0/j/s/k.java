package n0.a.a.a.u0.j.s;

import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.f.a;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.j.g;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.k0;
import n0.l;
import n0.z.c.i;

public final class k extends g<l<? extends a, ? extends d>> {
    public final a b;
    public final d c;

    public k(a aVar, d dVar) {
        super(new l(aVar, dVar));
        this.b = aVar;
        this.c = dVar;
    }

    @Override // n0.a.a.a.u0.j.s.g
    public d0 a(w wVar) {
        k0 p;
        e eVar = null;
        if (wVar != null) {
            e h0 = m0.k.a.a.h0(wVar, this.b);
            if (h0 != null) {
                if (g.q(h0)) {
                    eVar = h0;
                }
                if (!(eVar == null || (p = eVar.p()) == null)) {
                    return p;
                }
            }
            StringBuilder s = m0.b.a.a.a.s("Containing class for error-class based enum entry ");
            s.append(this.b);
            s.append('.');
            s.append(this.c);
            k0 d = n0.a.a.a.u0.m.w.d(s.toString());
            i.b(d, "ErrorUtils.createErrorTy…mClassId.$enumEntryName\")");
            return d;
        }
        i.f("module");
        throw null;
    }

    @Override // n0.a.a.a.u0.j.s.g
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b.j());
        sb.append('.');
        sb.append(this.c);
        return sb.toString();
    }
}
