package p0.a.a.a.u0.d.a.b0.o;

import p0.a.a.a.u0.b.h;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.k0;
import p0.z.b.a;
import p0.z.c.i;
import p0.z.c.j;

public final class c extends j implements a<d0> {
    public final /* synthetic */ d g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(d dVar) {
        super(0);
        this.g = dVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // p0.z.b.a
    public d0 invoke() {
        h d = this.g.i.d();
        if (d != null) {
            i.b(d, "constructor.declarationDescriptor!!");
            k0 p = d.p();
            i.b(p, "constructor.declarationDescriptor!!.defaultType");
            return p0.a.a.a.u0.m.o1.c.c0(p);
        }
        i.e();
        throw null;
    }
}
