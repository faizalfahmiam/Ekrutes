package p0.a.a.a.u0.m;

import p0.a.a.a.u0.b.r0;
import p0.a.a.a.u0.m.l1.f;
import p0.g;
import p0.h;
import p0.z.c.i;
import p0.z.c.j;

public final class p0 extends z0 {
    public final g a;
    public final r0 b;

    public static final class a extends j implements p0.z.b.a<d0> {
        public final /* synthetic */ p0 g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(p0 p0Var) {
            super(0);
            this.g = p0Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public d0 invoke() {
            return o0.k.a.a.Q2(this.g.b);
        }
    }

    public p0(r0 r0Var) {
        if (r0Var != null) {
            this.b = r0Var;
            this.a = o0.k.a.a.X1(h.PUBLICATION, new a(this));
            return;
        }
        i.f("typeParameter");
        throw null;
    }

    @Override // p0.a.a.a.u0.m.y0
    public y0 a(f fVar) {
        return this;
    }

    @Override // p0.a.a.a.u0.m.y0
    public d0 b() {
        return (d0) this.a.getValue();
    }

    @Override // p0.a.a.a.u0.m.y0
    public j1 c() {
        return j1.OUT_VARIANCE;
    }

    @Override // p0.a.a.a.u0.m.y0
    public boolean d() {
        return true;
    }
}
