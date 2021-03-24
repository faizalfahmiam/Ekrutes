package n0.a.a.a.u0.a.o;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import m0.k.a.a;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.b;
import n0.a.a.a.u0.b.c1.j0;
import n0.a.a.a.u0.b.c1.o0;
import n0.a.a.a.u0.b.c1.s;
import n0.a.a.a.u0.b.i0;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.b.v;
import n0.a.a.a.u0.b.w0;
import n0.a.a.a.u0.b.y0;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.d1;
import n0.a.a.a.u0.m.j1;
import n0.a.a.a.u0.m.k0;
import n0.v.f;
import n0.v.l;
import n0.v.o;
import n0.v.p;
import n0.v.q;
import n0.z.c.i;

public final class d extends j0 {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(k kVar, d dVar, b.a aVar, boolean z) {
        super(kVar, dVar, h.a.a, n0.a.a.a.u0.n.k.g, aVar, m0.a);
        Objects.requireNonNull(h.c);
        this.q = true;
        this.z = z;
        this.A = false;
    }

    public static final d g1(b bVar, boolean z) {
        String str;
        if (bVar != null) {
            List<r0> list = bVar.l;
            d dVar = new d(bVar, null, b.a.DECLARATION, z);
            i0 U0 = bVar.U0();
            l lVar = l.f;
            ArrayList arrayList = new ArrayList();
            for (T t : list) {
                if (!(t.l0() == j1.IN_VARIANCE)) {
                    break;
                }
                arrayList.add(t);
            }
            Iterable c0 = f.c0(arrayList);
            ArrayList arrayList2 = new ArrayList(a.A(c0, 10));
            Iterator it = ((p) c0).iterator();
            while (true) {
                q qVar = (q) it;
                if (qVar.hasNext()) {
                    o oVar = (o) qVar.next();
                    int i = oVar.a;
                    T t2 = oVar.b;
                    String j = t2.d().j();
                    i.b(j, "typeParameter.name.asString()");
                    int hashCode = j.hashCode();
                    if (hashCode != 69) {
                        if (hashCode == 84 && j.equals("T")) {
                            str = "instance";
                            Objects.requireNonNull(h.c);
                            h hVar = h.a.a;
                            n0.a.a.a.u0.f.d n = n0.a.a.a.u0.f.d.n(str);
                            i.b(n, "Name.identifier(name)");
                            k0 p = t2.p();
                            i.b(p, "typeParameter.defaultType");
                            m0 m0Var = m0.a;
                            i.b(m0Var, "SourceElement.NO_SOURCE");
                            arrayList2.add(new o0(dVar, null, i, hVar, n, p, false, false, false, null, m0Var));
                            arrayList2 = arrayList2;
                            lVar = lVar;
                        }
                    } else if (j.equals("E")) {
                        str = "receiver";
                        Objects.requireNonNull(h.c);
                        h hVar2 = h.a.a;
                        n0.a.a.a.u0.f.d n2 = n0.a.a.a.u0.f.d.n(str);
                        i.b(n2, "Name.identifier(name)");
                        k0 p2 = t2.p();
                        i.b(p2, "typeParameter.defaultType");
                        m0 m0Var2 = m0.a;
                        i.b(m0Var2, "SourceElement.NO_SOURCE");
                        arrayList2.add(new o0(dVar, null, i, hVar2, n2, p2, false, false, false, null, m0Var2));
                        arrayList2 = arrayList2;
                        lVar = lVar;
                    }
                    str = j.toLowerCase();
                    i.b(str, "(this as java.lang.String).toLowerCase()");
                    Objects.requireNonNull(h.c);
                    h hVar22 = h.a.a;
                    n0.a.a.a.u0.f.d n22 = n0.a.a.a.u0.f.d.n(str);
                    i.b(n22, "Name.identifier(name)");
                    k0 p22 = t2.p();
                    i.b(p22, "typeParameter.defaultType");
                    m0 m0Var22 = m0.a;
                    i.b(m0Var22, "SourceElement.NO_SOURCE");
                    arrayList2.add(new o0(dVar, null, i, hVar22, n22, p22, false, false, false, null, m0Var22));
                    arrayList2 = arrayList2;
                    lVar = lVar;
                } else {
                    dVar.V0(null, U0, lVar, arrayList2, ((r0) f.z(list)).p(), v.ABSTRACT, y0.e);
                    dVar.B = true;
                    return dVar;
                }
            }
        } else {
            i.f("functionClass");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.b.c1.s, n0.a.a.a.u0.b.u
    public boolean H() {
        return false;
    }

    @Override // n0.a.a.a.u0.b.c1.s, n0.a.a.a.u0.b.c1.j0
    public s J0(k kVar, n0.a.a.a.u0.b.s sVar, b.a aVar, n0.a.a.a.u0.f.d dVar, h hVar, m0 m0Var) {
        if (kVar == null) {
            i.f("newOwner");
            throw null;
        } else if (aVar == null) {
            i.f("kind");
            throw null;
        } else if (hVar == null) {
            i.f("annotations");
            throw null;
        } else if (m0Var != null) {
            return new d(kVar, (d) sVar, aVar, this.z);
        } else {
            i.f("source");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.b.c1.s
    public n0.a.a.a.u0.b.s P0(s.c cVar) {
        boolean z;
        boolean z2;
        n0.a.a.a.u0.f.d dVar;
        boolean z3;
        d dVar2 = (d) super.P0(cVar);
        if (dVar2 == null) {
            return null;
        }
        List<w0> j = dVar2.j();
        i.b(j, "substituted.valueParameters");
        boolean z4 = true;
        if (!j.isEmpty()) {
            Iterator<T> it = j.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                T next = it.next();
                i.b(next, "it");
                d0 b = next.b();
                i.b(b, "it.type");
                if (n0.a.a.a.u0.a.f.b(b) != null) {
                    z3 = true;
                    continue;
                } else {
                    z3 = false;
                    continue;
                }
                if (z3) {
                    z = false;
                    break;
                }
            }
        }
        z = true;
        if (z) {
            return dVar2;
        }
        List<w0> j2 = dVar2.j();
        i.b(j2, "substituted.valueParameters");
        ArrayList arrayList = new ArrayList(a.A(j2, 10));
        for (T t : j2) {
            i.b(t, "it");
            d0 b2 = t.b();
            i.b(b2, "it.type");
            arrayList.add(n0.a.a.a.u0.a.f.b(b2));
        }
        int size = dVar2.j().size() - arrayList.size();
        List<w0> j3 = dVar2.j();
        i.b(j3, "valueParameters");
        ArrayList arrayList2 = new ArrayList(a.A(j3, 10));
        for (T t2 : j3) {
            i.b(t2, "it");
            n0.a.a.a.u0.f.d d = t2.d();
            i.b(d, "it.name");
            int s = t2.s();
            int i = s - size;
            if (i >= 0 && (dVar = (n0.a.a.a.u0.f.d) arrayList.get(i)) != null) {
                d = dVar;
            }
            arrayList2.add(t2.M0(dVar2, d, s));
        }
        s.c W0 = dVar2.W0(d1.b);
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (((n0.a.a.a.u0.f.d) it2.next()) == null) {
                    z2 = true;
                    continue;
                } else {
                    z2 = false;
                    continue;
                }
                if (z2) {
                    break;
                }
            }
        }
        z4 = false;
        W0.u = Boolean.valueOf(z4);
        W0.g = arrayList2;
        W0.e = dVar2.g0();
        i.b(W0, "newCopyBuilder(TypeSubst…   .setOriginal(original)");
        n0.a.a.a.u0.b.s P0 = super.P0(W0);
        if (P0 != null) {
            return P0;
        }
        i.e();
        throw null;
    }

    @Override // n0.a.a.a.u0.b.s, n0.a.a.a.u0.b.c1.s
    public boolean s0() {
        return false;
    }

    @Override // n0.a.a.a.u0.b.s, n0.a.a.a.u0.b.c1.s
    public boolean u() {
        return false;
    }
}
