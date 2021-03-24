package c1.a.c;

import java.util.List;
import p0.t;
import p0.z.b.a;
import p0.z.c.j;

public final class c extends j implements a<t> {
    public final /* synthetic */ e g;
    public final /* synthetic */ List h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(e eVar, List list) {
        super(0);
        this.g = eVar;
        this.h = list;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // p0.z.b.a
    public t invoke() {
        e eVar = this.g;
        eVar.a.b(this.h);
        return t.a;
    }
}
