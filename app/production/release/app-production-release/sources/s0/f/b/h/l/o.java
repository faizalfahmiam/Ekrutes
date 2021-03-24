package s0.f.b.h.l;

import s0.f.b.h.c;
import s0.f.b.h.d;

public abstract class o implements d {
    public int a;
    public d b;
    public l c;
    public d.a d;
    public g e = new g(this);
    public int f = 0;
    public boolean g = false;
    public f h = new f(this);
    public f i = new f(this);
    public a j = a.NONE;

    public enum a {
        NONE,
        START,
        END,
        CENTER
    }

    public o(d dVar) {
        this.b = dVar;
    }

    @Override // s0.f.b.h.l.d
    public void a(d dVar) {
    }

    public final void b(f fVar, f fVar2, int i2) {
        fVar.l.add(fVar2);
        fVar.f = i2;
        fVar2.k.add(fVar);
    }

    public final void c(f fVar, f fVar2, int i2, g gVar) {
        fVar.l.add(fVar2);
        fVar.l.add(this.e);
        fVar.h = i2;
        fVar.i = gVar;
        fVar2.k.add(fVar);
        gVar.k.add(fVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i2, int i3) {
        int i4;
        if (i3 == 0) {
            d dVar = this.b;
            int i5 = dVar.p;
            i4 = Math.max(dVar.o, i2);
            if (i5 > 0) {
                i4 = Math.min(i5, i2);
            }
            if (i4 == i2) {
                return i2;
            }
        } else {
            d dVar2 = this.b;
            int i6 = dVar2.s;
            i4 = Math.max(dVar2.r, i2);
            if (i6 > 0) {
                i4 = Math.min(i6, i2);
            }
            if (i4 == i2) {
                return i2;
            }
        }
        return i4;
    }

    public final f h(c cVar) {
        o oVar;
        o oVar2;
        c cVar2 = cVar.f;
        if (cVar2 == null) {
            return null;
        }
        d dVar = cVar2.d;
        int ordinal = cVar2.e.ordinal();
        if (ordinal == 1) {
            oVar = dVar.d;
        } else if (ordinal != 2) {
            if (ordinal == 3) {
                oVar2 = dVar.d;
            } else if (ordinal == 4) {
                oVar2 = dVar.e;
            } else if (ordinal != 5) {
                return null;
            } else {
                return dVar.e.k;
            }
            return oVar2.i;
        } else {
            oVar = dVar.e;
        }
        return oVar.h;
    }

    public final f i(c cVar, int i2) {
        c cVar2 = cVar.f;
        if (cVar2 == null) {
            return null;
        }
        d dVar = cVar2.d;
        o oVar = i2 == 0 ? dVar.d : dVar.e;
        int ordinal = cVar2.e.ordinal();
        if (ordinal == 1 || ordinal == 2) {
            return oVar.h;
        }
        if (ordinal == 3 || ordinal == 4) {
            return oVar.i;
        }
        return null;
    }

    public long j() {
        g gVar = this.e;
        if (gVar.j) {
            return (long) gVar.g;
        }
        return 0;
    }

    public abstract boolean k();

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0059, code lost:
        if (r14.a == 3) goto L_0x00b5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void l(s0.f.b.h.c r18, s0.f.b.h.c r19, int r20) {
        /*
        // Method dump skipped, instructions count: 251
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.f.b.h.l.o.l(s0.f.b.h.c, s0.f.b.h.c, int):void");
    }
}
