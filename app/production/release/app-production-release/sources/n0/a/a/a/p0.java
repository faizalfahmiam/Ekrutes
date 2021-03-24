package n0.a.a.a;

import java.lang.reflect.Method;
import n0.a.a.a.d;
import n0.a.a.a.e;
import n0.a.a.a.u0.b.d1.b.q;
import n0.a.a.a.u0.b.d1.b.t;
import n0.a.a.a.u0.b.d1.b.w;
import n0.a.a.a.u0.b.d1.b.z;
import n0.a.a.a.u0.b.f0;
import n0.a.a.a.u0.b.g0;
import n0.a.a.a.u0.b.h0;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.s;
import n0.a.a.a.u0.d.a.a0.f;
import n0.a.a.a.u0.d.a.d0.l;
import n0.a.a.a.u0.e.a0.a;
import n0.a.a.a.u0.e.a0.b.e;
import n0.a.a.a.u0.e.n;
import n0.a.a.a.u0.f.a;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.h.h;
import n0.a.a.a.u0.h.p;
import n0.a.a.a.u0.j.g;
import n0.a.a.a.u0.j.v.c;
import n0.a.a.a.u0.k.b.g0.j;
import n0.z.c.i;

public final class p0 {
    public static final a a;
    public static final p0 b = null;

    static {
        a l = a.l(new b("java.lang.Void"));
        i.b(l, "ClassId.topLevel(FqName(\"java.lang.Void\"))");
        a = l;
    }

    public static final n0.a.a.a.u0.a.i a(Class<?> cls) {
        if (!cls.isPrimitive()) {
            return null;
        }
        c j = c.j(cls.getSimpleName());
        i.b(j, "JvmPrimitiveType.get(simpleName)");
        return j.n();
    }

    public static final d.e b(s sVar) {
        String L0 = m0.k.a.a.L0(sVar);
        if (L0 == null) {
            L0 = sVar instanceof g0 ? n0.a.a.a.u0.d.a.s.b(n0.a.a.a.u0.j.u.b.m(sVar).d().j()) : sVar instanceof h0 ? n0.a.a.a.u0.d.a.s.c(n0.a.a.a.u0.j.u.b.m(sVar).d().j()) : sVar.d().j();
            i.b(L0, "when (descriptor) {\n    …name.asString()\n        }");
        }
        return new d.e(new e.b(L0, m0.k.a.a.F(sVar, false, false, 1)));
    }

    public static final e c(f0 f0Var) {
        d.e eVar = null;
        Method method = null;
        if (f0Var != null) {
            n0.a.a.a.u0.b.b z = g.z(f0Var);
            i.b(z, "DescriptorUtils.unwrapFa…ssiblyOverriddenProperty)");
            f0 a2 = ((f0) z).a();
            i.b(a2, "DescriptorUtils.unwrapFa…rriddenProperty).original");
            if (a2 instanceof j) {
                j jVar = (j) a2;
                n nVar = jVar.F;
                h.f<n, a.d> fVar = n0.a.a.a.u0.e.a0.a.d;
                i.b(fVar, "JvmProtoBuf.propertySignature");
                a.d dVar = (a.d) m0.k.a.a.E0(nVar, fVar);
                if (dVar != null) {
                    return new e.c(a2, nVar, dVar, jVar.G, jVar.H);
                }
            } else if (a2 instanceof n0.a.a.a.u0.d.a.a0.g) {
                m0 v = ((n0.a.a.a.u0.d.a.a0.g) a2).v();
                if (!(v instanceof n0.a.a.a.u0.d.a.c0.a)) {
                    v = null;
                }
                n0.a.a.a.u0.d.a.c0.a aVar = (n0.a.a.a.u0.d.a.c0.a) v;
                l b2 = aVar != null ? aVar.b() : null;
                if (b2 instanceof w) {
                    return new e.a(((w) b2).a);
                }
                if (b2 instanceof z) {
                    Method method2 = ((z) b2).a;
                    h0 L0 = a2.L0();
                    m0 v2 = L0 != null ? L0.v() : null;
                    if (!(v2 instanceof n0.a.a.a.u0.d.a.c0.a)) {
                        v2 = null;
                    }
                    n0.a.a.a.u0.d.a.c0.a aVar2 = (n0.a.a.a.u0.d.a.c0.a) v2;
                    l b3 = aVar2 != null ? aVar2.b() : null;
                    if (!(b3 instanceof z)) {
                        b3 = null;
                    }
                    z zVar = (z) b3;
                    if (zVar != null) {
                        method = zVar.a;
                    }
                    return new e.b(method2, method);
                }
                throw new h0("Incorrect resolution sequence for Java field " + a2 + " (source = " + b2 + ')');
            }
            g0 q = a2.q();
            if (q != null) {
                d.e b4 = b(q);
                h0 L02 = a2.L0();
                if (L02 != null) {
                    eVar = b(L02);
                }
                return new e.d(b4, eVar);
            }
            i.e();
            throw null;
        }
        i.f("possiblyOverriddenProperty");
        throw null;
    }

    public static final d d(s sVar) {
        Method method;
        e.b a2;
        e.b c;
        l lVar = null;
        if (sVar != null) {
            n0.a.a.a.u0.b.b z = g.z(sVar);
            i.b(z, "DescriptorUtils.unwrapFa…siblySubstitutedFunction)");
            s a3 = ((s) z).a();
            i.b(a3, "DescriptorUtils.unwrapFa…titutedFunction).original");
            if (a3 instanceof n0.a.a.a.u0.k.b.g0.b) {
                n0.a.a.a.u0.k.b.g0.b bVar = (n0.a.a.a.u0.k.b.g0.b) a3;
                p U = bVar.U();
                if ((U instanceof n0.a.a.a.u0.e.i) && (c = n0.a.a.a.u0.e.a0.b.h.b.c((n0.a.a.a.u0.e.i) U, bVar.Q0(), bVar.z0())) != null) {
                    return new d.e(c);
                }
                if (!(U instanceof n0.a.a.a.u0.e.d) || (a2 = n0.a.a.a.u0.e.a0.b.h.b.a((n0.a.a.a.u0.e.d) U, bVar.Q0(), bVar.z0())) == null) {
                    return b(a3);
                }
                k c2 = sVar.c();
                i.b(c2, "possiblySubstitutedFunction.containingDeclaration");
                return m0.k.a.a.E1(c2) ? new d.e(a2) : new d.C0114d(a2);
            } else if (a3 instanceof f) {
                m0 v = ((f) a3).v();
                if (!(v instanceof n0.a.a.a.u0.d.a.c0.a)) {
                    v = null;
                }
                n0.a.a.a.u0.d.a.c0.a aVar = (n0.a.a.a.u0.d.a.c0.a) v;
                l b2 = aVar != null ? aVar.b() : null;
                if (b2 instanceof z) {
                    lVar = b2;
                }
                z zVar = (z) lVar;
                if (zVar != null && (method = zVar.a) != null) {
                    return new d.c(method);
                }
                throw new h0("Incorrect resolution sequence for Java method " + a3);
            } else if (a3 instanceof n0.a.a.a.u0.d.a.a0.c) {
                m0 v2 = ((n0.a.a.a.u0.d.a.a0.c) a3).v();
                if (!(v2 instanceof n0.a.a.a.u0.d.a.c0.a)) {
                    v2 = null;
                }
                n0.a.a.a.u0.d.a.c0.a aVar2 = (n0.a.a.a.u0.d.a.c0.a) v2;
                if (aVar2 != null) {
                    lVar = aVar2.b();
                }
                if (lVar instanceof t) {
                    return new d.b(((t) lVar).a);
                }
                if (lVar instanceof q) {
                    q qVar = (q) lVar;
                    if (qVar.C()) {
                        return new d.a(qVar.a);
                    }
                }
                throw new h0("Incorrect resolution sequence for Java constructor " + a3 + " (" + lVar + ')');
            } else {
                boolean z2 = true;
                if (!(a3.d().equals(g.b) && m0.k.a.a.y1(a3))) {
                    if (!(a3.d().equals(g.a) && m0.k.a.a.y1(a3))) {
                        n0.a.a.a.u0.f.d d = a3.d();
                        n0.a.a.a.u0.a.p.a aVar3 = n0.a.a.a.u0.a.p.a.f;
                        if (!i.a(d, n0.a.a.a.u0.a.p.a.e) || !a3.j().isEmpty()) {
                            z2 = false;
                        }
                    }
                }
                if (z2) {
                    return b(a3);
                }
                throw new h0("Unknown origin of " + a3 + " (" + a3.getClass() + ')');
            }
        } else {
            i.f("possiblySubstitutedFunction");
            throw null;
        }
    }
}
