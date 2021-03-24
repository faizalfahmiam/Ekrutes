package m0.a.a.a;

import a1.a.c.p.a;
import java.util.concurrent.TimeUnit;
import n0.z.b.p;
import n0.z.c.i;
import n0.z.c.j;
import y0.a0;
import y0.l0.c;
import y0.m0.a;

public final class f extends j implements p<a, a1.a.c.m.a, a0> {
    public static final f g = new f();

    public f() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public a0 h(a aVar, a1.a.c.m.a aVar2) {
        a1.a.c.m.a aVar3 = aVar2;
        if (aVar == null) {
            i.f("$receiver");
            throw null;
        } else if (aVar3 != null) {
            a0.a c = new a0().c();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            if (timeUnit != null) {
                c.y = c.b("timeout", 60, timeUnit);
                c.z = c.b("timeout", 60, timeUnit);
                c.A = c.b("timeout", 60, timeUnit);
                y0.m0.a aVar4 = new y0.m0.a(null, 1);
                aVar4.b = a.EnumC0263a.f;
                c.c.add(aVar4);
                return new a0(c);
            }
            i.f("unit");
            throw null;
        } else {
            i.f("it");
            throw null;
        }
    }
}
