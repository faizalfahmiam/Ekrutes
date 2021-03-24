package n0.a.a.a.u0.b;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.c1.n0;
import n0.a.a.a.u0.b.c1.p;
import n0.a.a.a.u0.j.w.i;
import n0.a.a.a.u0.l.b;
import n0.a.a.a.u0.l.j;
import n0.a.a.a.u0.m.j1;
import n0.a.a.a.u0.m.l1.f;
import n0.a.a.a.u0.m.n;
import n0.a.a.a.u0.m.v0;
import n0.v.l;
import n0.v.r;
import n0.z.c.i;

public final class x {
    public final n0.a.a.a.u0.l.d<n0.a.a.a.u0.f.b, y> a;
    public final n0.a.a.a.u0.l.d<a, e> b;
    public final j c;
    public final w d;

    public static final class a {
        public final n0.a.a.a.u0.f.a a;
        public final List<Integer> b;

        public a(n0.a.a.a.u0.f.a aVar, List<Integer> list) {
            this.a = aVar;
            this.b = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return i.a(this.a, aVar.a) && i.a(this.b, aVar.b);
        }

        public int hashCode() {
            n0.a.a.a.u0.f.a aVar = this.a;
            int i = 0;
            int hashCode = (aVar != null ? aVar.hashCode() : 0) * 31;
            List<Integer> list = this.b;
            if (list != null) {
                i = list.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            StringBuilder s = m0.b.a.a.a.s("ClassRequest(classId=");
            s.append(this.a);
            s.append(", typeParametersCount=");
            s.append(this.b);
            s.append(")");
            return s.toString();
        }
    }

    public static final class b extends n0.a.a.a.u0.b.c1.j {
        public final List<r0> m;
        public final n n;
        public final boolean o;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(j jVar, k kVar, n0.a.a.a.u0.f.d dVar, boolean z, int i) {
            super(jVar, kVar, dVar, m0.a, false);
            if (jVar == null) {
                i.f("storageManager");
                throw null;
            } else if (kVar != null) {
                this.o = z;
                n0.b0.c d = n0.b0.d.d(0, i);
                ArrayList arrayList = new ArrayList(m0.k.a.a.A(d, 10));
                Iterator it = d.iterator();
                while (((n0.b0.b) it).g) {
                    int b = ((r) it).b();
                    Objects.requireNonNull(h.c);
                    h hVar = h.a.a;
                    j1 j1Var = j1.INVARIANT;
                    StringBuilder sb = new StringBuilder();
                    sb.append('T');
                    sb.append(b);
                    arrayList.add(n0.W0(this, hVar, false, j1Var, n0.a.a.a.u0.f.d.n(sb.toString()), b, jVar));
                }
                this.m = arrayList;
                this.n = new n(this, arrayList, m0.k.a.a.J2(n0.a.a.a.u0.j.u.b.k(this).t().f()), jVar);
            } else {
                i.f("container");
                throw null;
            }
        }

        @Override // n0.a.a.a.u0.b.e
        public e A0() {
            return null;
        }

        @Override // n0.a.a.a.u0.b.c1.j, n0.a.a.a.u0.b.u
        public boolean H() {
            return false;
        }

        @Override // n0.a.a.a.u0.b.u
        public boolean I0() {
            return false;
        }

        @Override // n0.a.a.a.u0.b.e
        public boolean L() {
            return false;
        }

        @Override // n0.a.a.a.u0.b.e
        public boolean S0() {
            return false;
        }

        @Override // n0.a.a.a.u0.b.c1.w
        public n0.a.a.a.u0.j.w.i b0(f fVar) {
            if (fVar != null) {
                return i.b.b;
            }
            n0.z.c.i.f("kotlinTypeRefiner");
            throw null;
        }

        @Override // n0.a.a.a.u0.b.e
        public Collection<e> d0() {
            return l.f;
        }

        @Override // n0.a.a.a.u0.b.o, n0.a.a.a.u0.b.u, n0.a.a.a.u0.b.e
        public z0 h() {
            z0 z0Var = y0.e;
            n0.z.c.i.b(z0Var, "Visibilities.PUBLIC");
            return z0Var;
        }

        @Override // n0.a.a.a.u0.b.u
        public boolean j0() {
            return false;
        }

        @Override // n0.a.a.a.u0.b.i
        public boolean k0() {
            return this.o;
        }

        @Override // n0.a.a.a.u0.b.h
        public v0 l() {
            return this.n;
        }

        @Override // n0.a.a.a.u0.b.u, n0.a.a.a.u0.b.e
        public v m() {
            return v.FINAL;
        }

        @Override // n0.a.a.a.u0.b.e
        public Collection<d> n() {
            return n0.v.n.f;
        }

        @Override // n0.a.a.a.u0.b.e
        public f o() {
            return f.CLASS;
        }

        @Override // n0.a.a.a.u0.b.a1.a
        public h r() {
            Objects.requireNonNull(h.c);
            return h.a.a;
        }

        public String toString() {
            StringBuilder s = m0.b.a.a.a.s("class ");
            s.append(d());
            s.append(" (not found)");
            return s.toString();
        }

        @Override // n0.a.a.a.u0.b.e
        public boolean u() {
            return false;
        }

        @Override // n0.a.a.a.u0.b.e
        public d w0() {
            return null;
        }

        @Override // n0.a.a.a.u0.b.e
        public n0.a.a.a.u0.j.w.i x0() {
            return i.b.b;
        }

        @Override // n0.a.a.a.u0.b.e, n0.a.a.a.u0.b.i
        public List<r0> z() {
            return this.m;
        }
    }

    public static final class c extends n0.z.c.j implements n0.z.b.l<a, b> {
        public final /* synthetic */ x g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(x xVar) {
            super(1);
            this.g = xVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX WARNING: Code restructure failed: missing block: B:7:0x0022, code lost:
            if (r1 != null) goto L_0x003a;
         */
        @Override // n0.z.b.l
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public n0.a.a.a.u0.b.x.b i(n0.a.a.a.u0.b.x.a r9) {
            /*
            // Method dump skipped, instructions count: 129
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.b.x.c.i(java.lang.Object):java.lang.Object");
        }
    }

    public static final class d extends n0.z.c.j implements n0.z.b.l<n0.a.a.a.u0.f.b, p> {
        public final /* synthetic */ x g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(x xVar) {
            super(1);
            this.g = xVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public p i(n0.a.a.a.u0.f.b bVar) {
            n0.a.a.a.u0.f.b bVar2 = bVar;
            if (bVar2 != null) {
                return new p(this.g.d, bVar2);
            }
            n0.z.c.i.f("fqName");
            throw null;
        }
    }

    public x(j jVar, w wVar) {
        if (jVar == null) {
            n0.z.c.i.f("storageManager");
            throw null;
        } else if (wVar != null) {
            this.c = jVar;
            this.d = wVar;
            this.a = jVar.g(new d(this));
            this.b = jVar.g(new c(this));
        } else {
            n0.z.c.i.f("module");
            throw null;
        }
    }

    public final e a(n0.a.a.a.u0.f.a aVar, List<Integer> list) {
        return (e) ((b.m) this.b).i(new a(aVar, list));
    }
}
