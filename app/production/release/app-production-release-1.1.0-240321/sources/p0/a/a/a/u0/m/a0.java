package p0.a.a.a.u0.m;

import p0.a.a.a.u0.b.h;
import p0.a.a.a.u0.b.r0;
import p0.z.c.i;

public final class a0 extends b1 {
    public final r0[] b;
    public final y0[] c;
    public final boolean d;

    public a0(r0[] r0VarArr, y0[] y0VarArr, boolean z) {
        if (r0VarArr == null) {
            i.f("parameters");
            throw null;
        } else if (y0VarArr != null) {
            this.b = r0VarArr;
            this.c = y0VarArr;
            this.d = z;
            int length = r0VarArr.length;
            int length2 = y0VarArr.length;
        } else {
            i.f("arguments");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.m.b1
    public boolean b() {
        return this.d;
    }

    @Override // p0.a.a.a.u0.m.b1
    public y0 e(d0 d0Var) {
        h d2 = d0Var.W0().d();
        if (!(d2 instanceof r0)) {
            d2 = null;
        }
        r0 r0Var = (r0) d2;
        if (r0Var != null) {
            int s = r0Var.s();
            r0[] r0VarArr = this.b;
            if (s < r0VarArr.length && i.a(r0VarArr[s].l(), r0Var.l())) {
                return this.c[s];
            }
        }
        return null;
    }

    @Override // p0.a.a.a.u0.m.b1
    public boolean f() {
        return this.c.length == 0;
    }
}
