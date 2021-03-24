package n0.a.a.a.u0.j.s;

import m0.b.a.a.a;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.k0;
import n0.z.c.i;

public final class w extends g<String> {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public w(String str) {
        super(str);
        if (str != null) {
        } else {
            i.f("value");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.s.g
    public d0 a(n0.a.a.a.u0.b.w wVar) {
        if (wVar != null) {
            k0 w = wVar.t().w();
            i.b(w, "module.builtIns.stringType");
            return w;
        }
        i.f("module");
        throw null;
    }

    @Override // n0.a.a.a.u0.j.s.g
    public String toString() {
        StringBuilder q = a.q('\"');
        q.append((String) this.a);
        q.append('\"');
        return q.toString();
    }
}
