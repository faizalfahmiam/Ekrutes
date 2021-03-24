package m0.a.a.a;

import a1.a.c.p.a;
import m0.a.a.b.a.c;
import n0.z.b.p;
import n0.z.c.i;
import n0.z.c.j;
import n0.z.c.u;

public final class e extends j implements p<a, a1.a.c.m.a, c> {
    public static final e g = new e();

    public e() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public c h(a aVar, a1.a.c.m.a aVar2) {
        a aVar3 = aVar;
        a1.a.c.m.a aVar4 = aVar2;
        if (aVar3 == null) {
            i.f("$receiver");
            throw null;
        } else if (aVar4 != null) {
            return new c((m0.a.a.b.a.a) aVar3.a(u.a(m0.a.a.b.a.a.class), null, null));
        } else {
            i.f("it");
            throw null;
        }
    }
}
