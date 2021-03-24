package s0.f.b.h.l;

import m0.b.a.a.a;
import s0.f.b.h.d;
import s0.f.b.h.l.f;

public class m extends o {
    public f k;
    public g l = null;

    public m(d dVar) {
        super(dVar);
        f fVar = new f(this);
        this.k = fVar;
        this.h.e = f.a.TOP;
        this.i.e = f.a.BOTTOM;
        fVar.e = f.a.BASELINE;
        this.f = 1;
    }

    @Override // s0.f.b.h.l.d, s0.f.b.h.l.o
    public void a(d dVar) {
        int i;
        float f;
        float f2;
        float f3;
        d.a aVar = d.a.MATCH_CONSTRAINT;
        int ordinal = this.j.ordinal();
        if (ordinal == 1 || ordinal == 2 || ordinal != 3) {
            g gVar = this.e;
            if (gVar.c && !gVar.j && this.d == aVar) {
                d dVar2 = this.b;
                int i2 = dVar2.m;
                if (i2 == 2) {
                    d dVar3 = dVar2.P;
                    if (dVar3 != null) {
                        g gVar2 = dVar3.e.e;
                        if (gVar2.j) {
                            f2 = dVar2.t;
                            f3 = (float) gVar2.g;
                        }
                    }
                } else if (i2 == 3) {
                    g gVar3 = dVar2.d.e;
                    if (gVar3.j) {
                        int i3 = dVar2.T;
                        if (i3 != -1) {
                            if (i3 == 0) {
                                f3 = (float) gVar3.g;
                                f2 = dVar2.S;
                            } else if (i3 != 1) {
                                i = 0;
                                gVar.c(i);
                            }
                        }
                        f = ((float) gVar3.g) / dVar2.S;
                        i = (int) (f + 0.5f);
                        gVar.c(i);
                    }
                }
                f = f3 * f2;
                i = (int) (f + 0.5f);
                gVar.c(i);
            }
            f fVar = this.h;
            if (fVar.c) {
                f fVar2 = this.i;
                if (fVar2.c) {
                    if (!fVar.j || !fVar2.j || !this.e.j) {
                        if (!this.e.j && this.d == aVar) {
                            d dVar4 = this.b;
                            if (dVar4.l == 0 && !dVar4.x()) {
                                int i4 = this.h.l.get(0).g;
                                f fVar3 = this.h;
                                int i5 = i4 + fVar3.f;
                                int i6 = this.i.l.get(0).g + this.i.f;
                                fVar3.c(i5);
                                this.i.c(i6);
                                this.e.c(i6 - i5);
                                return;
                            }
                        }
                        if (!this.e.j && this.d == aVar && this.a == 1 && this.h.l.size() > 0 && this.i.l.size() > 0) {
                            int i7 = (this.i.l.get(0).g + this.i.f) - (this.h.l.get(0).g + this.h.f);
                            g gVar4 = this.e;
                            int i8 = gVar4.m;
                            if (i7 < i8) {
                                gVar4.c(i7);
                            } else {
                                gVar4.c(i8);
                            }
                        }
                        if (this.e.j && this.h.l.size() > 0 && this.i.l.size() > 0) {
                            f fVar4 = this.h.l.get(0);
                            f fVar5 = this.i.l.get(0);
                            int i9 = fVar4.g;
                            f fVar6 = this.h;
                            int i10 = fVar6.f + i9;
                            int i11 = fVar5.g;
                            int i12 = this.i.f + i11;
                            float f4 = this.b.a0;
                            if (fVar4 == fVar5) {
                                f4 = 0.5f;
                            } else {
                                i9 = i10;
                                i11 = i12;
                            }
                            fVar6.c((int) ((((float) ((i11 - i9) - this.e.g)) * f4) + ((float) i9) + 0.5f));
                            this.i.c(this.h.g + this.e.g);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        d dVar5 = this.b;
        l(dVar5.E, dVar5.G, 1);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:112:0x031c, code lost:
        if (r10.b.y != false) goto L_0x031e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x0378, code lost:
        if (r0.d == r2) goto L_0x0421;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x03b1, code lost:
        if (r10.b.y != false) goto L_0x031e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x041f, code lost:
        if (r0.d == r2) goto L_0x0421;
     */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x0445  */
    /* JADX WARNING: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    @Override // s0.f.b.h.l.o
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d() {
        /*
        // Method dump skipped, instructions count: 1098
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.f.b.h.l.m.d():void");
    }

    @Override // s0.f.b.h.l.o
    public void e() {
        f fVar = this.h;
        if (fVar.j) {
            this.b.V = fVar.g;
        }
    }

    @Override // s0.f.b.h.l.o
    public void f() {
        this.c = null;
        this.h.b();
        this.i.b();
        this.k.b();
        this.e.b();
        this.g = false;
    }

    @Override // s0.f.b.h.l.o
    public boolean k() {
        return this.d != d.a.MATCH_CONSTRAINT || this.b.m == 0;
    }

    public void m() {
        this.g = false;
        this.h.b();
        this.h.j = false;
        this.i.b();
        this.i.j = false;
        this.k.b();
        this.k.j = false;
        this.e.j = false;
    }

    public String toString() {
        StringBuilder s = a.s("VerticalRun ");
        s.append(this.b.d0);
        return s.toString();
    }
}
