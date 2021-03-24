package p0.a.a.a.u0.b.c1;

import p0.a.a.a.u0.b.c1.b;
import p0.a.a.a.u0.b.h;
import p0.a.a.a.u0.b.q0;
import p0.a.a.a.u0.m.e0;
import p0.a.a.a.u0.m.f1;
import p0.a.a.a.u0.m.k0;
import p0.a.a.a.u0.m.l1.f;
import p0.z.b.l;

public class a implements l<f, k0> {
    public final /* synthetic */ b.a f;

    public a(b.a aVar) {
        this.f = aVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public k0 i(f fVar) {
        f fVar2 = fVar;
        h e = fVar2.e(b.this);
        if (e == null) {
            return (k0) b.this.g.invoke();
        }
        if (e instanceof q0) {
            return e0.a((q0) e, f1.f(e.l().f()));
        }
        return e instanceof w ? f1.o(e.l().a(fVar2), ((w) e).b0(fVar2), this) : e.p();
    }
}
