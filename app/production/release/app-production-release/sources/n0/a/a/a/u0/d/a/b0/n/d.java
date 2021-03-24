package n0.a.a.a.u0.d.a.b0.n;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.b.w0;
import n0.a.a.a.u0.d.a.a0.i;
import n0.a.a.a.u0.d.a.d0.m;
import n0.a.a.a.u0.d.a.d0.o;
import n0.a.a.a.u0.d.a.t;
import n0.a.a.a.u0.j.s.k;
import n0.a.a.a.u0.j.s.s;
import n0.a.a.a.u0.l.g;
import n0.a.a.a.u0.l.h;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.j1;
import n0.a.a.a.u0.m.k0;
import n0.a.a.a.u0.m.y0;
import n0.a.j;
import n0.l;
import n0.v.f;
import n0.z.c.p;
import n0.z.c.u;

public final class d implements n0.a.a.a.u0.b.a1.c, i {
    public static final /* synthetic */ j[] h = {u.c(new p(u.a(d.class), "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;")), u.c(new p(u.a(d.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;")), u.c(new p(u.a(d.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};
    public final h a;
    public final g b;
    public final n0.a.a.a.u0.d.a.c0.a c;
    public final g d;
    public final boolean e;
    public final n0.a.a.a.u0.d.a.b0.h f;
    public final n0.a.a.a.u0.d.a.d0.a g;

    public static final class a extends n0.z.c.j implements n0.z.b.a<Map<n0.a.a.a.u0.f.d, ? extends n0.a.a.a.u0.j.s.g<?>>> {
        public final /* synthetic */ d g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(d dVar) {
            super(0);
            this.g = dVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public Map<n0.a.a.a.u0.f.d, ? extends n0.a.a.a.u0.j.s.g<?>> invoke() {
            Collection<n0.a.a.a.u0.d.a.d0.b> D = this.g.g.D();
            ArrayList arrayList = new ArrayList();
            for (T t : D) {
                n0.a.a.a.u0.f.d d = t.d();
                if (d == null) {
                    d = t.b;
                }
                n0.a.a.a.u0.j.s.g<?> c = this.g.c(t);
                l lVar = c != null ? new l(d, c) : null;
                if (lVar != null) {
                    arrayList.add(lVar);
                }
            }
            return f.W(arrayList);
        }
    }

    public static final class b extends n0.z.c.j implements n0.z.b.a<n0.a.a.a.u0.f.b> {
        public final /* synthetic */ d g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(d dVar) {
            super(0);
            this.g = dVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public n0.a.a.a.u0.f.b invoke() {
            n0.a.a.a.u0.f.a c = this.g.g.c();
            if (c != null) {
                return c.b();
            }
            return null;
        }
    }

    public static final class c extends n0.z.c.j implements n0.z.b.a<k0> {
        public final /* synthetic */ d g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(d dVar) {
            super(0);
            this.g = dVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public k0 invoke() {
            n0.a.a.a.u0.f.b f = this.g.f();
            if (f != null) {
                n0.z.c.i.b(f, "fqName ?: return@createL…fqName: $javaAnnotation\")");
                e eVar = null;
                e k = n0.a.a.a.u0.a.p.c.k(n0.a.a.a.u0.a.p.c.m, f, this.g.f.c.o.t(), null, 4);
                if (k != null) {
                    eVar = k;
                } else {
                    n0.a.a.a.u0.d.a.d0.g l = this.g.g.l();
                    if (l != null) {
                        eVar = this.g.f.c.k.a(l);
                    }
                }
                if (eVar == null) {
                    d dVar = this.g;
                    w wVar = dVar.f.c.o;
                    n0.a.a.a.u0.f.a l2 = n0.a.a.a.u0.f.a.l(f);
                    n0.z.c.i.b(l2, "ClassId.topLevel(fqName)");
                    eVar = m0.k.a.a.k0(wVar, l2, dVar.f.c.d.b().l);
                }
                return eVar.p();
            }
            StringBuilder s = m0.b.a.a.a.s("No fqName: ");
            s.append(this.g.g);
            return n0.a.a.a.u0.m.w.d(s.toString());
        }
    }

    public d(n0.a.a.a.u0.d.a.b0.h hVar, n0.a.a.a.u0.d.a.d0.a aVar) {
        if (hVar == null) {
            n0.z.c.i.f("c");
            throw null;
        } else if (aVar != null) {
            this.f = hVar;
            this.g = aVar;
            this.a = hVar.c.a.c(new b(this));
            this.b = hVar.c.a.a(new c(this));
            this.c = hVar.c.j.a(aVar);
            this.d = hVar.c.a.a(new a(this));
            this.e = aVar.g();
        } else {
            n0.z.c.i.f("javaAnnotation");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.b.a1.c
    public Map<n0.a.a.a.u0.f.d, n0.a.a.a.u0.j.s.g<?>> a() {
        return (Map) m0.k.a.a.b1(this.d, h[2]);
    }

    @Override // n0.a.a.a.u0.b.a1.c
    public d0 b() {
        return (k0) m0.k.a.a.b1(this.b, h[1]);
    }

    public final n0.a.a.a.u0.j.s.g<?> c(n0.a.a.a.u0.d.a.d0.b bVar) {
        n0.a.a.a.u0.j.s.g<?> gVar;
        s sVar;
        d0 d0Var;
        if (bVar instanceof o) {
            return n0.a.a.a.u0.j.s.i.b(((o) bVar).getValue());
        }
        if (bVar instanceof m) {
            m mVar = (m) bVar;
            n0.a.a.a.u0.f.a e2 = mVar.e();
            n0.a.a.a.u0.f.d a2 = mVar.a();
            if (e2 == null || a2 == null) {
                return null;
            }
            return new k(e2, a2);
        }
        if (bVar instanceof n0.a.a.a.u0.d.a.d0.e) {
            n0.a.a.a.u0.f.d d2 = bVar.d();
            if (d2 == null) {
                d2 = t.b;
                n0.z.c.i.b(d2, "DEFAULT_ANNOTATION_MEMBER_NAME");
            }
            List<n0.a.a.a.u0.d.a.d0.b> c2 = ((n0.a.a.a.u0.d.a.d0.e) bVar).c();
            k0 k0Var = (k0) m0.k.a.a.b1(this.b, h[1]);
            n0.z.c.i.b(k0Var, "type");
            if (m0.k.a.a.A1(k0Var)) {
                return null;
            }
            e e3 = n0.a.a.a.u0.j.u.b.e(this);
            if (e3 != null) {
                w0 p0 = m0.k.a.a.p0(d2, e3);
                if (p0 == null || (d0Var = p0.b()) == null) {
                    d0Var = this.f.c.o.t().h(j1.INVARIANT, n0.a.a.a.u0.m.w.d("Unknown array element type"));
                }
                n0.z.c.i.b(d0Var, "DescriptorResolverUtils.… type\")\n                )");
                ArrayList arrayList = new ArrayList(m0.k.a.a.A(c2, 10));
                Iterator<T> it = c2.iterator();
                while (it.hasNext()) {
                    n0.a.a.a.u0.j.s.g<?> c3 = c(it.next());
                    if (c3 == null) {
                        c3 = new n0.a.a.a.u0.j.s.u();
                    }
                    arrayList.add(c3);
                }
                gVar = new n0.a.a.a.u0.j.s.b(arrayList, new n0.a.a.a.u0.j.s.h(d0Var));
            } else {
                n0.z.c.i.e();
                throw null;
            }
        } else if (bVar instanceof n0.a.a.a.u0.d.a.d0.c) {
            return new n0.a.a.a.u0.j.s.a(new d(this.f, ((n0.a.a.a.u0.d.a.d0.c) bVar).b()));
        } else {
            if (!(bVar instanceof n0.a.a.a.u0.d.a.d0.h)) {
                return null;
            }
            d0 d3 = this.f.b.d(((n0.a.a.a.u0.d.a.d0.h) bVar).f(), n0.a.a.a.u0.d.a.b0.o.g.c(n0.a.a.a.u0.d.a.z.l.COMMON, false, null, 3));
            if (m0.k.a.a.A1(d3)) {
                return null;
            }
            int i = 0;
            d0 d0Var2 = d3;
            while (n0.a.a.a.u0.a.g.A(d0Var2)) {
                d0Var2 = ((y0) f.O(d0Var2.V0())).b();
                n0.z.c.i.b(d0Var2, "type.arguments.single().type");
                i++;
            }
            n0.a.a.a.u0.b.h d4 = d0Var2.W0().d();
            if (d4 instanceof e) {
                if (n0.a.a.a.u0.j.u.b.g(d4) == null) {
                    sVar = new s(new s.a.C0172a(d3));
                }
                return sVar;
            } else if (!(d4 instanceof r0)) {
                return null;
            } else {
                n0.a.a.a.u0.f.a l = n0.a.a.a.u0.f.a.l(n0.a.a.a.u0.a.g.k.a.i());
                n0.z.c.i.b(l, "ClassId.topLevel(KotlinB…ns.FQ_NAMES.any.toSafe())");
                gVar = new s(l, 0);
            }
        }
        return gVar;
    }

    @Override // n0.a.a.a.u0.b.a1.c
    public n0.a.a.a.u0.f.b f() {
        h hVar = this.a;
        j jVar = h[0];
        if (hVar == null) {
            n0.z.c.i.f("$this$getValue");
            throw null;
        } else if (jVar != null) {
            return (n0.a.a.a.u0.f.b) hVar.invoke();
        } else {
            n0.z.c.i.f("p");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.d.a.a0.i
    public boolean g() {
        return this.e;
    }

    public String toString() {
        return n0.a.a.a.u0.i.c.s(n0.a.a.a.u0.i.c.a, this, null, 2, null);
    }

    @Override // n0.a.a.a.u0.b.a1.c
    public m0 v() {
        return this.c;
    }
}
