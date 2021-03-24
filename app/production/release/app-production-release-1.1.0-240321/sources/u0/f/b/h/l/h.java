package u0.f.b.h.l;

import java.util.HashSet;
import java.util.Iterator;
import u0.f.b.h.c;
import u0.f.b.h.d;
import u0.f.b.h.e;
import u0.f.b.h.f;
import u0.f.b.h.l.b;

public class h {
    public static b.a a = new b.a();

    public static boolean a(d dVar) {
        d.a aVar = d.a.MATCH_CONSTRAINT;
        d.a aVar2 = d.a.WRAP_CONTENT;
        d.a aVar3 = d.a.FIXED;
        d.a m = dVar.m();
        d.a q = dVar.q();
        d dVar2 = dVar.P;
        e eVar = dVar2 != null ? (e) dVar2 : null;
        if (eVar != null) {
            eVar.m();
        }
        if (eVar != null) {
            eVar.q();
        }
        boolean z = m == aVar3 || m == aVar2 || (m == aVar && dVar.l == 0 && dVar.S == 0.0f && dVar.u(0)) || dVar.z();
        boolean z2 = q == aVar3 || q == aVar2 || (q == aVar && dVar.m == 0 && dVar.S == 0.0f && dVar.u(1)) || dVar.A();
        if (dVar.S <= 0.0f || (!z && !z2)) {
            return z && z2;
        }
        return true;
    }

    public static void b(d dVar, b.AbstractC0224b bVar, boolean z) {
        HashSet<c> hashSet;
        c cVar;
        c cVar2;
        c cVar3;
        c cVar4;
        c cVar5;
        d.a aVar = d.a.MATCH_CONSTRAINT;
        if (!(dVar instanceof e) && dVar.y() && a(dVar)) {
            e.X(dVar, bVar, new b.a(), 0);
        }
        c i = dVar.i(c.a.LEFT);
        c i2 = dVar.i(c.a.RIGHT);
        int c = i.c();
        int c2 = i2.c();
        HashSet<c> hashSet2 = i.a;
        if (hashSet2 != null && i.c) {
            Iterator<c> it = hashSet2.iterator();
            while (it.hasNext()) {
                c next = it.next();
                d dVar2 = next.d;
                boolean a2 = a(dVar2);
                if (dVar2.y() && a2) {
                    e.X(dVar2, bVar, new b.a(), 0);
                }
                if (dVar2.m() != aVar || a2) {
                    if (!dVar2.y()) {
                        c cVar6 = dVar2.D;
                        if (next == cVar6 && dVar2.F.f == null) {
                            int d = cVar6.d() + c;
                            dVar2.F(d, dVar2.r() + d);
                        } else {
                            c cVar7 = dVar2.F;
                            if (next == cVar7 && cVar6.f == null) {
                                int d2 = c - cVar7.d();
                                dVar2.F(d2 - dVar2.r(), d2);
                            } else if (next == cVar6 && (cVar3 = cVar7.f) != null && cVar3.c && !dVar2.w()) {
                                c(bVar, dVar2, z);
                            }
                        }
                        b(dVar2, bVar, z);
                    }
                } else if (dVar2.m() == aVar && dVar2.p >= 0 && dVar2.o >= 0) {
                    if ((dVar2.c0 == 8 || (dVar2.l == 0 && dVar2.S == 0.0f)) && !dVar2.w() && !dVar2.A) {
                        c cVar8 = dVar2.D;
                        if (((next == cVar8 && (cVar5 = dVar2.F.f) != null && cVar5.c) || (next == dVar2.F && (cVar4 = cVar8.f) != null && cVar4.c)) && !dVar2.w()) {
                            d(dVar, bVar, dVar2, z);
                        }
                    }
                }
            }
        }
        if (!(dVar instanceof f) && (hashSet = i2.a) != null && i2.c) {
            Iterator<c> it2 = hashSet.iterator();
            while (it2.hasNext()) {
                c next2 = it2.next();
                d dVar3 = next2.d;
                boolean a3 = a(dVar3);
                if (dVar3.y() && a3) {
                    e.X(dVar3, bVar, new b.a(), 0);
                }
                c cVar9 = dVar3.D;
                boolean z2 = (next2 == cVar9 && (cVar2 = dVar3.F.f) != null && cVar2.c) || (next2 == dVar3.F && (cVar = cVar9.f) != null && cVar.c);
                if (dVar3.m() != aVar || a3) {
                    if (!dVar3.y()) {
                        c cVar10 = dVar3.D;
                        if (next2 == cVar10 && dVar3.F.f == null) {
                            int d3 = cVar10.d() + c2;
                            dVar3.F(d3, dVar3.r() + d3);
                        } else {
                            c cVar11 = dVar3.F;
                            if (next2 == cVar11 && cVar10.f == null) {
                                int d4 = c2 - cVar11.d();
                                dVar3.F(d4 - dVar3.r(), d4);
                            } else if (z2 && !dVar3.w()) {
                                c(bVar, dVar3, z);
                            }
                        }
                        b(dVar3, bVar, z);
                    }
                } else if (dVar3.m() == aVar && dVar3.p >= 0 && dVar3.o >= 0) {
                    if ((dVar3.c0 == 8 || (dVar3.l == 0 && dVar3.S == 0.0f)) && !dVar3.w() && !dVar3.A && z2 && !dVar3.w()) {
                        d(dVar, bVar, dVar3, z);
                    }
                }
            }
        }
    }

    public static void c(b.AbstractC0224b bVar, d dVar, boolean z) {
        float f = dVar.Z;
        int c = dVar.D.f.c();
        int c2 = dVar.F.f.c();
        int d = dVar.D.d() + c;
        int d2 = c2 - dVar.F.d();
        if (c == c2) {
            f = 0.5f;
        } else {
            c = d;
            c2 = d2;
        }
        int r = dVar.r();
        int i = (c2 - c) - r;
        if (c > c2) {
            i = (c - c2) - r;
        }
        int i2 = ((int) ((f * ((float) i)) + 0.5f)) + c;
        int i3 = i2 + r;
        if (c > c2) {
            i3 = i2 - r;
        }
        dVar.F(i2, i3);
        b(dVar, bVar, z);
    }

    public static void d(d dVar, b.AbstractC0224b bVar, d dVar2, boolean z) {
        float f = dVar2.Z;
        int d = dVar2.D.d() + dVar2.D.f.c();
        int c = dVar2.F.f.c() - dVar2.F.d();
        if (c >= d) {
            int r = dVar2.r();
            if (dVar2.c0 != 8) {
                int i = dVar2.l;
                if (i == 2) {
                    if (!(dVar instanceof e)) {
                        dVar = dVar.P;
                    }
                    r = (int) (dVar2.Z * 0.5f * ((float) dVar.r()));
                } else if (i == 0) {
                    r = c - d;
                }
                r = Math.max(dVar2.o, r);
                int i2 = dVar2.p;
                if (i2 > 0) {
                    r = Math.min(i2, r);
                }
            }
            int i3 = d + ((int) ((f * ((float) ((c - d) - r))) + 0.5f));
            dVar2.F(i3, r + i3);
            b(dVar2, bVar, z);
        }
    }

    public static void e(b.AbstractC0224b bVar, d dVar) {
        float f = dVar.a0;
        int c = dVar.E.f.c();
        int c2 = dVar.G.f.c();
        int d = dVar.E.d() + c;
        int d2 = c2 - dVar.G.d();
        if (c == c2) {
            f = 0.5f;
        } else {
            c = d;
            c2 = d2;
        }
        int l = dVar.l();
        int i = (c2 - c) - l;
        if (c > c2) {
            i = (c - c2) - l;
        }
        int i2 = (int) ((f * ((float) i)) + 0.5f);
        int i3 = c + i2;
        int i4 = i3 + l;
        if (c > c2) {
            i3 = c - i2;
            i4 = i3 - l;
        }
        dVar.G(i3, i4);
        g(dVar, bVar);
    }

    public static void f(d dVar, b.AbstractC0224b bVar, d dVar2) {
        float f = dVar2.a0;
        int d = dVar2.E.d() + dVar2.E.f.c();
        int c = dVar2.G.f.c() - dVar2.G.d();
        if (c >= d) {
            int l = dVar2.l();
            if (dVar2.c0 != 8) {
                int i = dVar2.m;
                if (i == 2) {
                    if (!(dVar instanceof e)) {
                        dVar = dVar.P;
                    }
                    l = (int) (f * 0.5f * ((float) dVar.l()));
                } else if (i == 0) {
                    l = c - d;
                }
                l = Math.max(dVar2.r, l);
                int i2 = dVar2.s;
                if (i2 > 0) {
                    l = Math.min(i2, l);
                }
            }
            int i3 = d + ((int) ((f * ((float) ((c - d) - l))) + 0.5f));
            dVar2.G(i3, l + i3);
            g(dVar2, bVar);
        }
    }

    public static void g(d dVar, b.AbstractC0224b bVar) {
        c cVar;
        c cVar2;
        c cVar3;
        c cVar4;
        c cVar5;
        d.a aVar = d.a.MATCH_CONSTRAINT;
        if (!(dVar instanceof e) && dVar.y() && a(dVar)) {
            e.X(dVar, bVar, new b.a(), 0);
        }
        c i = dVar.i(c.a.TOP);
        c i2 = dVar.i(c.a.BOTTOM);
        int c = i.c();
        int c2 = i2.c();
        HashSet<c> hashSet = i.a;
        if (hashSet != null && i.c) {
            Iterator<c> it = hashSet.iterator();
            while (it.hasNext()) {
                c next = it.next();
                d dVar2 = next.d;
                boolean a2 = a(dVar2);
                if (dVar2.y() && a2) {
                    e.X(dVar2, bVar, new b.a(), 0);
                }
                if (dVar2.q() != aVar || a2) {
                    if (!dVar2.y()) {
                        c cVar6 = dVar2.E;
                        if (next == cVar6 && dVar2.G.f == null) {
                            int d = cVar6.d() + c;
                            dVar2.G(d, dVar2.l() + d);
                        } else {
                            c cVar7 = dVar2.G;
                            if (next == cVar7 && cVar7.f == null) {
                                int d2 = c - cVar7.d();
                                dVar2.G(d2 - dVar2.l(), d2);
                            } else if (next == cVar6 && (cVar3 = cVar7.f) != null && cVar3.c) {
                                e(bVar, dVar2);
                            }
                        }
                        g(dVar2, bVar);
                    }
                } else if (dVar2.q() == aVar && dVar2.s >= 0 && dVar2.r >= 0) {
                    if ((dVar2.c0 == 8 || (dVar2.m == 0 && dVar2.S == 0.0f)) && !dVar2.x() && !dVar2.A) {
                        c cVar8 = dVar2.E;
                        if (((next == cVar8 && (cVar5 = dVar2.G.f) != null && cVar5.c) || (next == dVar2.G && (cVar4 = cVar8.f) != null && cVar4.c)) && !dVar2.x()) {
                            f(dVar, bVar, dVar2);
                        }
                    }
                }
            }
        }
        if (!(dVar instanceof f)) {
            HashSet<c> hashSet2 = i2.a;
            if (hashSet2 != null && i2.c) {
                Iterator<c> it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    c next2 = it2.next();
                    d dVar3 = next2.d;
                    boolean a3 = a(dVar3);
                    if (dVar3.y() && a3) {
                        e.X(dVar3, bVar, new b.a(), 0);
                    }
                    c cVar9 = dVar3.E;
                    boolean z = (next2 == cVar9 && (cVar2 = dVar3.G.f) != null && cVar2.c) || (next2 == dVar3.G && (cVar = cVar9.f) != null && cVar.c);
                    if (dVar3.q() != aVar || a3) {
                        if (!dVar3.y()) {
                            c cVar10 = dVar3.E;
                            if (next2 == cVar10 && dVar3.G.f == null) {
                                int d3 = cVar10.d() + c2;
                                dVar3.G(d3, dVar3.l() + d3);
                            } else {
                                c cVar11 = dVar3.G;
                                if (next2 == cVar11 && cVar10.f == null) {
                                    int d4 = c2 - cVar11.d();
                                    dVar3.G(d4 - dVar3.l(), d4);
                                } else if (z && !dVar3.x()) {
                                    e(bVar, dVar3);
                                }
                            }
                            g(dVar3, bVar);
                        }
                    } else if (dVar3.q() == aVar && dVar3.s >= 0 && dVar3.r >= 0) {
                        if ((dVar3.c0 == 8 || (dVar3.m == 0 && dVar3.S == 0.0f)) && !dVar3.x() && !dVar3.A && z && !dVar3.x()) {
                            f(dVar, bVar, dVar3);
                        }
                    }
                }
            }
            c i3 = dVar.i(c.a.BASELINE);
            if (i3.a != null && i3.c) {
                int c3 = i3.c();
                Iterator<c> it3 = i3.a.iterator();
                while (it3.hasNext()) {
                    c next3 = it3.next();
                    d dVar4 = next3.d;
                    boolean a4 = a(dVar4);
                    if (dVar4.y() && a4) {
                        e.X(dVar4, bVar, new b.a(), 0);
                    }
                    if ((dVar4.q() != aVar || a4) && !dVar4.y() && next3 == dVar4.H) {
                        if (dVar4.y) {
                            int i4 = c3 - dVar4.W;
                            int i5 = dVar4.R + i4;
                            dVar4.V = i4;
                            dVar4.E.j(i4);
                            dVar4.G.j(i5);
                            c cVar12 = dVar4.H;
                            cVar12.b = c3;
                            cVar12.c = true;
                            dVar4.i = true;
                        }
                        g(dVar4, bVar);
                    }
                }
            }
        }
    }
}
