package n0.a.a.a.u0.k.b;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import n0.a.a.a.u0.a.g;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.z;
import n0.a.a.a.u0.e.t;
import n0.a.a.a.u0.e.w;
import n0.a.a.a.u0.e.z.c;
import n0.a.a.a.u0.e.z.g;
import n0.a.a.a.u0.k.b.g0.d;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class h {
    public static final Set<n0.a.a.a.u0.f.a> c = m0.k.a.a.J2(n0.a.a.a.u0.f.a.l(g.k.c.i()));
    public static final h d = null;
    public final l<a, e> a;
    public final j b;

    public static final class a {
        public final n0.a.a.a.u0.f.a a;
        public final f b;

        public a(n0.a.a.a.u0.f.a aVar, f fVar) {
            this.a = aVar;
            this.b = fVar;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && i.a(this.a, ((a) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    public static final class b extends j implements l<a, e> {
        public final /* synthetic */ h g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(h hVar) {
            super(1);
            this.g = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public e i(a aVar) {
            T t;
            l a;
            a aVar2 = aVar;
            if (aVar2 != null) {
                h hVar = this.g;
                Objects.requireNonNull(hVar);
                n0.a.a.a.u0.f.a aVar3 = aVar2.a;
                for (n0.a.a.a.u0.b.b1.b bVar : hVar.b.k) {
                    e c = bVar.c(aVar3);
                    if (c != null) {
                        return c;
                    }
                }
                if (h.c.contains(aVar3)) {
                    return null;
                }
                f fVar = aVar2.b;
                if (fVar == null) {
                    fVar = hVar.b.e.a(aVar3);
                }
                if (fVar == null) {
                    return null;
                }
                c cVar = fVar.a;
                n0.a.a.a.u0.e.c cVar2 = fVar.b;
                n0.a.a.a.u0.e.z.a aVar4 = fVar.c;
                m0 m0Var = fVar.d;
                n0.a.a.a.u0.f.a g2 = aVar3.g();
                if (g2 != null) {
                    e a2 = hVar.a(g2, null);
                    if (!(a2 instanceof d)) {
                        a2 = null;
                    }
                    d dVar = (d) a2;
                    if (dVar == null) {
                        return null;
                    }
                    n0.a.a.a.u0.f.d j = aVar3.j();
                    i.b(j, "classId.shortClassName");
                    if (!dVar.q.a(dVar.n.c.q.c()).l().contains(j)) {
                        return null;
                    }
                    a = dVar.n;
                } else {
                    z zVar = hVar.b.g;
                    n0.a.a.a.u0.f.b h = aVar3.h();
                    i.b(h, "classId.packageFqName");
                    Iterator<T> it = zVar.a(h).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            t = null;
                            break;
                        }
                        t = it.next();
                        T t2 = t;
                        boolean z = true;
                        if (t2 instanceof n) {
                            T t3 = t2;
                            n0.a.a.a.u0.f.d j2 = aVar3.j();
                            i.b(j2, "classId.shortClassName");
                            Objects.requireNonNull(t3);
                            n0.a.a.a.u0.j.w.i y = t3.y();
                            if ((y instanceof n0.a.a.a.u0.k.b.g0.h) && ((n0.a.a.a.u0.k.b.g0.h) y).l().contains(j2)) {
                                continue;
                            } else {
                                z = false;
                                continue;
                            }
                        }
                        if (z) {
                            break;
                        }
                    }
                    T t4 = t;
                    if (t4 == null) {
                        return null;
                    }
                    j jVar = hVar.b;
                    t tVar = cVar2.y;
                    i.b(tVar, "classProto.typeTable");
                    n0.a.a.a.u0.e.z.e eVar = new n0.a.a.a.u0.e.z.e(tVar);
                    g.a aVar5 = n0.a.a.a.u0.e.z.g.c;
                    w wVar = cVar2.A;
                    i.b(wVar, "classProto.versionRequirementTable");
                    a = jVar.a(t4, cVar, eVar, aVar5.a(wVar), aVar4, null);
                }
                return new d(a, cVar2, cVar, aVar4, m0Var);
            }
            i.f("key");
            throw null;
        }
    }

    public h(j jVar) {
        this.b = jVar;
        this.a = jVar.b.h(new b(this));
    }

    public final e a(n0.a.a.a.u0.f.a aVar, f fVar) {
        if (aVar != null) {
            return this.a.i(new a(aVar, fVar));
        }
        i.f("classId");
        throw null;
    }
}
