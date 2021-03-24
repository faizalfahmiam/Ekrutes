package m0.a.a.a;

import a1.a.c.p.a;
import android.content.Context;
import com.csdev.ekrutes.data.local.LocalDb;
import n0.z.b.p;
import n0.z.c.i;
import n0.z.c.j;
import n0.z.c.u;
import s0.u.c;

public final class c extends j implements p<a, a1.a.c.m.a, LocalDb> {
    public static final c g = new c();

    public c() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public LocalDb h(a aVar, a1.a.c.m.a aVar2) {
        a aVar3 = aVar;
        a1.a.c.m.a aVar4 = aVar2;
        if (aVar3 == null) {
            i.f("$receiver");
            throw null;
        } else if (aVar4 != null) {
            c.a t = s0.h.b.c.t((Context) aVar3.a(u.a(Context.class), null, null), LocalDb.class, "ekrutes_db");
            t.f = false;
            return (LocalDb) t.a();
        } else {
            i.f("it");
            throw null;
        }
    }
}
