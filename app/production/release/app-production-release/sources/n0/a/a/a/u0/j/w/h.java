package n0.a.a.a.u0.j.w;

import n0.a.a.a.u0.l.g;
import n0.z.c.i;

public final class h extends a {
    public final g<i> b;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: n0.a.a.a.u0.l.g<? extends n0.a.a.a.u0.j.w.i> */
    /* JADX WARN: Multi-variable type inference failed */
    public h(g<? extends i> gVar) {
        if (gVar != 0) {
            this.b = gVar;
        } else {
            i.f("scope");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.j.w.a
    public i g() {
        return (i) this.b.invoke();
    }
}
