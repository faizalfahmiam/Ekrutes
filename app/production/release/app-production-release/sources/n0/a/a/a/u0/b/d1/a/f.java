package n0.a.a.a.u0.b.d1.a;

import java.io.InputStream;
import n0.a.a.a.u0.d.a.d0.g;
import n0.a.a.a.u0.d.b.k;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.k.b.f0.a;
import n0.z.c.i;

public final class f implements k {
    public final ClassLoader a;

    public f(ClassLoader classLoader) {
        this.a = classLoader;
    }

    @Override // n0.a.a.a.u0.d.b.k
    public k.a a(g gVar) {
        String b;
        if (gVar != null) {
            b f = gVar.f();
            if (f == null || (b = f.b()) == null) {
                return null;
            }
            return d(b);
        }
        i.f("javaClass");
        throw null;
    }

    @Override // n0.a.a.a.u0.k.b.s
    public InputStream b(b bVar) {
        if (!bVar.h(n0.a.a.a.u0.a.g.e)) {
            return null;
        }
        return this.a.getResourceAsStream(a.m.a(bVar));
    }

    @Override // n0.a.a.a.u0.d.b.k
    public k.a c(n0.a.a.a.u0.f.a aVar) {
        String b = aVar.i().b();
        i.b(b, "relativeClassName.asString()");
        String v = n0.d0.g.v(b, '.', '$', false, 4);
        b h = aVar.h();
        i.b(h, "packageFqName");
        if (!h.d()) {
            v = aVar.h() + '.' + v;
        }
        return d(v);
    }

    public final k.a d(String str) {
        e e;
        Class<?> c3 = m0.k.a.a.c3(this.a, str);
        if (c3 == null || (e = e.e(c3)) == null) {
            return null;
        }
        return new k.a.b(e);
    }
}
