package n0.a.a.a.u0.d.b;

import m0.b.a.a.a;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.y;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.f.f;
import n0.d0.g;
import n0.z.c.i;

public final class v {
    public static final String a(e eVar, s<?> sVar) {
        e eVar2 = null;
        if (eVar == null) {
            i.f("klass");
            throw null;
        } else if (sVar != null) {
            String e = sVar.e(eVar);
            if (e != null) {
                return e;
            }
            k c = eVar.c();
            i.b(c, "klass.containingDeclaration");
            d d = eVar.d();
            d dVar = f.a;
            if (d == null || d.g) {
                d = f.c;
            }
            if (d != null) {
                i.b(d, "SpecialNames.safeIdentifier(klass.name)");
                String l = d.l();
                i.b(l, "SpecialNames.safeIdentifier(klass.name).identifier");
                if (c instanceof y) {
                    b f = ((y) c).f();
                    if (f.d()) {
                        return l;
                    }
                    StringBuilder sb = new StringBuilder();
                    String b = f.b();
                    i.b(b, "fqName.asString()");
                    sb.append(g.v(b, '.', '/', false, 4));
                    sb.append('/');
                    sb.append(l);
                    return sb.toString();
                }
                if (c instanceof e) {
                    eVar2 = c;
                }
                e eVar3 = eVar2;
                if (eVar3 != null) {
                    String a = sVar.a(eVar3);
                    if (a == null) {
                        a = a(eVar3, sVar);
                    }
                    return a.L(a, '$', l);
                }
                throw new IllegalArgumentException("Unexpected container: " + c + " for " + eVar);
            }
            f.a(0);
            throw null;
        } else {
            i.f("typeMappingConfiguration");
            throw null;
        }
    }

    /* JADX WARN: Incorrect args count in method signature: <T:Ljava/lang/Object;>(Ln0/a/a/a/u0/m/d0;Ln0/a/a/a/u0/d/b/i<TT;>;Ln0/a/a/a/u0/d/b/u;Ln0/a/a/a/u0/d/b/s<+TT;>;Ljava/lang/Object<TT;>;Ln0/z/b/q<-Ln0/a/a/a/u0/m/d0;-TT;-Ln0/a/a/a/u0/d/b/u;Ln0/t;>;)TT; */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0154, code lost:
        if (r9 == false) goto L_0x0157;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object b(n0.a.a.a.u0.m.d0 r17, n0.a.a.a.u0.d.b.i r18, n0.a.a.a.u0.d.b.u r19, n0.a.a.a.u0.d.b.s r20, n0.z.b.q r21) {
        /*
        // Method dump skipped, instructions count: 788
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.d.b.v.b(n0.a.a.a.u0.m.d0, n0.a.a.a.u0.d.b.i, n0.a.a.a.u0.d.b.u, n0.a.a.a.u0.d.b.s, n0.z.b.q):java.lang.Object");
    }
}
