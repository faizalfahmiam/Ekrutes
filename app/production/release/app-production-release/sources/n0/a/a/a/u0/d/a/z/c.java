package n0.a.a.a.u0.d.a.z;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.util.Map;
import n0.a.a.a.u0.a.g;
import n0.a.a.a.u0.d.a.b0.h;
import n0.a.a.a.u0.d.a.d0.a;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.f.d;
import n0.l;
import n0.v.f;
import n0.z.c.i;

public final class c {
    public static final b a;
    public static final b b;
    public static final b c;
    public static final b d;
    public static final b e;
    public static final d f;
    public static final d g;
    public static final d h;
    public static final Map<b, b> i;
    public static final Map<b, b> j;
    public static final c k = new c();

    static {
        b bVar = new b(Target.class.getCanonicalName());
        a = bVar;
        b bVar2 = new b(Retention.class.getCanonicalName());
        b = bVar2;
        b bVar3 = new b(Deprecated.class.getCanonicalName());
        c = bVar3;
        b bVar4 = new b(Documented.class.getCanonicalName());
        d = bVar4;
        b bVar5 = new b("java.lang.annotation.Repeatable");
        e = bVar5;
        d n = d.n("message");
        i.b(n, "Name.identifier(\"message\")");
        f = n;
        d n2 = d.n("allowedTargets");
        i.b(n2, "Name.identifier(\"allowedTargets\")");
        g = n2;
        d n3 = d.n("value");
        i.b(n3, "Name.identifier(\"value\")");
        h = n3;
        g.d dVar = g.k;
        i = f.E(new l(dVar.z, bVar), new l(dVar.C, bVar2), new l(dVar.D, bVar5), new l(dVar.E, bVar4));
        j = f.E(new l(bVar, dVar.z), new l(bVar2, dVar.C), new l(bVar3, dVar.t), new l(bVar5, dVar.D), new l(bVar4, dVar.E));
    }

    public final n0.a.a.a.u0.b.a1.c a(b bVar, n0.a.a.a.u0.d.a.d0.d dVar, h hVar) {
        a k2;
        a k3;
        if (dVar == null) {
            i.f("annotationOwner");
            throw null;
        } else if (hVar == null) {
            i.f("c");
            throw null;
        } else if (i.a(bVar, g.k.t) && ((k3 = dVar.k(c)) != null || dVar.s())) {
            return new e(k3, hVar);
        } else {
            b bVar2 = i.get(bVar);
            if (bVar2 == null || (k2 = dVar.k(bVar2)) == null) {
                return null;
            }
            return k.b(k2, hVar);
        }
    }

    public final n0.a.a.a.u0.b.a1.c b(a aVar, h hVar) {
        if (hVar != null) {
            n0.a.a.a.u0.f.a c2 = aVar.c();
            if (i.a(c2, n0.a.a.a.u0.f.a.l(a))) {
                return new i(aVar, hVar);
            }
            if (i.a(c2, n0.a.a.a.u0.f.a.l(b))) {
                return new h(aVar, hVar);
            }
            if (i.a(c2, n0.a.a.a.u0.f.a.l(e))) {
                b bVar = g.k.D;
                i.b(bVar, "KotlinBuiltIns.FQ_NAMES.repeatable");
                return new b(hVar, aVar, bVar);
            } else if (i.a(c2, n0.a.a.a.u0.f.a.l(d))) {
                b bVar2 = g.k.E;
                i.b(bVar2, "KotlinBuiltIns.FQ_NAMES.mustBeDocumented");
                return new b(hVar, aVar, bVar2);
            } else if (i.a(c2, n0.a.a.a.u0.f.a.l(c))) {
                return null;
            } else {
                return new n0.a.a.a.u0.d.a.b0.n.d(hVar, aVar);
            }
        } else {
            i.f("c");
            throw null;
        }
    }
}
