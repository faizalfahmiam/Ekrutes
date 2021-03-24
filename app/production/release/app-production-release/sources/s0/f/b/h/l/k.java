package s0.f.b.h.l;

import java.util.List;
import m0.b.a.a.a;
import s0.f.b.h.c;
import s0.f.b.h.d;
import s0.f.b.h.g;
import s0.f.b.h.l.f;
import s0.f.b.h.l.o;

public class k extends o {
    public static int[] k = new int[2];

    public k(d dVar) {
        super(dVar);
        this.h.e = f.a.LEFT;
        this.i.e = f.a.RIGHT;
        this.f = 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0266, code lost:
        if (r7 != 1) goto L_0x02b6;
     */
    @Override // s0.f.b.h.l.d, s0.f.b.h.l.o
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(s0.f.b.h.l.d r18) {
        /*
        // Method dump skipped, instructions count: 976
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.f.b.h.l.k.a(s0.f.b.h.l.d):void");
    }

    @Override // s0.f.b.h.l.o
    public void d() {
        c cVar;
        f fVar;
        d dVar;
        d dVar2;
        List<d> list;
        f fVar2;
        int i;
        f fVar3;
        f fVar4;
        d dVar3;
        d dVar4;
        d.a aVar = d.a.MATCH_CONSTRAINT;
        d.a aVar2 = d.a.MATCH_PARENT;
        d.a aVar3 = d.a.FIXED;
        d dVar5 = this.b;
        if (dVar5.a) {
            this.e.c(dVar5.r());
        }
        if (!this.e.j) {
            d.a m = this.b.m();
            this.d = m;
            if (m != aVar) {
                if (m == aVar2 && (((dVar4 = this.b.P) != null && dVar4.m() == aVar3) || dVar4.m() == aVar2)) {
                    int r = (dVar4.r() - this.b.D.d()) - this.b.F.d();
                    b(this.h, dVar4.d.h, this.b.D.d());
                    b(this.i, dVar4.d.i, -this.b.F.d());
                    this.e.c(r);
                    return;
                } else if (this.d == aVar3) {
                    this.e.c(this.b.r());
                }
            }
        } else if (this.d == aVar2 && (((dVar3 = this.b.P) != null && dVar3.m() == aVar3) || dVar3.m() == aVar2)) {
            b(this.h, dVar3.d.h, this.b.D.d());
            b(this.i, dVar3.d.i, -this.b.F.d());
            return;
        }
        g gVar = this.e;
        if (gVar.j) {
            d dVar6 = this.b;
            if (dVar6.a) {
                c[] cVarArr = dVar6.L;
                if (cVarArr[0].f == null || cVarArr[1].f == null) {
                    if (cVarArr[0].f != null) {
                        f h = h(cVarArr[0]);
                        if (h != null) {
                            f fVar5 = this.h;
                            int d = this.b.L[0].d();
                            fVar5.l.add(h);
                            fVar5.f = d;
                            h.k.add(fVar5);
                        } else {
                            return;
                        }
                    } else if (cVarArr[1].f != null) {
                        f h2 = h(cVarArr[1]);
                        if (h2 != null) {
                            f fVar6 = this.i;
                            fVar6.l.add(h2);
                            fVar6.f = -this.b.L[1].d();
                            h2.k.add(fVar6);
                            fVar4 = this.h;
                            fVar3 = this.i;
                            i = -this.e.g;
                            b(fVar4, fVar3, i);
                            return;
                        }
                        return;
                    } else if (!(dVar6 instanceof g) && dVar6.P != null && dVar6.i(c.a.CENTER).f == null) {
                        d dVar7 = this.b;
                        b(this.h, dVar7.P.d.h, dVar7.s());
                    } else {
                        return;
                    }
                    fVar4 = this.i;
                    fVar3 = this.h;
                    i = this.e.g;
                    b(fVar4, fVar3, i);
                    return;
                } else if (dVar6.w()) {
                    this.h.f = this.b.L[0].d();
                    fVar = this.i;
                    cVar = this.b.L[1];
                    fVar.f = -cVar.d();
                } else {
                    f h3 = h(this.b.L[0]);
                    if (h3 != null) {
                        f fVar7 = this.h;
                        int d2 = this.b.L[0].d();
                        fVar7.l.add(h3);
                        fVar7.f = d2;
                        h3.k.add(fVar7);
                    }
                    f h4 = h(this.b.L[1]);
                    if (h4 != null) {
                        f fVar8 = this.i;
                        fVar8.l.add(h4);
                        fVar8.f = -this.b.L[1].d();
                        h4.k.add(fVar8);
                    }
                    this.h.b = true;
                    this.i.b = true;
                    return;
                }
            }
        }
        if (this.d == aVar) {
            d dVar8 = this.b;
            int i2 = dVar8.l;
            if (i2 == 2) {
                d dVar9 = dVar8.P;
                if (dVar9 != null) {
                    g gVar2 = dVar9.e.e;
                    gVar.l.add(gVar2);
                    gVar2.k.add(this.e);
                    g gVar3 = this.e;
                    gVar3.b = true;
                    gVar3.k.add(this.h);
                    list = this.e.k;
                    dVar2 = this.i;
                }
            } else if (i2 == 3) {
                if (dVar8.m == 3) {
                    this.h.a = this;
                    this.i.a = this;
                    m mVar = dVar8.e;
                    mVar.h.a = this;
                    mVar.i.a = this;
                    gVar.a = this;
                    if (dVar8.x()) {
                        this.e.l.add(this.b.e.e);
                        this.b.e.e.k.add(this.e);
                        m mVar2 = this.b.e;
                        mVar2.e.a = this;
                        this.e.l.add(mVar2.h);
                        this.e.l.add(this.b.e.i);
                        this.b.e.h.k.add(this.e);
                        list = this.b.e.i.k;
                        dVar2 = this.e;
                    } else if (this.b.w()) {
                        this.b.e.e.l.add(this.e);
                        list = this.e.k;
                        dVar2 = this.b.e.e;
                    } else {
                        fVar2 = this.b.e.e;
                    }
                } else {
                    g gVar4 = dVar8.e.e;
                    gVar.l.add(gVar4);
                    gVar4.k.add(this.e);
                    this.b.e.h.k.add(this.e);
                    this.b.e.i.k.add(this.e);
                    g gVar5 = this.e;
                    gVar5.b = true;
                    gVar5.k.add(this.h);
                    this.e.k.add(this.i);
                    this.h.l.add(this.e);
                    fVar2 = this.i;
                }
                list = fVar2.l;
                dVar2 = this.e;
            }
            list.add(dVar2);
        }
        d dVar10 = this.b;
        c[] cVarArr2 = dVar10.L;
        if (cVarArr2[0].f == null || cVarArr2[1].f == null) {
            if (cVarArr2[0].f != null) {
                f h5 = h(cVarArr2[0]);
                if (h5 != null) {
                    f fVar9 = this.h;
                    int d3 = this.b.L[0].d();
                    fVar9.l.add(h5);
                    fVar9.f = d3;
                    h5.k.add(fVar9);
                } else {
                    return;
                }
            } else if (cVarArr2[1].f != null) {
                f h6 = h(cVarArr2[1]);
                if (h6 != null) {
                    f fVar10 = this.i;
                    fVar10.l.add(h6);
                    fVar10.f = -this.b.L[1].d();
                    h6.k.add(fVar10);
                    c(this.h, this.i, -1, this.e);
                    return;
                }
                return;
            } else if (!(dVar10 instanceof g) && (dVar = dVar10.P) != null) {
                b(this.h, dVar.d.h, dVar10.s());
            } else {
                return;
            }
            c(this.i, this.h, 1, this.e);
        } else if (dVar10.w()) {
            this.h.f = this.b.L[0].d();
            fVar = this.i;
            cVar = this.b.L[1];
            fVar.f = -cVar.d();
        } else {
            f h7 = h(this.b.L[0]);
            f h8 = h(this.b.L[1]);
            h7.k.add(this);
            if (h7.j) {
                a(this);
            }
            h8.k.add(this);
            if (h8.j) {
                a(this);
            }
            this.j = o.a.CENTER;
        }
    }

    @Override // s0.f.b.h.l.o
    public void e() {
        f fVar = this.h;
        if (fVar.j) {
            this.b.U = fVar.g;
        }
    }

    @Override // s0.f.b.h.l.o
    public void f() {
        this.c = null;
        this.h.b();
        this.i.b();
        this.e.b();
        this.g = false;
    }

    @Override // s0.f.b.h.l.o
    public boolean k() {
        return this.d != d.a.MATCH_CONSTRAINT || this.b.l == 0;
    }

    public final void m(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 == -1) {
            int i8 = (int) ((((float) i7) * f) + 0.5f);
            int i9 = (int) ((((float) i6) / f) + 0.5f);
            if (i8 <= i6 && i7 <= i7) {
                iArr[0] = i8;
                iArr[1] = i7;
            } else if (i6 <= i6 && i9 <= i7) {
                iArr[0] = i6;
                iArr[1] = i9;
            }
        } else if (i5 == 0) {
            iArr[0] = (int) ((((float) i7) * f) + 0.5f);
            iArr[1] = i7;
        } else if (i5 == 1) {
            iArr[0] = i6;
            iArr[1] = (int) ((((float) i6) * f) + 0.5f);
        }
    }

    public void n() {
        this.g = false;
        this.h.b();
        this.h.j = false;
        this.i.b();
        this.i.j = false;
        this.e.j = false;
    }

    public String toString() {
        StringBuilder s = a.s("HorizontalRun ");
        s.append(this.b.d0);
        return s.toString();
    }
}
