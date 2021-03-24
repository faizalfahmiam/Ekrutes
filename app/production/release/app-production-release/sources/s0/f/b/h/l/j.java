package s0.f.b.h.l;

import s0.f.b.h.a;
import s0.f.b.h.d;
import s0.f.b.h.l.f;

public class j extends o {
    public j(d dVar) {
        super(dVar);
    }

    @Override // s0.f.b.h.l.d, s0.f.b.h.l.o
    public void a(d dVar) {
        a aVar = (a) this.b;
        int i = aVar.f59n0;
        int i2 = 0;
        int i3 = -1;
        for (f fVar : this.h.l) {
            int i4 = fVar.g;
            if (i3 == -1 || i4 < i3) {
                i3 = i4;
            }
            if (i2 < i4) {
                i2 = i4;
            }
        }
        if (i == 0 || i == 2) {
            this.h.c(i3 + aVar.p0);
        } else {
            this.h.c(i2 + aVar.p0);
        }
    }

    @Override // s0.f.b.h.l.o
    public void d() {
        o oVar;
        d dVar = this.b;
        if (dVar instanceof a) {
            f fVar = this.h;
            fVar.b = true;
            a aVar = (a) dVar;
            int i = aVar.f59n0;
            boolean z = aVar.o0;
            int i2 = 0;
            if (i == 0) {
                fVar.e = f.a.LEFT;
                while (i2 < aVar.f76m0) {
                    d dVar2 = aVar.l0[i2];
                    if (z || dVar2.c0 != 8) {
                        f fVar2 = dVar2.d.h;
                        fVar2.k.add(this.h);
                        this.h.l.add(fVar2);
                    }
                    i2++;
                }
            } else if (i != 1) {
                if (i == 2) {
                    fVar.e = f.a.TOP;
                    while (i2 < aVar.f76m0) {
                        d dVar3 = aVar.l0[i2];
                        if (z || dVar3.c0 != 8) {
                            f fVar3 = dVar3.e.h;
                            fVar3.k.add(this.h);
                            this.h.l.add(fVar3);
                        }
                        i2++;
                    }
                } else if (i == 3) {
                    fVar.e = f.a.BOTTOM;
                    while (i2 < aVar.f76m0) {
                        d dVar4 = aVar.l0[i2];
                        if (z || dVar4.c0 != 8) {
                            f fVar4 = dVar4.e.i;
                            fVar4.k.add(this.h);
                            this.h.l.add(fVar4);
                        }
                        i2++;
                    }
                } else {
                    return;
                }
                m(this.b.e.h);
                oVar = this.b.e;
                m(oVar.i);
            } else {
                fVar.e = f.a.RIGHT;
                while (i2 < aVar.f76m0) {
                    d dVar5 = aVar.l0[i2];
                    if (z || dVar5.c0 != 8) {
                        f fVar5 = dVar5.d.i;
                        fVar5.k.add(this.h);
                        this.h.l.add(fVar5);
                    }
                    i2++;
                }
            }
            m(this.b.d.h);
            oVar = this.b.d;
            m(oVar.i);
        }
    }

    @Override // s0.f.b.h.l.o
    public void e() {
        d dVar = this.b;
        if (dVar instanceof a) {
            int i = ((a) dVar).f59n0;
            if (i == 0 || i == 1) {
                dVar.U = this.h.g;
            } else {
                dVar.V = this.h.g;
            }
        }
    }

    @Override // s0.f.b.h.l.o
    public void f() {
        this.c = null;
        this.h.b();
    }

    @Override // s0.f.b.h.l.o
    public boolean k() {
        return false;
    }

    public final void m(f fVar) {
        this.h.k.add(fVar);
        fVar.l.add(this.h);
    }
}
