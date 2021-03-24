package m0.h.a.a.j.s.h;

import android.content.Context;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import m0.h.a.a.j.i;
import m0.h.a.a.j.q.e;
import m0.h.a.a.j.q.g;
import m0.h.a.a.j.q.m;
import m0.h.a.a.j.s.i.c;
import m0.h.a.a.j.s.i.h;
import m0.h.a.a.j.t.b;
import m0.h.a.a.j.u.a;

public class l {
    public final Context a;
    public final e b;
    public final c c;
    public final r d;
    public final Executor e;
    public final b f;
    public final a g;

    public l(Context context, e eVar, c cVar, r rVar, Executor executor, b bVar, a aVar) {
        this.a = context;
        this.b = eVar;
        this.c = cVar;
        this.d = rVar;
        this.e = executor;
        this.f = bVar;
        this.g = aVar;
    }

    public void a(i iVar, int i) {
        g b2;
        m a2 = this.b.a(iVar.b());
        Iterable<h> iterable = (Iterable) this.f.a(new h(this, iVar));
        if (iterable.iterator().hasNext()) {
            if (a2 == null) {
                m0.g.a.a.c.q("Uploader", "Unknown backend for %s, deleting event batch for it...", iVar);
                b2 = g.a();
            } else {
                ArrayList arrayList = new ArrayList();
                for (h hVar : iterable) {
                    arrayList.add(hVar.a());
                }
                byte[] c2 = iVar.c();
                if (1 != 0) {
                    b2 = a2.b(new m0.h.a.a.j.q.a(arrayList, c2, null));
                } else {
                    throw new IllegalStateException(m0.b.a.a.a.h("Missing required properties:", BuildConfig.FLAVOR));
                }
            }
            this.f.a(new i(this, b2, iterable, iVar, i));
        }
    }
}
