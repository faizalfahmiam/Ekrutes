package n0.a.a.a.u0.k.b;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import m0.k.a.a;
import n0.a.a.a.u0.b.a1.c;
import n0.a.a.a.u0.b.d;
import n0.a.a.a.u0.b.h;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.b.w0;
import n0.a.a.a.u0.b.x;
import n0.a.a.a.u0.e.b;
import n0.a.a.a.u0.j.g;
import n0.a.a.a.u0.j.s.a0;
import n0.a.a.a.u0.j.s.j;
import n0.a.a.a.u0.j.s.k;
import n0.a.a.a.u0.j.s.l;
import n0.a.a.a.u0.j.s.n;
import n0.a.a.a.u0.j.s.s;
import n0.a.a.a.u0.j.s.t;
import n0.a.a.a.u0.j.s.v;
import n0.a.a.a.u0.j.s.y;
import n0.a.a.a.u0.j.s.z;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.k0;
import n0.l;
import n0.v.f;
import n0.v.m;
import n0.v.r;
import n0.z.c.i;

public final class e {
    public final w a;
    public final x b;

    public e(w wVar, x xVar) {
        if (wVar == null) {
            i.f("module");
            throw null;
        } else if (xVar != null) {
            this.a = wVar;
            this.b = xVar;
        } else {
            i.f("notFoundClasses");
            throw null;
        }
    }

    public final c a(b bVar, n0.a.a.a.u0.e.z.c cVar) {
        l lVar;
        if (bVar == null) {
            i.f("proto");
            throw null;
        } else if (cVar != null) {
            n0.a.a.a.u0.b.e k0 = a.k0(this.a, a.y0(cVar, bVar.h), this.b);
            Map map = m.f;
            if (bVar.i.size() != 0 && !n0.a.a.a.u0.m.w.j(k0) && g.m(k0)) {
                Collection<d> n = k0.n();
                i.b(n, "annotationClass.constructors");
                d dVar = (d) f.P(n);
                if (dVar != null) {
                    List<w0> j = dVar.j();
                    i.b(j, "constructor.valueParameters");
                    int h2 = a.h2(a.A(j, 10));
                    if (h2 < 16) {
                        h2 = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(h2);
                    for (T t : j) {
                        T t2 = t;
                        i.b(t2, "it");
                        linkedHashMap.put(t2.d(), t);
                    }
                    List<b.C0156b> list = bVar.i;
                    i.b(list, "proto.argumentList");
                    ArrayList arrayList = new ArrayList();
                    for (T t3 : list) {
                        i.b(t3, "it");
                        w0 w0Var = (w0) linkedHashMap.get(a.P0(cVar, t3.h));
                        if (w0Var != null) {
                            n0.a.a.a.u0.f.d P0 = a.P0(cVar, t3.h);
                            d0 b2 = w0Var.b();
                            i.b(b2, "parameter.type");
                            b.C0156b.c cVar2 = t3.i;
                            i.b(cVar2, "proto.value");
                            n0.a.a.a.u0.j.s.g<?> c = c(b2, cVar2, cVar);
                            if (!b(c, b2, cVar2)) {
                                c = null;
                            }
                            if (c == null) {
                                StringBuilder s = m0.b.a.a.a.s("Unexpected argument value: actual type ");
                                s.append(cVar2.h);
                                s.append(" != expected type ");
                                s.append(b2);
                                String sb = s.toString();
                                if (sb != null) {
                                    c = new l.a(sb);
                                } else {
                                    i.f("message");
                                    throw null;
                                }
                            }
                            lVar = new n0.l(P0, c);
                        } else {
                            lVar = null;
                        }
                        if (lVar != null) {
                            arrayList.add(lVar);
                        }
                    }
                    map = f.W(arrayList);
                }
            }
            return new n0.a.a.a.u0.b.a1.d(k0.p(), map, m0.a);
        } else {
            i.f("nameResolver");
            throw null;
        }
    }

    public final boolean b(n0.a.a.a.u0.j.s.g<?> gVar, d0 d0Var, b.C0156b.c cVar) {
        b.C0156b.c.EnumC0159c cVar2 = cVar.h;
        if (cVar2 != null) {
            int ordinal = cVar2.ordinal();
            if (ordinal == 9) {
                h d = d0Var.W0().d();
                if (!(d instanceof n0.a.a.a.u0.b.e)) {
                    d = null;
                }
                n0.a.a.a.u0.b.e eVar = (n0.a.a.a.u0.b.e) d;
                if (eVar == null || n0.a.a.a.u0.a.g.c(eVar, n0.a.a.a.u0.a.g.k.W)) {
                    return true;
                }
            } else if (ordinal == 12) {
                if ((gVar instanceof n0.a.a.a.u0.j.s.b) && ((n0.a.a.a.u0.j.s.b) gVar).a.size() == cVar.p.size()) {
                    d0 g = this.a.t().g(d0Var);
                    i.b(g, "builtIns.getArrayElementType(expectedType)");
                    n0.a.a.a.u0.j.s.b bVar = (n0.a.a.a.u0.j.s.b) gVar;
                    n0.b0.c r = f.r(bVar.a);
                    if ((r instanceof Collection) && ((Collection) r).isEmpty()) {
                        return true;
                    }
                    Iterator<Integer> it = r.iterator();
                    while (((n0.b0.b) it).g) {
                        int b2 = ((r) it).b();
                        b.C0156b.c cVar3 = cVar.p.get(b2);
                        i.b(cVar3, "value.getArrayElement(i)");
                        if (!b((n0.a.a.a.u0.j.s.g) bVar.a.get(b2), g, cVar3)) {
                        }
                    }
                    return true;
                }
                throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + gVar).toString());
            }
            return false;
        }
        return i.a(gVar.a(this.a), d0Var);
    }

    public final n0.a.a.a.u0.j.s.g<?> c(d0 d0Var, b.C0156b.c cVar, n0.a.a.a.u0.e.z.c cVar2) {
        n0.a.a.a.u0.j.s.g<?> gVar;
        if (d0Var == null) {
            i.f("expectedType");
            throw null;
        } else if (cVar == null) {
            i.f("value");
            throw null;
        } else if (cVar2 != null) {
            boolean F = m0.b.a.a.a.F(n0.a.a.a.u0.e.z.b.J, cVar.r, "Flags.IS_UNSIGNED.get(value.flags)");
            b.C0156b.c.EnumC0159c cVar3 = cVar.h;
            if (cVar3 != null) {
                switch (cVar3.ordinal()) {
                    case 0:
                        byte b2 = (byte) ((int) cVar.i);
                        return F ? new n0.a.a.a.u0.j.s.x(b2) : new n0.a.a.a.u0.j.s.d(b2);
                    case 1:
                        gVar = new n0.a.a.a.u0.j.s.e((char) ((int) cVar.i));
                        return gVar;
                    case 2:
                        short s = (short) ((int) cVar.i);
                        return F ? new a0(s) : new v(s);
                    case 3:
                        int i = (int) cVar.i;
                        gVar = F ? new y(i) : new n(i);
                        return gVar;
                    case 4:
                        long j = cVar.i;
                        return F ? new z(j) : new t(j);
                    case 5:
                        gVar = new n0.a.a.a.u0.j.s.m(cVar.j);
                        return gVar;
                    case 6:
                        gVar = new j(cVar.k);
                        return gVar;
                    case 7:
                        gVar = new n0.a.a.a.u0.j.s.c(cVar.i != 0);
                        return gVar;
                    case 8:
                        gVar = new n0.a.a.a.u0.j.s.w(cVar2.a(cVar.l));
                        return gVar;
                    case 9:
                        gVar = new s(a.y0(cVar2, cVar.m), cVar.q);
                        return gVar;
                    case 10:
                        gVar = new k(a.y0(cVar2, cVar.m), a.P0(cVar2, cVar.n));
                        return gVar;
                    case 11:
                        b bVar = cVar.o;
                        i.b(bVar, "value.annotation");
                        gVar = new n0.a.a.a.u0.j.s.a(a(bVar, cVar2));
                        return gVar;
                    case 12:
                        List<b.C0156b.c> list = cVar.p;
                        i.b(list, "value.arrayElementList");
                        ArrayList arrayList = new ArrayList(a.A(list, 10));
                        for (T t : list) {
                            k0 f = this.a.t().f();
                            i.b(f, "builtIns.anyType");
                            i.b(t, "it");
                            arrayList.add(c(f, t, cVar2));
                        }
                        return new n0.a.a.a.u0.j.s.b(arrayList, new n0.a.a.a.u0.j.s.h(d0Var));
                }
            }
            StringBuilder s2 = m0.b.a.a.a.s("Unsupported annotation argument type: ");
            s2.append(cVar.h);
            s2.append(" (expected ");
            s2.append(d0Var);
            s2.append(')');
            throw new IllegalStateException(s2.toString().toString());
        } else {
            i.f("nameResolver");
            throw null;
        }
    }
}
