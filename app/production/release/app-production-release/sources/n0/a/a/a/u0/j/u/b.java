package n0.a.a.a.u0.j.u;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import n0.a.a.a.u0.b.e0;
import n0.a.a.a.u0.b.f0;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.b.w0;
import n0.a.a.a.u0.b.y;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.j.s.g;
import n0.a.a.a.u0.m.l1.f;
import n0.a.a.a.u0.m.l1.n;
import n0.a.a.a.u0.o.c;
import n0.a.e;
import n0.c0.q;
import n0.v.f;
import n0.z.b.l;
import n0.z.c.h;
import n0.z.c.i;
import n0.z.c.t;
import n0.z.c.u;

public final class b {
    public static final /* synthetic */ int a = 0;

    public static final class a<N> implements c<N> {
        public static final a a = new a();

        @Override // n0.a.a.a.u0.o.c
        public Iterable a(Object obj) {
            w0 w0Var = (w0) obj;
            i.b(w0Var, "current");
            Collection<w0> g = w0Var.g();
            ArrayList arrayList = new ArrayList(m0.k.a.a.A(g, 10));
            Iterator<T> it = g.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().a());
            }
            return arrayList;
        }
    }

    /* renamed from: n0.a.a.a.u0.j.u.b$b  reason: collision with other inner class name */
    public static final /* synthetic */ class C0174b extends h implements l<w0, Boolean> {
        public static final C0174b j = new C0174b();

        public C0174b() {
            super(1);
        }

        @Override // n0.a.b, n0.z.c.b
        public final String d() {
            return "declaresDefaultValue";
        }

        @Override // n0.z.c.b
        public final e f() {
            return u.a(w0.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public Boolean i(w0 w0Var) {
            w0 w0Var2 = w0Var;
            if (w0Var2 != null) {
                return Boolean.valueOf(w0Var2.h0());
            }
            i.f("p1");
            throw null;
        }

        @Override // n0.z.c.b
        public final String j() {
            return "declaresDefaultValue()Z";
        }
    }

    static {
        i.b(d.n("value"), "Name.identifier(\"value\")");
    }

    public static final boolean a(w0 w0Var) {
        Boolean L = n0.a.a.a.u0.m.o1.c.L(m0.k.a.a.c2(w0Var), a.a, C0174b.j);
        i.b(L, "DFS.ifAny(\n        listO…eclaresDefaultValue\n    )");
        return L.booleanValue();
    }

    public static final g<?> b(n0.a.a.a.u0.b.a1.c cVar) {
        if (cVar != null) {
            return (g) f.p(cVar.a().values());
        }
        i.f("$this$firstArgument");
        throw null;
    }

    public static n0.a.a.a.u0.b.b c(n0.a.a.a.u0.b.b bVar, boolean z, l lVar, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        t tVar = new t();
        tVar.f = null;
        return (n0.a.a.a.u0.b.b) n0.a.a.a.u0.m.o1.c.x(m0.k.a.a.c2(bVar), new c(z), new d(tVar, lVar));
    }

    public static final n0.a.a.a.u0.f.b d(k kVar) {
        if (kVar != null) {
            n0.a.a.a.u0.f.c i = i(kVar);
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

    public static final n0.a.a.a.u0.b.e e(n0.a.a.a.u0.b.a1.c cVar) {
        n0.a.a.a.u0.b.e eVar = null;
        if (cVar != null) {
            n0.a.a.a.u0.b.h d = cVar.b().W0().d();
            if (d instanceof n0.a.a.a.u0.b.e) {
                eVar = d;
            }
            return eVar;
        }
        i.f("$this$annotationClass");
        throw null;
    }

    public static final n0.a.a.a.u0.a.g f(k kVar) {
        if (kVar != null) {
            return k(kVar).t();
        }
        i.f("$this$builtIns");
        throw null;
    }

    public static final n0.a.a.a.u0.f.a g(n0.a.a.a.u0.b.h hVar) {
        k c;
        n0.a.a.a.u0.f.a g;
        if (hVar == null || (c = hVar.c()) == null) {
            return null;
        }
        if (c instanceof y) {
            return new n0.a.a.a.u0.f.a(((y) c).f(), hVar.d());
        }
        if (!(c instanceof n0.a.a.a.u0.b.i) || (g = g((n0.a.a.a.u0.b.h) c)) == null) {
            return null;
        }
        return g.d(hVar.d());
    }

    public static final n0.a.a.a.u0.f.b h(k kVar) {
        if (kVar != null) {
            n0.a.a.a.u0.f.b h = n0.a.a.a.u0.j.g.h(kVar);
            if (h == null) {
                h = n0.a.a.a.u0.j.g.i(kVar).i();
            }
            if (h != null) {
                i.b(h, "DescriptorUtils.getFqNameSafe(this)");
                return h;
            }
            n0.a.a.a.u0.j.g.a(4);
            throw null;
        }
        i.f("$this$fqNameSafe");
        throw null;
    }

    public static final n0.a.a.a.u0.f.c i(k kVar) {
        if (kVar != null) {
            n0.a.a.a.u0.f.c g = n0.a.a.a.u0.j.g.g(kVar);
            i.b(g, "DescriptorUtils.getFqName(this)");
            return g;
        }
        i.f("$this$fqNameUnsafe");
        throw null;
    }

    public static final n0.a.a.a.u0.m.l1.f j(w wVar) {
        T t;
        if (wVar != null) {
            n nVar = (n) wVar.D0(n0.a.a.a.u0.m.l1.g.a);
            return (nVar == null || (t = nVar.a) == null) ? f.a.a : t;
        }
        i.f("$this$getKotlinTypeRefiner");
        throw null;
    }

    public static final w k(k kVar) {
        if (kVar != null) {
            w d = n0.a.a.a.u0.j.g.d(kVar);
            i.b(d, "DescriptorUtils.getContainingModule(this)");
            return d;
        }
        i.f("$this$module");
        throw null;
    }

    public static final n0.c0.h<k> l(k kVar) {
        return q.b(n0.a.a.a.u0.m.o1.c.C(kVar, e.g), 1);
    }

    public static final n0.a.a.a.u0.b.b m(n0.a.a.a.u0.b.b bVar) {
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
