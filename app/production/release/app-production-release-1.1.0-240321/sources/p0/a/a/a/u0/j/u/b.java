package p0.a.a.a.u0.j.u;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p0.a.a.a.u0.b.e0;
import p0.a.a.a.u0.b.f0;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.w;
import p0.a.a.a.u0.b.w0;
import p0.a.a.a.u0.b.y;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.j.s.g;
import p0.a.a.a.u0.m.l1.f;
import p0.a.a.a.u0.m.l1.n;
import p0.a.a.a.u0.o.c;
import p0.a.e;
import p0.c0.q;
import p0.v.f;
import p0.z.b.l;
import p0.z.c.h;
import p0.z.c.i;
import p0.z.c.t;
import p0.z.c.u;

public final class b {
    public static final /* synthetic */ int a = 0;

    public static final class a<N> implements c<N> {
        public static final a a = new a();

        @Override // p0.a.a.a.u0.o.c
        public Iterable a(Object obj) {
            w0 w0Var = (w0) obj;
            i.b(w0Var, "current");
            Collection<w0> g = w0Var.g();
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(g, 10));
            Iterator<T> it = g.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().a());
            }
            return arrayList;
        }
    }

    /* renamed from: p0.a.a.a.u0.j.u.b$b  reason: collision with other inner class name */
    public static final /* synthetic */ class C0188b extends h implements l<w0, Boolean> {
        public static final C0188b j = new C0188b();

        public C0188b() {
            super(1);
        }

        @Override // p0.z.c.b, p0.a.b
        public final String d() {
            return "declaresDefaultValue";
        }

        @Override // p0.z.c.b
        public final e f() {
            return u.a(w0.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public Boolean i(w0 w0Var) {
            w0 w0Var2 = w0Var;
            if (w0Var2 != null) {
                return Boolean.valueOf(w0Var2.h0());
            }
            i.f("p1");
            throw null;
        }

        @Override // p0.z.c.b
        public final String j() {
            return "declaresDefaultValue()Z";
        }
    }

    static {
        i.b(d.n("value"), "Name.identifier(\"value\")");
    }

    public static final boolean a(w0 w0Var) {
        Boolean L = p0.a.a.a.u0.m.o1.c.L(o0.k.a.a.c2(w0Var), a.a, C0188b.j);
        i.b(L, "DFS.ifAny(\n        listO…eclaresDefaultValue\n    )");
        return L.booleanValue();
    }

    public static final g<?> b(p0.a.a.a.u0.b.a1.c cVar) {
        if (cVar != null) {
            return (g) f.p(cVar.a().values());
        }
        i.f("$this$firstArgument");
        throw null;
    }

    public static p0.a.a.a.u0.b.b c(p0.a.a.a.u0.b.b bVar, boolean z, l lVar, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        t tVar = new t();
        tVar.f = null;
        return (p0.a.a.a.u0.b.b) p0.a.a.a.u0.m.o1.c.x(o0.k.a.a.c2(bVar), new c(z), new d(tVar, lVar));
    }

    public static final p0.a.a.a.u0.f.b d(k kVar) {
        if (kVar != null) {
            p0.a.a.a.u0.f.c i = i(kVar);
            if (!i.f()) {
                i = null;
            }
            if (i != null) {
                return i.i();
            }
            return null;
        }
        i.f("$this$fqNameOrNull");
        throw null;
    }

    public static final p0.a.a.a.u0.b.e e(p0.a.a.a.u0.b.a1.c cVar) {
        p0.a.a.a.u0.b.e eVar = null;
        if (cVar != null) {
            p0.a.a.a.u0.b.h d = cVar.b().W0().d();
            if (d instanceof p0.a.a.a.u0.b.e) {
                eVar = d;
            }
            return eVar;
        }
        i.f("$this$annotationClass");
        throw null;
    }

    public static final p0.a.a.a.u0.a.g f(k kVar) {
        if (kVar != null) {
            return k(kVar).t();
        }
        i.f("$this$builtIns");
        throw null;
    }

    public static final p0.a.a.a.u0.f.a g(p0.a.a.a.u0.b.h hVar) {
        k c;
        p0.a.a.a.u0.f.a g;
        if (hVar == null || (c = hVar.c()) == null) {
            return null;
        }
        if (c instanceof y) {
            return new p0.a.a.a.u0.f.a(((y) c).f(), hVar.d());
        }
        if (!(c instanceof p0.a.a.a.u0.b.i) || (g = g((p0.a.a.a.u0.b.h) c)) == null) {
            return null;
        }
        return g.d(hVar.d());
    }

    public static final p0.a.a.a.u0.f.b h(k kVar) {
        if (kVar != null) {
            p0.a.a.a.u0.f.b h = p0.a.a.a.u0.j.g.h(kVar);
            if (h == null) {
                h = p0.a.a.a.u0.j.g.i(kVar).i();
            }
            if (h != null) {
                i.b(h, "DescriptorUtils.getFqNameSafe(this)");
                return h;
            }
            p0.a.a.a.u0.j.g.a(4);
            throw null;
        }
        i.f("$this$fqNameSafe");
        throw null;
    }

    public static final p0.a.a.a.u0.f.c i(k kVar) {
        if (kVar != null) {
            p0.a.a.a.u0.f.c g = p0.a.a.a.u0.j.g.g(kVar);
            i.b(g, "DescriptorUtils.getFqName(this)");
            return g;
        }
        i.f("$this$fqNameUnsafe");
        throw null;
    }

    public static final p0.a.a.a.u0.m.l1.f j(w wVar) {
        T t;
        if (wVar != null) {
            n nVar = (n) wVar.D0(p0.a.a.a.u0.m.l1.g.a);
            return (nVar == null || (t = nVar.a) == null) ? f.a.a : t;
        }
        i.f("$this$getKotlinTypeRefiner");
        throw null;
    }

    public static final w k(k kVar) {
        if (kVar != null) {
            w d = p0.a.a.a.u0.j.g.d(kVar);
            i.b(d, "DescriptorUtils.getContainingModule(this)");
            return d;
        }
        i.f("$this$module");
        throw null;
    }

    public static final p0.c0.h<k> l(k kVar) {
        return q.b(p0.a.a.a.u0.m.o1.c.C(kVar, e.g), 1);
    }

    public static final p0.a.a.a.u0.b.b m(p0.a.a.a.u0.b.b bVar) {
        if (bVar == null) {
            i.f("$this$propertyIfAccessor");
            throw null;
        } else if (!(bVar instanceof e0)) {
            return bVar;
        } else {
            f0 y02 = ((e0) bVar).y0();
            i.b(y02, "correspondingProperty");
            return y02;
        }
    }
}
