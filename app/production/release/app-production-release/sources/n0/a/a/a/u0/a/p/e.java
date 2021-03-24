package n0.a.a.a.u0.a.p;

import java.util.Collection;
import n0.a.a.a.u0.a.g;
import n0.a.a.a.u0.b.b1.b;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.f.d;
import n0.a.j;
import n0.v.n;
import n0.z.b.l;
import n0.z.c.f;
import n0.z.c.i;
import n0.z.c.p;
import n0.z.c.u;

public final class e implements b {
    public static final /* synthetic */ j[] d = {u.c(new p(u.a(e.class), "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;"))};
    public static final n0.a.a.a.u0.f.b e = g.f;
    public static final d f;
    public static final n0.a.a.a.u0.f.a g;
    public static final a h = new a(null);
    public final n0.a.a.a.u0.l.g a;
    public final w b;
    public final l<w, k> c;

    public static final class a {
        public a(f fVar) {
        }
    }

    static {
        g.d dVar = g.k;
        d h2 = dVar.c.h();
        i.b(h2, "KotlinBuiltIns.FQ_NAMES.cloneable.shortName()");
        f = h2;
        n0.a.a.a.u0.f.a l = n0.a.a.a.u0.f.a.l(dVar.c.i());
        i.b(l, "ClassId.topLevel(KotlinB…NAMES.cloneable.toSafe())");
        g = l;
    }

    public e(n0.a.a.a.u0.l.j jVar, w wVar, l lVar, int i) {
        d dVar = (i & 4) != 0 ? d.g : null;
        if (dVar != null) {
            this.b = wVar;
            this.c = dVar;
            this.a = jVar.a(new f(this, jVar));
            return;
        }
        i.f("computeContainingDeclaration");
        throw null;
    }

    @Override // n0.a.a.a.u0.b.b1.b
    public Collection<n0.a.a.a.u0.b.e> a(n0.a.a.a.u0.f.b bVar) {
        if (bVar != null) {
            return i.a(bVar, e) ? m0.k.a.a.J2((n0.a.a.a.u0.b.c1.k) m0.k.a.a.b1(this.a, d[0])) : n.f;
        }
        i.f("packageFqName");
        throw null;
    }

    @Override // n0.a.a.a.u0.b.b1.b
    public boolean b(n0.a.a.a.u0.f.b bVar, d dVar) {
        if (bVar != null) {
            return i.a(dVar, f) && i.a(bVar, e);
        }
        i.f("packageFqName");
        throw null;
    }

    @Override // n0.a.a.a.u0.b.b1.b
    public n0.a.a.a.u0.b.e c(n0.a.a.a.u0.f.a aVar) {
        if (aVar == null) {
            i.f("classId");
            throw null;
        } else if (i.a(aVar, g)) {
            return (n0.a.a.a.u0.b.c1.k) m0.k.a.a.b1(this.a, d[0]);
        } else {
            return null;
        }
    }
}
