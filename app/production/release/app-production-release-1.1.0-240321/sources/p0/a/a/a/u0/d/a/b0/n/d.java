package p0.a.a.a.u0.d.a.b0.n;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.b.r0;
import p0.a.a.a.u0.b.w;
import p0.a.a.a.u0.b.w0;
import p0.a.a.a.u0.d.a.a0.i;
import p0.a.a.a.u0.d.a.d0.m;
import p0.a.a.a.u0.d.a.d0.o;
import p0.a.a.a.u0.d.a.t;
import p0.a.a.a.u0.j.s.k;
import p0.a.a.a.u0.j.s.s;
import p0.a.a.a.u0.l.g;
import p0.a.a.a.u0.l.h;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.j1;
import p0.a.a.a.u0.m.k0;
import p0.a.a.a.u0.m.y0;
import p0.a.j;
import p0.l;
import p0.v.f;
import p0.z.c.p;
import p0.z.c.u;

public final class d implements p0.a.a.a.u0.b.a1.c, i {
    public static final /* synthetic */ j[] h = {u.c(new p(u.a(d.class), "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;")), u.c(new p(u.a(d.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;")), u.c(new p(u.a(d.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};
    public final h a;
    public final g b;
    public final p0.a.a.a.u0.d.a.c0.a c;
    public final g d;
    public final boolean e;
    public final p0.a.a.a.u0.d.a.b0.h f;
    public final p0.a.a.a.u0.d.a.d0.a g;

    public static final class a extends p0.z.c.j implements p0.z.b.a<Map<p0.a.a.a.u0.f.d, ? extends p0.a.a.a.u0.j.s.g<?>>> {
        public final /* synthetic */ d g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(d dVar) {
            super(0);
            this.g = dVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public Map<p0.a.a.a.u0.f.d, ? extends p0.a.a.a.u0.j.s.g<?>> invoke() {
            Collection<p0.a.a.a.u0.d.a.d0.b> D = this.g.g.D();
            ArrayList arrayList = new ArrayList();
            for (T t : D) {
                p0.a.a.a.u0.f.d d = t.d();
                if (d == null) {
                    d = t.b;
                }
                p0.a.a.a.u0.j.s.g<?> c = this.g.c(t);
                l lVar = c != null ? new l(d, c) : null;
                if (lVar != null) {
                    arrayList.add(lVar);
                }
            }
            return f.W(arrayList);
        }
    }

    public static final class b extends p0.z.c.j implements p0.z.b.a<p0.a.a.a.u0.f.b> {
        public final /* synthetic */ d g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(d dVar) {
            super(0);
            this.g = dVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public p0.a.a.a.u0.f.b invoke() {
            p0.a.a.a.u0.f.a c = this.g.g.c();
            if (c != null) {
                return c.b();
            }
            return null;
        }
    }

    public static final class c extends p0.z.c.j implements p0.z.b.a<k0> {
        public final /* synthetic */ d g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(d dVar) {
            super(0);
            this.g = dVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public k0 invoke() {
            p0.a.a.a.u0.f.b f = this.g.f();
            if (f != null) {
                p0.z.c.i.b(f, "fqName ?: return@createL…fqName: $javaAnnotation\")");
                e eVar = null;
                e k = p0.a.a.a.u0.a.p.c.k(p0.a.a.a.u0.a.p.c.m, f, this.g.f.c.o.t(), null, 4);
                if (k != null) {
                    eVar = k;
                } else {
                    p0.a.a.a.u0.d.a.d0.g l = this.g.g.l();
                    if (l != null) {
                        eVar = this.g.f.c.k.a(l);
                    }
                }
                if (eVar == null) {
                    d dVar = this.g;
                    w wVar = dVar.f.c.o;
                    p0.a.a.a.u0.f.a l2 = p0.a.a.a.u0.f.a.l(f);
                    p0.z.c.i.b(l2, "ClassId.topLevel(fqName)");
                    eVar = o0.k.a.a.k0(wVar, l2, dVar.f.c.d.b().l);
                }
                return eVar.p();
            }
            StringBuilder s = o0.b.a.a.a.s("No fqName: ");
            s.append(this.g.g);
            return p0.a.a.a.u0.m.w.d(s.toString());
        }
    }

    public d(p0.a.a.a.u0.d.a.b0.h hVar, p0.a.a.a.u0.d.a.d0.a aVar) {
        if (hVar == null) {
            p0.z.c.i.f("c");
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
            p0.z.c.i.f("javaAnnotation");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.b.a1.c
    public Map<p0.a.a.a.u0.f.d, p0.a.a.a.u0.j.s.g<?>> a() {
        return (Map) o0.k.a.a.b1(this.d, h[2]);
    }

    @Override // p0.a.a.a.u0.b.a1.c
    public d0 b() {
        return (k0) o0.k.a.a.b1(this.b, h[1]);
    }

    public final p0.a.a.a.u0.j.s.g<?> c(p0.a.a.a.u0.d.a.d0.b bVar) {
        p0.a.a.a.u0.j.s.g<?> gVar;
        s sVar;
        d0 d0Var;
        if (bVar instanceof o) {
            return p0.a.a.a.u0.j.s.i.b(((o) bVar).getValue());
        }
        if (bVar instanceof m) {
            m mVar = (m) bVar;
            p0.a.a.a.u0.f.a e2 = mVar.e();
            p0.a.a.a.u0.f.d a2 = mVar.a();
            if (e2 == null || a2 == null) {
                return null;
            }
            return new k(e2, a2);
        }
        if (bVar instanceof p0.a.a.a.u0.d.a.d0.e) {
            p0.a.a.a.u0.f.d d2 = bVar.d();
            if (d2 == null) {
                d2 = t.b;
                p0.z.c.i.b(d2, "DEFAULT_ANNOTATION_MEMBER_NAME");
            }
            List<p0.a.a.a.u0.d.a.d0.b> c2 = ((p0.a.a.a.u0.d.a.d0.e) bVar).c();
            k0 k0Var = (k0) o0.k.a.a.b1(this.b, h[1]);
            p0.z.c.i.b(k0Var, "type");
            if (o0.k.a.a.A1(k0Var)) {
                return null;
            }
            e e3 = p0.a.a.a.u0.j.u.b.e(this);
            if (e3 != null) {
                w0 p02 = o0.k.a.a.p0(d2, e3);
                if (p02 == null || (d0Var = p02.b()) == null) {
                    d0Var = this.f.c.o.t().h(j1.INVARIANT, p0.a.a.a.u0.m.w.d("Unknown array element type"));
                }
                p0.z.c.i.b(d0Var, "DescriptorResolverUtils.… type\")\n                )");
                ArrayList arrayList = new ArrayList(o0.k.a.a.A(c2, 10));
                Iterator<T> it = c2.iterator();
                while (it.hasNext()) {
                    p0.a.a.a.u0.j.s.g<?> c3 = c(it.next());
                    if (c3 == null) {
                        c3 = new p0.a.a.a.u0.j.s.u();
                    }
                    arrayList.add(c3);
                }
                gVar = new p0.a.a.a.u0.j.s.b(arrayList, new p0.a.a.a.u0.j.s.h(d0Var));
            } else {
                p0.z.c.i.e();
                throw null;
            }
        } else if (bVar instanceof p0.a.a.a.u0.d.a.d0.c) {
            return new p0.a.a.a.u0.j.s.a(new d(this.f, ((p0.a.a.a.u0.d.a.d0.c) bVar).b()));
        } else {
            if (!(bVar instanceof p0.a.a.a.u0.d.a.d0.h)) {
                return null;
            }
            d0 d3 = this.f.b.d(((p0.a.a.a.u0.d.a.d0.h) bVar).f(), p0.a.a.a.u0.d.a.b0.o.g.c(p0.a.a.a.u0.d.a.z.l.COMMON, false, null, 3));
            if (o0.k.a.a.A1(d3)) {
                return null;
            }
            int i = 0;
            d0 d0Var2 = d3;
            while (p0.a.a.a.u0.a.g.A(d0Var2)) {
                d0Var2 = ((y0) f.O(d0Var2.V0())).b();
                p0.z.c.i.b(d0Var2, "type.arguments.single().type");
                i++;
            }
            p0.a.a.a.u0.b.h d4 = d0Var2.W0().d();
            if (d4 instanceof e) {
                if (p0.a.a.a.u0.j.u.b.g(d4) == null) {
                    sVar = new s(new s.a.C0186a(d3));
                }
                return sVar;
            } else if (!(d4 instanceof r0)) {
                return null;
            } else {
                p0.a.a.a.u0.f.a l = p0.a.a.a.u0.f.a.l(p0.a.a.a.u0.a.g.k.a.i());
                p0.z.c.i.b(l, "ClassId.topLevel(KotlinB…ns.FQ_NAMES.any.toSafe())");
                gVar = new s(l, 0);
            }
        }
        return gVar;
    }

    @Override // p0.a.a.a.u0.b.a1.c
    public p0.a.a.a.u0.f.b f() {
        h hVar = this.a;
        j jVar = h[0];
        if (hVar == null) {
            p0.z.c.i.f("$this$getValue");
            throw null;
        } else if (jVar != null) {
            return (p0.a.a.a.u0.f.b) hVar.invoke();
        } else {
            p0.z.c.i.f("p");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.d.a.a0.i
    public boolean g() {
        return this.e;
    }

    public String toString() {
        return p0.a.a.a.u0.i.c.s(p0.a.a.a.u0.i.c.a, this, null, 2, null);
    }

    @Override // p0.a.a.a.u0.b.a1.c
    public m0 v() {
        return this.c;
    }
}
