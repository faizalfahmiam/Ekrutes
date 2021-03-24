package n0.a.a.a.u0.d.a.b0.n;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import n0.a.a.a.u0.b.f0;
import n0.a.a.a.u0.b.l0;
import n0.a.a.a.u0.d.a.b0.n.b;
import n0.a.a.a.u0.d.a.d0.a0;
import n0.a.a.a.u0.d.a.d0.g;
import n0.a.a.a.u0.d.a.d0.t;
import n0.a.a.a.u0.d.a.n;
import n0.a.a.a.u0.d.b.k;
import n0.a.a.a.u0.d.b.w.a;
import n0.a.a.a.u0.j.w.d;
import n0.a.a.a.u0.l.e;
import n0.a.a.a.u0.l.h;
import n0.a.a.a.u0.o.g;
import n0.z.b.l;
import n0.z.c.f;
import n0.z.c.i;

public final class j extends r {
    public final h<Set<String>> m;
    public final e<a, n0.a.a.a.u0.b.e> n;
    public final t o;
    public final i p;

    public static final class a {
        public final n0.a.a.a.u0.f.d a;
        public final g b;

        public a(n0.a.a.a.u0.f.d dVar, g gVar) {
            this.a = dVar;
            this.b = gVar;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && i.a(this.a, ((a) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    public static abstract class b {

        public static final class a extends b {
            public final n0.a.a.a.u0.b.e a;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(n0.a.a.a.u0.b.e eVar) {
                super(null);
                if (eVar != null) {
                    this.a = eVar;
                    return;
                }
                i.f("descriptor");
                throw null;
            }
        }

        /* renamed from: n0.a.a.a.u0.d.a.b0.n.j$b$b  reason: collision with other inner class name */
        public static final class C0135b extends b {
            public static final C0135b a = new C0135b();

            public C0135b() {
                super(null);
            }
        }

        public static final class c extends b {
            public static final c a = new c();

            public c() {
                super(null);
            }
        }

        public b(f fVar) {
        }
    }

    public static final class c extends n0.z.c.j implements l<a, n0.a.a.a.u0.b.e> {
        public final /* synthetic */ j g;
        public final /* synthetic */ n0.a.a.a.u0.d.a.b0.h h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(j jVar, n0.a.a.a.u0.d.a.b0.h hVar) {
            super(1);
            this.g = jVar;
            this.h = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public n0.a.a.a.u0.b.e i(a aVar) {
            k.a aVar2;
            n0.a.a.a.u0.b.e eVar;
            a aVar3 = aVar;
            n0.a.a.a.u0.d.b.l lVar = null;
            if (aVar3 != null) {
                n0.a.a.a.u0.f.a aVar4 = new n0.a.a.a.u0.f.a(this.g.p.j, aVar3.a);
                g gVar = aVar3.b;
                if (gVar != null) {
                    aVar2 = this.h.c.c.a(gVar);
                } else {
                    aVar2 = this.h.c.c.c(aVar4);
                }
                n0.a.a.a.u0.d.b.l a = aVar2 != null ? aVar2.a() : null;
                n0.a.a.a.u0.f.a c = a != null ? a.c() : null;
                if (c != null && (c.k() || c.c)) {
                    return null;
                }
                j jVar = this.g;
                Objects.requireNonNull(jVar);
                b bVar = b.C0135b.a;
                if (a != null) {
                    if (a.a().a == a.EnumC0145a.CLASS) {
                        n0.a.a.a.u0.d.b.d dVar = jVar.j.c.d;
                        n0.a.a.a.u0.k.b.f e = dVar.e(a);
                        if (e != null) {
                            n0.a.a.a.u0.k.b.j jVar2 = dVar.a;
                            if (jVar2 != null) {
                                eVar = jVar2.a.a(a.c(), e);
                            } else {
                                i.g("components");
                                throw null;
                            }
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            bVar = new b.a(eVar);
                        }
                    } else {
                        bVar = b.c.a;
                    }
                }
                if (bVar instanceof b.a) {
                    return ((b.a) bVar).a;
                }
                if (bVar instanceof b.c) {
                    return null;
                }
                if (bVar instanceof b.C0135b) {
                    g gVar2 = aVar3.b;
                    if (gVar2 == null) {
                        n nVar = this.h.c.b;
                        if (aVar2 != null) {
                            if (!(aVar2 instanceof k.a.C0144a)) {
                                aVar2 = null;
                            }
                            k.a.C0144a aVar5 = (k.a.C0144a) aVar2;
                        }
                        gVar2 = nVar.b(new n.a(aVar4, null, null, 4));
                    }
                    if ((gVar2 != null ? gVar2.G() : null) == a0.BINARY) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Couldn't find kotlin binary class for light class created by kotlin binary file\n");
                        sb.append("JavaClass: ");
                        sb.append(gVar2);
                        sb.append('\n');
                        sb.append("ClassId: ");
                        sb.append(aVar4);
                        sb.append('\n');
                        sb.append("findKotlinClass(JavaClass) = ");
                        k kVar = this.h.c.c;
                        if (kVar == null) {
                            i.f("$this$findKotlinClass");
                            throw null;
                        } else if (gVar2 != null) {
                            k.a a2 = kVar.a(gVar2);
                            if (a2 != null) {
                                lVar = a2.a();
                            }
                            sb.append(lVar);
                            sb.append('\n');
                            sb.append("findKotlinClass(ClassId) = ");
                            sb.append(m0.k.a.a.j0(this.h.c.c, aVar4));
                            sb.append('\n');
                            throw new IllegalStateException(sb.toString());
                        } else {
                            i.f("javaClass");
                            throw null;
                        }
                    } else {
                        n0.a.a.a.u0.f.b f = gVar2 != null ? gVar2.f() : null;
                        if (f == null || f.d() || (!i.a(f.e(), this.g.p.j))) {
                            return null;
                        }
                        e eVar2 = new e(this.h, this.g.p, gVar2, null);
                        this.h.c.s.a(eVar2);
                        return eVar2;
                    }
                } else {
                    throw new n0.j();
                }
            } else {
                i.f("request");
                throw null;
            }
        }
    }

    public static final class d extends n0.z.c.j implements n0.z.b.a<Set<? extends String>> {
        public final /* synthetic */ j g;
        public final /* synthetic */ n0.a.a.a.u0.d.a.b0.h h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(j jVar, n0.a.a.a.u0.d.a.b0.h hVar) {
            super(0);
            this.g = jVar;
            this.h = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public Set<? extends String> invoke() {
            return this.h.c.b.c(this.g.p.j);
        }
    }

    public j(n0.a.a.a.u0.d.a.b0.h hVar, t tVar, i iVar) {
        super(hVar);
        this.o = tVar;
        this.p = iVar;
        this.m = hVar.c.a.c(new d(this, hVar));
        this.n = hVar.c.a.h(new c(this, hVar));
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0026 A[SYNTHETIC] */
    @Override // n0.a.a.a.u0.j.w.k, n0.a.a.a.u0.d.a.b0.n.k, n0.a.a.a.u0.j.w.j
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.Collection<n0.a.a.a.u0.b.k> c(n0.a.a.a.u0.j.w.d r5, n0.z.b.l<? super n0.a.a.a.u0.f.d, java.lang.Boolean> r6) {
        /*
        // Method dump skipped, instructions count: 101
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.d.a.b0.n.j.c(n0.a.a.a.u0.j.w.d, n0.z.b.l):java.util.Collection");
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.k, n0.a.a.a.u0.j.w.i, n0.a.a.a.u0.j.w.j
    public Collection<f0> d(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.c.a.b bVar) {
        if (dVar == null) {
            i.f("name");
            throw null;
        } else if (bVar != null) {
            return n0.v.l.f;
        } else {
            i.f("location");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.k
    public Set<n0.a.a.a.u0.f.d> g(n0.a.a.a.u0.j.w.d dVar, l<? super n0.a.a.a.u0.f.d, Boolean> lVar) {
        if (dVar != null) {
            d.a aVar = n0.a.a.a.u0.j.w.d.u;
            if (!dVar.a(n0.a.a.a.u0.j.w.d.d)) {
                return n0.v.n.f;
            }
            Set<String> set = (Set) this.m.invoke();
            if (set != null) {
                HashSet hashSet = new HashSet();
                for (String str : set) {
                    hashSet.add(n0.a.a.a.u0.f.d.n(str));
                }
                return hashSet;
            }
            t tVar = this.o;
            if (lVar == null) {
                int i = n0.a.a.a.u0.o.g.a;
                lVar = g.a.g;
            }
            Collection<n0.a.a.a.u0.d.a.d0.g> B = tVar.B(lVar);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (T t : B) {
                n0.a.a.a.u0.f.d d2 = t.G() == a0.SOURCE ? null : t.d();
                if (d2 != null) {
                    linkedHashSet.add(d2);
                }
            }
            return linkedHashSet;
        }
        i.f("kindFilter");
        throw null;
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.k
    public Set<n0.a.a.a.u0.f.d> h(n0.a.a.a.u0.j.w.d dVar, l<? super n0.a.a.a.u0.f.d, Boolean> lVar) {
        if (dVar != null) {
            return n0.v.n.f;
        }
        i.f("kindFilter");
        throw null;
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.k
    public b i() {
        return b.a.a;
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.k
    public void k(Collection<l0> collection, n0.a.a.a.u0.f.d dVar) {
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.k
    public Set<n0.a.a.a.u0.f.d> m(n0.a.a.a.u0.j.w.d dVar, l<? super n0.a.a.a.u0.f.d, Boolean> lVar) {
        if (dVar != null) {
            return n0.v.n.f;
        }
        i.f("kindFilter");
        throw null;
    }

    @Override // n0.a.a.a.u0.d.a.b0.n.k
    public n0.a.a.a.u0.b.k o() {
        return this.p;
    }

    public final n0.a.a.a.u0.b.e t(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.d.a.d0.g gVar) {
        n0.a.a.a.u0.f.d dVar2 = n0.a.a.a.u0.f.f.a;
        boolean z = true;
        if (dVar != null) {
            if (dVar.j().isEmpty() || dVar.g) {
                z = false;
            }
            if (!z) {
                return null;
            }
            Set set = (Set) this.m.invoke();
            if (gVar != null || set == null || set.contains(dVar.j())) {
                return this.n.i(new a(dVar, gVar));
            }
            return null;
        }
        n0.a.a.a.u0.f.f.a(1);
        throw null;
    }

    /* renamed from: u */
    public n0.a.a.a.u0.b.e b(n0.a.a.a.u0.f.d dVar, n0.a.a.a.u0.c.a.b bVar) {
        if (dVar == null) {
            i.f("name");
            throw null;
        } else if (bVar != null) {
            return t(dVar, null);
        } else {
            i.f("location");
            throw null;
        }
    }
}
