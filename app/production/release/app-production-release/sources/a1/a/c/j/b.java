package a1.a.c.j;

import a1.a.c.m.a;
import n0.z.c.i;

public final class b {
    public final a a;
    public final a1.a.c.p.a b;
    public final n0.z.b.a<a> c;

    public b(a1.a.c.a aVar, a1.a.c.p.a aVar2, n0.z.b.a<a> aVar3) {
        a aVar4;
        if (aVar == null) {
            i.f("koin");
            throw null;
        } else if (aVar2 != null) {
            this.b = aVar2;
            this.c = aVar3;
            this.a = (aVar3 == null || (aVar4 = aVar3.invoke()) == null) ? new a(new Object[0]) : aVar4;
        } else {
            i.f("scope");
            throw null;
        }
    }
}
