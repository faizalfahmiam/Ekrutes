package m0.a.a.a;

import a1.a.c.p.a;
import m0.a.a.b.c.c;
import n0.z.b.p;
import n0.z.c.i;
import n0.z.c.u;

public final class j extends n0.z.c.j implements p<a, a1.a.c.m.a, m0.a.a.b.d.a> {
    public static final j g = new j();

    public j() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public m0.a.a.b.d.a h(a aVar, a1.a.c.m.a aVar2) {
        a aVar3 = aVar;
        a1.a.c.m.a aVar4 = aVar2;
        if (aVar3 == null) {
            i.f("$receiver");
            throw null;
        } else if (aVar4 != null) {
            return new m0.a.a.b.d.a((c) aVar3.a(u.a(c.class), null, null), (m0.a.a.b.b.a) aVar3.a(u.a(m0.a.a.b.b.a.class), null, null), (m0.a.a.b.a.c) aVar3.a(u.a(m0.a.a.b.a.c.class), null, null));
        } else {
            i.f("it");
            throw null;
        }
    }
}
