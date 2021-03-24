package p0.a.a.a.u0.d.b;

import o0.b.a.a.a;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.y;
import p0.a.a.a.u0.f.b;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.f.f;
import p0.d0.g;
import p0.z.c.i;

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

    /* JADX WARN: Incorrect args count in method signature: <T:Ljava/lang/Object;>(Lp0/a/a/a/u0/m/d0;Lp0/a/a/a/u0/d/b/i<TT;>;Lp0/a/a/a/u0/d/b/u;Lp0/a/a/a/u0/d/b/s<+TT;>;Ljava/lang/Object<TT;>;Lp0/z/b/q<-Lp0/a/a/a/u0/m/d0;-TT;-Lp0/a/a/a/u0/d/b/u;Lp0/t;>;)TT; */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0154, code lost:
        if (r9 == false) goto L_0x0157;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object b(p0.a.a.a.u0.m.d0 r17, p0.a.a.a.u0.d.b.i r18, p0.a.a.a.u0.d.b.u r19, p0.a.a.a.u0.d.b.s r20, p0.z.b.q r21) {
        /*
        // Method dump skipped, instructions count: 788
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.d.b.v.b(p0.a.a.a.u0.m.d0, p0.a.a.a.u0.d.b.i, p0.a.a.a.u0.d.b.u, p0.a.a.a.u0.d.b.s, p0.z.b.q):java.lang.Object");
    }
}
