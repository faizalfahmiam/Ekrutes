package o0.a.a.a;

import android.content.Context;
import c1.a.c.p.a;
import com.csdev.ekrutes.data.local.LocalDb;
import p0.z.b.p;
import p0.z.c.i;
import p0.z.c.j;
import p0.z.c.u;
import u0.u.c;

public final class c extends j implements p<a, c1.a.c.m.a, LocalDb> {
    public static final c g = new c();

    public c() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // p0.z.b.p
    public LocalDb h(a aVar, c1.a.c.m.a aVar2) {
        a aVar3 = aVar;
        c1.a.c.m.a aVar4 = aVar2;
        if (aVar3 == null) {
            i.f("$receiver");
            throw null;
        } else if (aVar4 != null) {
            c.a t = u0.h.b.c.t((Context) aVar3.a(u.a(Context.class), null, null), LocalDb.class, "ekrutes_db");
            t.f = false;
            return (LocalDb) t.a();
        } else {
            i.f("it");
            throw null;
        }
    }
}
