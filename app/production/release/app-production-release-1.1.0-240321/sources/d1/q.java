package d1;

import p0.t;
import p0.z.b.l;
import p0.z.c.j;

public final class q extends j implements l<Throwable, t> {
    public final /* synthetic */ b g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public q(b bVar) {
        super(1);
        this.g = bVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public t i(Throwable th) {
        this.g.cancel();
        return t.a;
    }
}
