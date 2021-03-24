package p0.a.a.a.u0.j;

import p0.a.a.a.u0.b.k;
import p0.z.b.p;
import p0.z.c.i;
import p0.z.c.j;

public final class b extends j implements p<k, k, Boolean> {
    public final /* synthetic */ c g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(2);
        this.g = cVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // p0.z.b.p
    public Boolean h(k kVar, k kVar2) {
        return Boolean.valueOf(i.a(kVar, this.g.b) && i.a(kVar2, this.g.c));
    }
}
