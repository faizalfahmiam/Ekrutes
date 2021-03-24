package p0.a.a.a.u0.j;

import p0.a.a.a.u0.b.a;
import p0.a.a.a.u0.b.h;
import p0.a.a.a.u0.b.r0;
import p0.a.a.a.u0.m.l1.d;
import p0.a.a.a.u0.m.v0;
import p0.z.c.i;

public final class c implements d.a {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ a b;
    public final /* synthetic */ a c;

    public c(boolean z, a aVar, a aVar2) {
        this.a = z;
        this.b = aVar;
        this.c = aVar2;
    }

    @Override // p0.a.a.a.u0.m.l1.d.a
    public boolean a(v0 v0Var, v0 v0Var2) {
        if (v0Var == null) {
            i.f("c1");
            throw null;
        } else if (v0Var2 == null) {
            i.f("c2");
            throw null;
        } else if (i.a(v0Var, v0Var2)) {
            return true;
        } else {
            h d = v0Var.d();
            h d2 = v0Var2.d();
            if (!(d instanceof r0) || !(d2 instanceof r0)) {
                return false;
            }
            return e.a.b((r0) d, (r0) d2, this.a, new b(this));
        }
    }
}
