package p0.a.a.a;

import java.lang.reflect.Type;
import java.util.List;
import p0.a.a.a.e0;
import p0.a.a.a.u0.b.d1.b.b;
import p0.z.b.a;
import p0.z.c.j;

public final class d0 extends j implements a<List<? extends Type>> {
    public final /* synthetic */ e0.a g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d0(e0.a aVar) {
        super(0);
        this.g = aVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // p0.z.b.a
    public List<? extends Type> invoke() {
        j0 j0Var = this.g.g.a;
        p0.a.j jVar = e0.d[0];
        return b.d((Type) j0Var.a());
    }
}
