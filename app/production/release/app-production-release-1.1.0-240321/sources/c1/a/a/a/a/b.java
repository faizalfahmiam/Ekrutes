package c1.a.a.a.a;

import android.app.Application;
import android.content.Context;
import c1.a.c.h.c;
import c1.a.c.h.d;
import c1.a.c.l.a;
import p0.t;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;
import p0.z.c.u;

public final class b extends j implements l<a, t> {
    public final /* synthetic */ Context g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(1);
        this.g = context;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public t i(a aVar) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            a aVar3 = new a(this);
            c1.a.c.p.b bVar = aVar2.a;
            d a = aVar2.a(false, false);
            c1.a.c.p.b.a(bVar, new c1.a.c.h.a(bVar, u.a(Application.class), null, aVar3, c.Single, p0.v.l.f, a, null, null, 384), false, 2);
            return t.a;
        }
        i.f("$receiver");
        throw null;
    }
}
