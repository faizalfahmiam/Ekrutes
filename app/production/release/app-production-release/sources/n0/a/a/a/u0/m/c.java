package n0.a.a.a.u0.m;

import java.util.ArrayDeque;
import java.util.Set;
import m0.b.a.a.a;
import n0.a.a.a.u0.m.g;
import n0.a.a.a.u0.m.l1.b;
import n0.a.a.a.u0.m.n1.f;
import n0.a.a.a.u0.m.n1.g;
import n0.z.c.i;

public final class c {
    public static final boolean a(g gVar, g gVar2, g.a aVar) {
        g.a.c cVar = g.a.c.a;
        if (gVar2 != null) {
            if (!((gVar.L(gVar2) && !((b) gVar).f(gVar2)) || gVar.M(gVar2))) {
                gVar.K();
                ArrayDeque<n0.a.a.a.u0.m.n1.g> arrayDeque = gVar.c;
                if (arrayDeque != null) {
                    Set<n0.a.a.a.u0.m.n1.g> set = gVar.d;
                    if (set != null) {
                        arrayDeque.push(gVar2);
                        while (!arrayDeque.isEmpty()) {
                            if (set.size() <= 1000) {
                                n0.a.a.a.u0.m.n1.g pop = arrayDeque.pop();
                                i.b(pop, "current");
                                if (set.add(pop)) {
                                    b bVar = (b) gVar;
                                    g.a.c cVar2 = bVar.f(pop) ? cVar : aVar;
                                    if (!(!i.a(cVar2, cVar))) {
                                        cVar2 = null;
                                    }
                                    if (cVar2 != null) {
                                        for (f fVar : bVar.g0(bVar.d(pop))) {
                                            n0.a.a.a.u0.m.n1.g a = cVar2.a(gVar, fVar);
                                            if ((gVar.L(a) && !bVar.f(a)) || gVar.M(a)) {
                                                gVar.F();
                                            } else {
                                                arrayDeque.add(a);
                                            }
                                        }
                                        continue;
                                    } else {
                                        continue;
                                    }
                                }
                            } else {
                                StringBuilder y = a.y("Too many supertypes for type: ", gVar2, ". Supertypes = ");
                                y.append(n0.v.f.x(set, null, null, null, 0, null, null, 63));
                                throw new IllegalStateException(y.toString().toString());
                            }
                        }
                        gVar.F();
                        return false;
                    }
                    i.e();
                    throw null;
                }
                i.e();
                throw null;
            }
            return true;
        }
        i.f("type");
        throw null;
    }
}
