package c1.a.c;

import p0.t;
import p0.z.b.a;
import p0.z.c.j;

public final class d extends j implements a<t> {
    public final /* synthetic */ e g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(0);
        this.g = eVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // p0.z.b.a
    public t invoke() {
        this.g.a.a.a();
        return t.a;
    }
}
