package m0.h.b.h.e.k;

import android.content.Context;
import java.io.File;
import java.util.Arrays;
import java.util.concurrent.Executor;
import m0.h.a.b.b.p.d;
import m0.h.a.b.h.g;
import m0.h.a.b.h.h;
import m0.h.b.h.e.k.t;
import m0.h.b.h.e.s.i.b;

public class y implements g<b, Void> {
    public final /* synthetic */ Executor a;
    public final /* synthetic */ z b;

    public y(z zVar, Executor executor) {
        this.b = zVar;
        this.a = executor;
    }

    /* Return type fixed from 'm0.h.a.b.h.h' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // m0.h.a.b.h.g
    public h<Void> a(b bVar) {
        b bVar2 = bVar;
        if (bVar2 == null) {
            m0.h.b.h.e.b.a.f("Received null app settings, cannot send reports at crash time.");
            return d.d(null);
        }
        t tVar = this.b.j;
        Context context = tVar.a;
        m0.h.b.h.e.q.b a2 = ((d0) tVar.j).a(bVar2);
        File[] p = tVar.p();
        for (File file : p) {
            t.c(bVar2.e, file);
            m0.h.b.h.e.q.c.d dVar = new m0.h.b.h.e.q.c.d(file, t.C);
            h hVar = tVar.e;
            hVar.b(new i(hVar, new t.m(context, dVar, a2, true)));
        }
        return d.k(Arrays.asList(t.a(this.b.j), this.b.j.s.a(this.a, n0.f(bVar2))));
    }
}
