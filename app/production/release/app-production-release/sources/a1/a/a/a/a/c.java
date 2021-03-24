package a1.a.a.a.a;

import a1.a.c.p.a;
import android.content.Context;
import n0.z.b.p;
import n0.z.c.i;
import n0.z.c.j;

public final class c extends j implements p<a, a1.a.c.m.a, Context> {
    public final /* synthetic */ d g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(d dVar) {
        super(2);
        this.g = dVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public Context h(a aVar, a1.a.c.m.a aVar2) {
        a1.a.c.m.a aVar3 = aVar2;
        if (aVar == null) {
            i.f("$receiver");
            throw null;
        } else if (aVar3 != null) {
            return this.g.g;
        } else {
            i.f("it");
            throw null;
        }
    }
}
