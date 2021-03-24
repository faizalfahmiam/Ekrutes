package p0.a.a.a.u0.a.p;

import java.util.Collection;
import p0.a.a.a.u0.a.g;
import p0.a.a.a.u0.b.b1.b;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.w;
import p0.a.a.a.u0.f.d;
import p0.a.j;
import p0.v.n;
import p0.z.b.l;
import p0.z.c.f;
import p0.z.c.i;
import p0.z.c.p;
import p0.z.c.u;

public final class e implements b {
    public static final /* synthetic */ j[] d = {u.c(new p(u.a(e.class), "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;"))};
    public static final p0.a.a.a.u0.f.b e = g.f;
    public static final d f;
    public static final p0.a.a.a.u0.f.a g;
    public static final a h = new a(null);
    public final p0.a.a.a.u0.l.g a;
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
        p0.a.a.a.u0.f.a l = p0.a.a.a.u0.f.a.l(dVar.c.i());
        i.b(l, "ClassId.topLevel(KotlinB…NAMES.cloneable.toSafe())");
        g = l;
    }

    public e(p0.a.a.a.u0.l.j jVar, w wVar, l lVar, int i) {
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

    @Override // p0.a.a.a.u0.b.b1.b
    public Collection<p0.a.a.a.u0.b.e> a(p0.a.a.a.u0.f.b bVar) {
        if (bVar != null) {
            return i.a(bVar, e) ? o0.k.a.a.J2((p0.a.a.a.u0.b.c1.k) o0.k.a.a.b1(this.a, d[0])) : n.f;
        }
        i.f("packageFqName");
        throw null;
    }

    @Override // p0.a.a.a.u0.b.b1.b
    public boolean b(p0.a.a.a.u0.f.b bVar, d dVar) {
        if (bVar != null) {
            return i.a(dVar, f) && i.a(bVar, e);
        }
        i.f("packageFqName");
        throw null;
    }

    @Override // p0.a.a.a.u0.b.b1.b
    public p0.a.a.a.u0.b.e c(p0.a.a.a.u0.f.a aVar) {
        if (aVar == null) {
            i.f("classId");
            throw null;
        } else if (i.a(aVar, g)) {
            return (p0.a.a.a.u0.b.c1.k) o0.k.a.a.b1(this.a, d[0]);
        } else {
            return null;
        }
    }
}
