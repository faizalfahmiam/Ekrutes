package c1.a.c.j;

import c1.a.c.m.a;
import p0.z.c.i;

public final class b {
    public final a a;
    public final c1.a.c.p.a b;
    public final p0.z.b.a<a> c;

    public b(c1.a.c.a aVar, c1.a.c.p.a aVar2, p0.z.b.a<a> aVar3) {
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
