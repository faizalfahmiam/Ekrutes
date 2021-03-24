package n0.a.a.a.u0.b.d1.a;

import java.util.Set;
import n0.a.a.a.u0.b.d1.b.b0;
import n0.a.a.a.u0.b.d1.b.q;
import n0.a.a.a.u0.d.a.d0.g;
import n0.a.a.a.u0.d.a.d0.t;
import n0.a.a.a.u0.d.a.n;
import n0.a.a.a.u0.f.a;
import n0.a.a.a.u0.f.b;
import n0.z.c.i;

public final class d implements n {
    public final ClassLoader a;

    public d(ClassLoader classLoader) {
        this.a = classLoader;
    }

    @Override // n0.a.a.a.u0.d.a.n
    public t a(b bVar) {
        if (bVar != null) {
            return new b0(bVar);
        }
        i.f("fqName");
        throw null;
    }

    @Override // n0.a.a.a.u0.d.a.n
    public g b(n.a aVar) {
        a aVar2 = aVar.a;
        b h = aVar2.h();
        i.b(h, "classId.packageFqName");
        String b = aVar2.i().b();
        i.b(b, "classId.relativeClassName.asString()");
        String v = n0.d0.g.v(b, '.', '$', false, 4);
        if (!h.d()) {
            v = h.b() + "." + v;
        }
        Class<?> c3 = m0.k.a.a.c3(this.a, v);
        if (c3 != null) {
            return new q(c3);
        }
        return null;
    }

    @Override // n0.a.a.a.u0.d.a.n
    public Set<String> c(b bVar) {
        if (bVar != null) {
            return null;
        }
        i.f("packageFqName");
        throw null;
    }
}
