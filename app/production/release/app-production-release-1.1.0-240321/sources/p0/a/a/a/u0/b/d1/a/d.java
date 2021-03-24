package p0.a.a.a.u0.b.d1.a;

import java.util.Set;
import p0.a.a.a.u0.b.d1.b.b0;
import p0.a.a.a.u0.b.d1.b.q;
import p0.a.a.a.u0.d.a.d0.g;
import p0.a.a.a.u0.d.a.d0.t;
import p0.a.a.a.u0.d.a.n;
import p0.a.a.a.u0.f.a;
import p0.a.a.a.u0.f.b;
import p0.z.c.i;

public final class d implements n {
    public final ClassLoader a;

    public d(ClassLoader classLoader) {
        this.a = classLoader;
    }

    @Override // p0.a.a.a.u0.d.a.n
    public t a(b bVar) {
        if (bVar != null) {
            return new b0(bVar);
        }
        i.f("fqName");
        throw null;
    }

    @Override // p0.a.a.a.u0.d.a.n
    public g b(n.a aVar) {
        a aVar2 = aVar.a;
        b h = aVar2.h();
        i.b(h, "classId.packageFqName");
        String b = aVar2.i().b();
        i.b(b, "classId.relativeClassName.asString()");
        String v = p0.d0.g.v(b, '.', '$', false, 4);
        if (!h.d()) {
            v = h.b() + "." + v;
        }
        Class<?> c3 = o0.k.a.a.c3(this.a, v);
        if (c3 != null) {
            return new q(c3);
        }
        return null;
    }

    @Override // p0.a.a.a.u0.d.a.n
    public Set<String> c(b bVar) {
        if (bVar != null) {
            return null;
        }
        i.f("packageFqName");
        throw null;
    }
}
