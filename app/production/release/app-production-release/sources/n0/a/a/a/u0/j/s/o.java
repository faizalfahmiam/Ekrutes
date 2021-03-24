package n0.a.a.a.u0.j.s;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.m.a1;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.e0;
import n0.a.a.a.u0.m.j1;
import n0.a.a.a.u0.m.k0;
import n0.a.a.a.u0.m.v0;
import n0.g;
import n0.v.f;
import n0.v.l;
import n0.z.c.i;
import n0.z.c.j;

public final class o implements v0 {
    public final long a;
    public final w b;
    public final Set<d0> c;
    public final k0 d = e0.c(h.a.a, this, false);
    public final g e = m0.k.a.a.Y1(new a(this));

    public static final class a extends j implements n0.z.b.a<List<k0>> {
        public final /* synthetic */ o g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(o oVar) {
            super(0);
            this.g = oVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public List<k0> invoke() {
            boolean z = true;
            e j = this.g.t().j("Comparable");
            i.b(j, "builtIns.comparable");
            k0 p = j.p();
            i.b(p, "builtIns.comparable.defaultType");
            List F = f.F(m0.k.a.a.x2(p, m0.k.a.a.c2(new a1(j1.IN_VARIANCE, this.g.d)), null, 2));
            o oVar = this.g;
            w wVar = oVar.b;
            if (wVar != null) {
                k0[] k0VarArr = new k0[4];
                k0VarArr[0] = wVar.t().n();
                n0.a.a.a.u0.a.g t = wVar.t();
                Objects.requireNonNull(t);
                k0 u = t.u(n0.a.a.a.u0.a.i.LONG);
                if (u != null) {
                    k0VarArr[1] = u;
                    n0.a.a.a.u0.a.g t2 = wVar.t();
                    Objects.requireNonNull(t2);
                    k0 u2 = t2.u(n0.a.a.a.u0.a.i.BYTE);
                    if (u2 != null) {
                        k0VarArr[2] = u2;
                        n0.a.a.a.u0.a.g t3 = wVar.t();
                        Objects.requireNonNull(t3);
                        k0 u3 = t3.u(n0.a.a.a.u0.a.i.SHORT);
                        if (u3 != null) {
                            k0VarArr[3] = u3;
                            List B = f.B(k0VarArr);
                            if (!B.isEmpty()) {
                                Iterator it = B.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    if (!(!oVar.c.contains((d0) it.next()))) {
                                        z = false;
                                        break;
                                    }
                                }
                            }
                            if (!z) {
                                k0 p2 = this.g.t().j("Number").p();
                                if (p2 != null) {
                                    F.add(p2);
                                } else {
                                    n0.a.a.a.u0.a.g.a(54);
                                    throw null;
                                }
                            }
                            return F;
                        }
                        n0.a.a.a.u0.a.g.a(56);
                        throw null;
                    }
                    n0.a.a.a.u0.a.g.a(55);
                    throw null;
                }
                n0.a.a.a.u0.a.g.a(58);
                throw null;
            }
            i.f("$this$allSignedLiteralTypes");
            throw null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: java.util.Set<? extends n0.a.a.a.u0.m.d0> */
    /* JADX WARN: Multi-variable type inference failed */
    public o(long j, w wVar, Set<? extends d0> set) {
        Objects.requireNonNull(h.c);
        this.a = j;
        this.b = wVar;
        this.c = set;
    }

    @Override // n0.a.a.a.u0.m.v0
    public v0 a(n0.a.a.a.u0.m.l1.f fVar) {
        return this;
    }

    @Override // n0.a.a.a.u0.m.v0
    public boolean b() {
        return false;
    }

    @Override // n0.a.a.a.u0.m.v0
    public n0.a.a.a.u0.b.h d() {
        return null;
    }

    @Override // n0.a.a.a.u0.m.v0
    public Collection<d0> e() {
        return (List) this.e.getValue();
    }

    @Override // n0.a.a.a.u0.m.v0
    public List<r0> f() {
        return l.f;
    }

    public final boolean g(v0 v0Var) {
        Set<d0> set = this.c;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            if (i.a(it.next().W0(), v0Var)) {
                return true;
            }
        }
        return false;
    }

    @Override // n0.a.a.a.u0.m.v0
    public n0.a.a.a.u0.a.g t() {
        return this.b.t();
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("IntegerLiteralType");
        StringBuilder q = m0.b.a.a.a.q('[');
        q.append(f.x(this.c, ",", null, null, 0, null, p.g, 30));
        q.append(']');
        s.append(q.toString());
        return s.toString();
    }
}
