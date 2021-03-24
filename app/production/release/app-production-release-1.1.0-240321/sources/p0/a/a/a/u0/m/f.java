package p0.a.a.a.u0.m;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import o0.k.a.a;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.h;
import p0.a.a.a.u0.m.g;
import p0.a.a.a.u0.m.n1.b;
import p0.a.a.a.u0.m.n1.g;
import p0.a.a.a.u0.m.n1.j;
import p0.a.a.a.u0.m.n1.n;
import p0.v.l;
import p0.z.c.i;

public final class f {
    public static final List<g> a(g gVar, g gVar2, j jVar) {
        g.a aVar;
        g.a.c cVar = g.a.c.a;
        b bVar = b.f;
        l lVar = l.f;
        List<p0.a.a.a.u0.m.n1.g> G = gVar.G(gVar2, jVar);
        if (G != null) {
            return G;
        }
        p0.a.a.a.u0.m.l1.b bVar2 = (p0.a.a.a.u0.m.l1.b) gVar;
        if (!bVar2.X(jVar) && gVar.L(gVar2)) {
            return lVar;
        }
        if (jVar instanceof v0) {
            h d = ((v0) jVar).d();
            if (!(d instanceof e)) {
                d = null;
            }
            e eVar = (e) d;
            boolean z = false;
            if (!(eVar == null || !a.B1(eVar) || eVar.o() == p0.a.a.a.u0.b.f.ENUM_ENTRY || eVar.o() == p0.a.a.a.u0.b.f.ANNOTATION_CLASS)) {
                z = true;
            }
            if (!z) {
                p0.a.a.a.u0.o.l lVar2 = new p0.a.a.a.u0.o.l();
                gVar.K();
                ArrayDeque<p0.a.a.a.u0.m.n1.g> arrayDeque = gVar.c;
                if (arrayDeque != null) {
                    Set<p0.a.a.a.u0.m.n1.g> set = gVar.d;
                    if (set != null) {
                        arrayDeque.push(gVar2);
                        while (!arrayDeque.isEmpty()) {
                            if (set.size() <= 1000) {
                                p0.a.a.a.u0.m.n1.g pop = arrayDeque.pop();
                                i.b(pop, "current");
                                if (set.add(pop)) {
                                    p0.a.a.a.u0.m.n1.g U = bVar2.U(pop, bVar);
                                    if (U == null) {
                                        U = pop;
                                    }
                                    if (gVar.E(bVar2.d(U), jVar)) {
                                        lVar2.add(U);
                                        aVar = cVar;
                                    } else {
                                        aVar = bVar2.c(U) == 0 ? g.a.b.a : gVar.S(U);
                                    }
                                    if (!(!i.a(aVar, cVar))) {
                                        aVar = null;
                                    }
                                    if (aVar != null) {
                                        for (p0.a.a.a.u0.m.n1.f fVar : bVar2.g0(bVar2.d(pop))) {
                                            arrayDeque.add(aVar.a(gVar, fVar));
                                        }
                                    }
                                }
                            } else {
                                StringBuilder y = o0.b.a.a.a.y("Too many supertypes for type: ", gVar2, ". Supertypes = ");
                                y.append(p0.v.f.x(set, null, null, null, 0, null, null, 63));
                                throw new IllegalStateException(y.toString().toString());
                            }
                        }
                        gVar.F();
                        return lVar2;
                    }
                    i.e();
                    throw null;
                }
                i.e();
                throw null;
            } else if (!gVar.E(bVar2.d(gVar2), jVar)) {
                return lVar;
            } else {
                p0.a.a.a.u0.m.n1.g U2 = bVar2.U(gVar2, bVar);
                if (U2 == null) {
                    U2 = gVar2;
                }
                return a.c2(U2);
            }
        } else {
            throw new IllegalArgumentException(o0.b.a.a.a.o(jVar, o0.b.a.a.a.z("ClassicTypeSystemContext couldn't handle: ", jVar, ", ")).toString());
        }
    }

    public static final List<p0.a.a.a.u0.m.n1.g> b(g gVar, p0.a.a.a.u0.m.n1.g gVar2, j jVar) {
        List<p0.a.a.a.u0.m.n1.g> a = a(gVar, gVar2, jVar);
        if (a.size() < 2) {
            return a;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = a.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            p0.a.a.a.u0.m.l1.b bVar = (p0.a.a.a.u0.m.l1.b) gVar;
            p0.a.a.a.u0.m.n1.h T = bVar.T(next);
            int f0 = bVar.f0(T);
            int i = 0;
            while (true) {
                if (i >= f0) {
                    break;
                }
                if (!(bVar.v(bVar.y(bVar.H(T, i))) == null)) {
                    z = false;
                    break;
                }
                i++;
            }
            if (z) {
                arrayList.add(next);
            }
        }
        return arrayList.isEmpty() ^ true ? arrayList : a;
    }

    public static final boolean c(g gVar, p0.a.a.a.u0.m.n1.f fVar, p0.a.a.a.u0.m.n1.f fVar2) {
        if (fVar == null) {
            i.f("a");
            throw null;
        } else if (fVar2 == null) {
            i.f("b");
            throw null;
        } else if (fVar == fVar2) {
            return true;
        } else {
            if (d(gVar, fVar) && d(gVar, fVar2)) {
                p0.a.a.a.u0.m.n1.f R = gVar.R(fVar);
                p0.a.a.a.u0.m.n1.f R2 = gVar.R(fVar2);
                p0.a.a.a.u0.m.n1.g n = gVar.n(R);
                if (!gVar.E(gVar.o(R), gVar.o(R2))) {
                    return false;
                }
                p0.a.a.a.u0.m.l1.b bVar = (p0.a.a.a.u0.m.l1.b) gVar;
                if (bVar.c(n) == 0) {
                    return gVar.J(R) || gVar.J(R2) || bVar.f(n) == bVar.f(gVar.n(R2));
                }
            }
            return f(gVar, fVar, fVar2) && f(gVar, fVar2, fVar);
        }
    }

    public static final boolean d(g gVar, p0.a.a.a.u0.m.n1.f fVar) {
        j o = gVar.o(fVar);
        if (o == null) {
            i.f("$this$isDenotable");
            throw null;
        } else if (o instanceof v0) {
            if (((v0) o).b() && !gVar.N(fVar) && !gVar.M(fVar)) {
                p0.a.a.a.u0.m.l1.b bVar = (p0.a.a.a.u0.m.l1.b) gVar;
                if (i.a(bVar.d(gVar.n(fVar)), bVar.d(gVar.e(fVar)))) {
                    return true;
                }
            }
            return false;
        } else {
            throw new IllegalArgumentException(o0.b.a.a.a.o(o, o0.b.a.a.a.z("ClassicTypeSystemContext couldn't handle: ", o, ", ")).toString());
        }
    }

    public static final boolean e(g gVar, p0.a.a.a.u0.m.n1.h hVar, p0.a.a.a.u0.m.n1.g gVar2) {
        boolean z;
        p0.a.a.a.u0.m.l1.b bVar = (p0.a.a.a.u0.m.l1.b) gVar;
        j d = bVar.d(gVar2);
        int e0 = bVar.e0(d);
        for (int i = 0; i < e0; i++) {
            p0.a.a.a.u0.m.n1.i m = bVar.m(gVar2, i);
            if (!bVar.u(m)) {
                p0.a.a.a.u0.m.n1.f y = bVar.y(m);
                p0.a.a.a.u0.m.n1.i H = gVar.H(hVar, i);
                bVar.p(H);
                n nVar = n.INV;
                p0.a.a.a.u0.m.n1.f y2 = bVar.y(H);
                n W = bVar.W(bVar.V(d, i));
                n p = bVar.p(m);
                if (W == nVar) {
                    W = p;
                } else if (!(p == nVar || W == p)) {
                    W = null;
                }
                if (W == null) {
                    return gVar.O();
                }
                int i2 = gVar.a;
                if (i2 <= 100) {
                    gVar.a = i2 + 1;
                    int ordinal = W.ordinal();
                    if (ordinal == 0) {
                        z = f(gVar, y, y2);
                    } else if (ordinal == 1) {
                        z = f(gVar, y2, y);
                    } else if (ordinal == 2) {
                        z = c(gVar, y2, y);
                    } else {
                        throw new p0.j();
                    }
                    gVar.a--;
                    if (!z) {
                        return false;
                    }
                } else {
                    throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + y2).toString());
                }
            }
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:126:0x0233  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x027b  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x0284  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00e0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean f(p0.a.a.a.u0.m.g r25, p0.a.a.a.u0.m.n1.f r26, p0.a.a.a.u0.m.n1.f r27) {
        /*
        // Method dump skipped, instructions count: 1633
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.m.f.f(p0.a.a.a.u0.m.g, p0.a.a.a.u0.m.n1.f, p0.a.a.a.u0.m.n1.f):boolean");
    }
}
