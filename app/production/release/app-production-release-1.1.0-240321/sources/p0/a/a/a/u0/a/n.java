package p0.a.a.a.u0.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import p0.a.a.a.u0.b.h;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.y;
import p0.a.a.a.u0.f.a;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.f1;
import p0.v.f;
import p0.z.c.i;

public final class n {
    public static final Set<d> a;
    public static final HashMap<a, a> b = new HashMap<>();
    public static final HashMap<a, a> c = new HashMap<>();
    public static final Set<d> d;
    public static final n e = new n();

    static {
        m[] values = m.values();
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            arrayList.add(values[i].f);
        }
        a = f.b0(arrayList);
        m[] values2 = m.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i2 = 0; i2 < 4; i2++) {
            linkedHashSet.add(values2[i2].g.j());
        }
        d = linkedHashSet;
        m[] values3 = m.values();
        for (int i3 = 0; i3 < 4; i3++) {
            m mVar = values3[i3];
            b.put(mVar.g, mVar.h);
            c.put(mVar.h, mVar.g);
        }
    }

    public final boolean a(d0 d0Var) {
        h d2;
        if (f1.p(d0Var) || (d2 = d0Var.W0().d()) == null) {
            return false;
        }
        i.b(d2, "type.constructor.declara…escriptor ?: return false");
        k c2 = d2.c();
        return (c2 instanceof y) && i.a(((y) c2).f(), g.f) && a.contains(d2.d());
    }
}
