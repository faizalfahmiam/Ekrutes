package o0.a.a.a;

import c1.a.c.p.a;
import o0.a.a.b.c.c;
import p0.z.b.p;
import p0.z.c.i;
import p0.z.c.u;

public final class j extends p0.z.c.j implements p<a, c1.a.c.m.a, o0.a.a.b.d.a> {
    public static final j g = new j();

    public j() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // p0.z.b.p
    public o0.a.a.b.d.a h(a aVar, c1.a.c.m.a aVar2) {
        a aVar3 = aVar;
        c1.a.c.m.a aVar4 = aVar2;
        if (aVar3 == null) {
            i.f("$receiver");
            throw null;
        } else if (aVar4 != null) {
            return new o0.a.a.b.d.a((c) aVar3.a(u.a(c.class), null, null), (o0.a.a.b.b.a) aVar3.a(u.a(o0.a.a.b.b.a.class), null, null), (o0.a.a.b.a.c) aVar3.a(u.a(o0.a.a.b.a.c.class), null, null));
        } else {
            i.f("it");
            throw null;
        }
    }
}
