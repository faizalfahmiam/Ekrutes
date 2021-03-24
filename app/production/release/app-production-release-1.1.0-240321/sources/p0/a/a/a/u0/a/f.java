package p0.a.a.a.u0.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p0.a.a.a.u0.a.g;
import p0.a.a.a.u0.a.o.a;
import p0.a.a.a.u0.a.o.b;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.b.a1.j;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.f.b;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.j.s.w;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.e0;
import p0.a.a.a.u0.m.k0;
import p0.a.a.a.u0.m.o1.c;
import p0.a.a.a.u0.m.y0;
import p0.v.m;
import p0.z.c.i;

public final class f {
    public static final k0 a(g gVar, h hVar, d0 d0Var, List<? extends d0> list, List<d> list2, d0 d0Var2, boolean z) {
        e eVar;
        h hVar2;
        d dVar;
        if (gVar == null) {
            i.f("builtIns");
            throw null;
        } else if (hVar == null) {
            i.f("annotations");
            throw null;
        } else if (list == null) {
            i.f("parameterTypes");
            throw null;
        } else if (d0Var2 != null) {
            int i = 0;
            ArrayList arrayList = new ArrayList(list.size() + (d0Var != null ? 1 : 0) + 1);
            c.c(arrayList, d0Var != null ? c.i(d0Var) : null);
            for (T t : list) {
                int i2 = i + 1;
                if (i >= 0) {
                    T t2 = t;
                    if (list2 == null || (dVar = list2.get(i)) == null || dVar.g) {
                        dVar = null;
                    }
                    if (dVar != null) {
                        b bVar = g.k.x;
                        i.b(bVar, "KotlinBuiltIns.FQ_NAMES.parameterName");
                        d n = d.n("name");
                        String j = dVar.j();
                        i.b(j, "name.asString()");
                        Map singletonMap = Collections.singletonMap(n, new w(j));
                        i.b(singletonMap, "java.util.Collections.si…(pair.first, pair.second)");
                        t2 = c.b0(t2, h.c.a(p0.v.f.H(t2.r(), new j(gVar, bVar, singletonMap))));
                    }
                    arrayList.add(c.i(t2));
                    i = i2;
                } else {
                    p0.v.f.T();
                    throw null;
                }
            }
            arrayList.add(c.i(d0Var2));
            int size = list.size();
            if (d0Var != null) {
                size++;
            }
            if (z) {
                eVar = gVar.x(size);
            } else {
                eVar = gVar.j(g.m(size));
            }
            i.b(eVar, "if (suspendFunction) bui…tFunction(parameterCount)");
            if (d0Var != null) {
                g.d dVar2 = g.k;
                b bVar2 = dVar2.w;
                i.b(bVar2, "KotlinBuiltIns.FQ_NAMES.extensionFunctionType");
                if (hVar.k(bVar2) == null) {
                    h.a aVar = h.c;
                    b bVar3 = dVar2.w;
                    i.b(bVar3, "KotlinBuiltIns.FQ_NAMES.extensionFunctionType");
                    hVar2 = aVar.a(p0.v.f.H(hVar, new j(gVar, bVar3, m.f)));
                    return e0.d(hVar2, eVar, arrayList);
                }
            }
            hVar2 = hVar;
            return e0.d(hVar2, eVar, arrayList);
        } else {
            i.f("returnType");
            throw null;
        }
    }

    public static final d b(d0 d0Var) {
        T t;
        h r = d0Var.r();
        b bVar = g.k.x;
        i.b(bVar, "KotlinBuiltIns.FQ_NAMES.parameterName");
        p0.a.a.a.u0.b.a1.c k = r.k(bVar);
        if (k != null) {
            Object P = p0.v.f.P(k.a().values());
            if (!(P instanceof w)) {
                P = null;
            }
            w wVar = (w) P;
            if (!(wVar == null || (t = wVar.a) == null)) {
                if (!d.p(t)) {
                    t = null;
                }
                if (t != null) {
                    return d.n(t);
                }
            }
        }
        return null;
    }

    public static final b.EnumC0136b c(k kVar) {
        if (!(kVar instanceof e) || !g.N(kVar)) {
            return null;
        }
        p0.a.a.a.u0.f.c i = p0.a.a.a.u0.j.u.b.i(kVar);
        if (!i.f() || i.e()) {
            return null;
        }
        a.C0135a aVar = a.c;
        String j = i.h().j();
        i.b(j, "shortName().asString()");
        p0.a.a.a.u0.f.b e = i.i().e();
        i.b(e, "toSafe().parent()");
        a.b a = aVar.a(j, e);
        if (a != null) {
            return a.a;
        }
        return null;
    }

    public static final d0 d(d0 d0Var) {
        g(d0Var);
        if (i(d0Var)) {
            return ((y0) p0.v.f.o(d0Var.V0())).b();
        }
        return null;
    }

    public static final d0 e(d0 d0Var) {
        g(d0Var);
        d0 b = ((y0) p0.v.f.z(d0Var.V0())).b();
        i.b(b, "arguments.last().type");
        return b;
    }

    public static final List<y0> f(d0 d0Var) {
        if (d0Var != null) {
            g(d0Var);
            List<y0> V0 = d0Var.V0();
            return V0.subList((!g(d0Var) || !i(d0Var)) ? 0 : 1, V0.size() - 1);
        }
        i.f("$this$getValueParameterTypesFromFunctionType");
        throw null;
    }

    public static final boolean g(d0 d0Var) {
        b.EnumC0136b bVar = null;
        if (d0Var != null) {
            p0.a.a.a.u0.b.h d = d0Var.W0().d();
            if (d != null) {
                bVar = c(d);
            }
            return bVar == b.EnumC0136b.Function || bVar == b.EnumC0136b.SuspendFunction;
        }
        i.f("$this$isBuiltinFunctionalType");
        throw null;
    }

    public static final boolean h(d0 d0Var) {
        b.EnumC0136b bVar = null;
        if (d0Var != null) {
            p0.a.a.a.u0.b.h d = d0Var.W0().d();
            if (d != null) {
                bVar = c(d);
            }
            return bVar == b.EnumC0136b.SuspendFunction;
        }
        i.f("$this$isSuspendFunctionType");
        throw null;
    }

    public static final boolean i(d0 d0Var) {
        h r = d0Var.r();
        p0.a.a.a.u0.f.b bVar = g.k.w;
        i.b(bVar, "KotlinBuiltIns.FQ_NAMES.extensionFunctionType");
        return r.k(bVar) != null;
    }
}
