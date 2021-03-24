package c1.a.a.a.a;

import android.app.Application;
import p0.z.b.p;
import p0.z.c.i;
import p0.z.c.j;

public final class a extends j implements p<c1.a.c.p.a, c1.a.c.m.a, Application> {
    public final /* synthetic */ b g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(2);
        this.g = bVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // p0.z.b.p
    public Application h(c1.a.c.p.a aVar, c1.a.c.m.a aVar2) {
        c1.a.c.m.a aVar3 = aVar2;
        if (aVar == null) {
            i.f("$receiver");
            throw null;
        } else if (aVar3 != null) {
            return (Application) this.g.g;
        } else {
            i.f("it");
            throw null;
        }
    }
}
