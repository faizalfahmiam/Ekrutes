package u0.f.b.h.l;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import o0.b.a.a.a;
import u0.f.b.h.d;
import u0.f.b.h.f;
import u0.f.b.h.h;
import u0.f.b.h.l.b;

public class e {
    public u0.f.b.h.e a;
    public boolean b = true;
    public boolean c = true;
    public u0.f.b.h.e d;
    public ArrayList<o> e = new ArrayList<>();
    public b.AbstractC0224b f;
    public b.a g;
    public ArrayList<l> h;

    public e(u0.f.b.h.e eVar) {
        new ArrayList();
        this.f = null;
        this.g = new b.a();
        this.h = new ArrayList<>();
        this.a = eVar;
        this.d = eVar;
    }

    public final void a(f fVar, int i, int i2, f fVar2, ArrayList<l> arrayList, l lVar) {
        o oVar = fVar.d;
        if (oVar.c == null) {
            u0.f.b.h.e eVar = this.a;
            if (!(oVar == eVar.d || oVar == eVar.e)) {
                if (lVar == null) {
                    lVar = new l(oVar, i2);
                    arrayList.add(lVar);
                }
                oVar.c = lVar;
                lVar.b.add(oVar);
                for (d dVar : oVar.h.k) {
                    if (dVar instanceof f) {
                        a((f) dVar, i, 0, fVar2, arrayList, lVar);
                    }
                }
                for (d dVar2 : oVar.i.k) {
                    if (dVar2 instanceof f) {
                        a((f) dVar2, i, 1, fVar2, arrayList, lVar);
                    }
                }
                if (i == 1 && (oVar instanceof m)) {
                    for (d dVar3 : ((m) oVar).k.k) {
                        if (dVar3 instanceof f) {
                            a((f) dVar3, i, 2, fVar2, arrayList, lVar);
                        }
                    }
                }
                for (f fVar3 : oVar.h.l) {
                    a(fVar3, i, 0, fVar2, arrayList, lVar);
                }
                for (f fVar4 : oVar.i.l) {
                    a(fVar4, i, 1, fVar2, arrayList, lVar);
                }
                if (i == 1 && (oVar instanceof m)) {
                    for (f fVar5 : ((m) oVar).k.l) {
                        a(fVar5, i, 2, fVar2, arrayList, lVar);
                    }
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:103:0x01f0, code lost:
        if (r2[3].f != null) goto L_0x01f4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0069, code lost:
        if (r15.m == 0) goto L_0x005a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x013e, code lost:
        if (r6[1].f != null) goto L_0x0165;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(u0.f.b.h.e r20) {
        /*
        // Method dump skipped, instructions count: 709
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.f.b.h.l.e.b(u0.f.b.h.e):boolean");
    }

    public void c() {
        o oVar;
        ArrayList<o> arrayList = this.e;
        arrayList.clear();
        this.d.d.f();
        this.d.e.f();
        arrayList.add(this.d.d);
        arrayList.add(this.d.e);
        Iterator<d> it = this.d.l0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            d next = it.next();
            if (next instanceof f) {
                oVar = new i(next);
            } else {
                if (next.w()) {
                    if (next.b == null) {
                        next.b = new c(next, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.b);
                } else {
                    arrayList.add(next.d);
                }
                if (next.x()) {
                    if (next.c == null) {
                        next.c = new c(next, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.c);
                } else {
                    arrayList.add(next.e);
                }
                if (next instanceof h) {
                    oVar = new j(next);
                }
            }
            arrayList.add(oVar);
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<o> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next().f();
        }
        Iterator<o> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            o next2 = it3.next();
            if (next2.b != this.d) {
                next2.d();
            }
        }
        this.h.clear();
        l.c = 0;
        e(this.a.d, 0, this.h);
        e(this.a.e, 1, this.h);
        this.b = false;
    }

    public final int d(u0.f.b.h.e eVar, int i) {
        long j;
        long j2;
        e eVar2 = this;
        u0.f.b.h.e eVar3 = eVar;
        int size = eVar2.h.size();
        long j3 = 0;
        long j4 = 0;
        int i2 = 0;
        while (i2 < size) {
            l lVar = eVar2.h.get(i2);
            o oVar = lVar.a;
            if (oVar instanceof c) {
                if (((c) oVar).f != i) {
                    j3 = Math.max(j3, j4);
                    i2++;
                    j4 = 0;
                    eVar2 = this;
                    eVar3 = eVar;
                }
            } else if (i == 0) {
                if (!(oVar instanceof k)) {
                    j3 = Math.max(j3, j4);
                    i2++;
                    j4 = 0;
                    eVar2 = this;
                    eVar3 = eVar;
                }
            } else if (!(oVar instanceof m)) {
                j3 = Math.max(j3, j4);
                i2++;
                j4 = 0;
                eVar2 = this;
                eVar3 = eVar;
            }
            f fVar = (i == 0 ? eVar3.d : eVar3.e).h;
            f fVar2 = (i == 0 ? eVar3.d : eVar3.e).i;
            boolean contains = oVar.h.l.contains(fVar);
            boolean contains2 = lVar.a.i.l.contains(fVar2);
            long j5 = lVar.a.j();
            if (!contains || !contains2) {
                o oVar2 = lVar.a;
                if (contains) {
                    f fVar3 = oVar2.h;
                    j2 = lVar.b(fVar3, (long) fVar3.f);
                    j = ((long) lVar.a.h.f) + j5;
                } else if (contains2) {
                    f fVar4 = oVar2.i;
                    long a2 = lVar.a(fVar4, (long) fVar4.f);
                    j = ((long) (-lVar.a.i.f)) + j5;
                    j2 = -a2;
                } else {
                    j4 = (oVar2.j() + ((long) oVar2.h.f)) - ((long) lVar.a.i.f);
                    j3 = Math.max(j3, j4);
                    i2++;
                    j4 = 0;
                    eVar2 = this;
                    eVar3 = eVar;
                }
                j4 = Math.max(j2, j);
                j3 = Math.max(j3, j4);
                i2++;
                j4 = 0;
                eVar2 = this;
                eVar3 = eVar;
            } else {
                long b2 = lVar.b(lVar.a.h, j4);
                long a3 = lVar.a(lVar.a.i, j4);
                long j6 = b2 - j5;
                o oVar3 = lVar.a;
                int i3 = oVar3.i.f;
                if (j6 >= ((long) (-i3))) {
                    j6 += (long) i3;
                }
                long j7 = (long) oVar3.h.f;
                long j8 = ((-a3) - j5) - j7;
                if (j8 >= j7) {
                    j8 -= j7;
                }
                d dVar = oVar3.b;
                Objects.requireNonNull(dVar);
                float f2 = i == 0 ? dVar.Z : i == 1 ? dVar.a0 : -1.0f;
                float f3 = (float) (f2 > 0.0f ? (long) ((((float) j6) / (1.0f - f2)) + (((float) j8) / f2)) : 0);
                long a4 = ((long) ((f3 * f2) + 0.5f)) + j5 + ((long) a.a(1.0f, f2, f3, 0.5f));
                o oVar4 = lVar.a;
                j4 = (((long) oVar4.h.f) + a4) - ((long) oVar4.i.f);
                j3 = Math.max(j3, j4);
                i2++;
                j4 = 0;
                eVar2 = this;
                eVar3 = eVar;
            }
        }
        return (int) j3;
    }

    public final void e(o oVar, int i, ArrayList<l> arrayList) {
        for (d dVar : oVar.h.k) {
            if (dVar instanceof f) {
                a((f) dVar, i, 0, oVar.i, arrayList, null);
            } else if (dVar instanceof o) {
                a(((o) dVar).h, i, 0, oVar.i, arrayList, null);
            }
        }
        for (d dVar2 : oVar.i.k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i, 1, oVar.h, arrayList, null);
            } else if (dVar2 instanceof o) {
                a(((o) dVar2).i, i, 1, oVar.h, arrayList, null);
            }
        }
        if (i == 1) {
            for (d dVar3 : ((m) oVar).k.k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i, 2, null, arrayList, null);
                }
            }
        }
    }

    public final void f(d dVar, d.a aVar, int i, d.a aVar2, int i2) {
        b.a aVar3 = this.g;
        aVar3.a = aVar;
        aVar3.b = aVar2;
        aVar3.c = i;
        aVar3.d = i2;
        ((ConstraintLayout.b) this.f).b(dVar, aVar3);
        dVar.M(this.g.e);
        dVar.H(this.g.f);
        b.a aVar4 = this.g;
        dVar.y = aVar4.h;
        dVar.E(aVar4.g);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0071, code lost:
        if (r12 == r7) goto L_0x0073;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0076, code lost:
        r0.c(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0091, code lost:
        if (r10 == r7) goto L_0x0073;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void g() {
        /*
        // Method dump skipped, instructions count: 166
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.f.b.h.l.e.g():void");
    }
}
