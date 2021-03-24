package m0.h.a.a.j.s;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import m0.h.a.a.h;
import m0.h.a.a.j.f;
import m0.h.a.a.j.i;
import m0.h.a.a.j.n;
import m0.h.a.a.j.q.e;
import m0.h.a.a.j.s.h.r;
import m0.h.a.a.j.t.b;

public class c implements e {
    public static final Logger f = Logger.getLogger(n.class.getName());
    public final r a;
    public final Executor b;
    public final e c;
    public final m0.h.a.a.j.s.i.c d;
    public final b e;

    public c(Executor executor, e eVar, r rVar, m0.h.a.a.j.s.i.c cVar, b bVar) {
        this.b = executor;
        this.c = eVar;
        this.a = rVar;
        this.d = cVar;
        this.e = bVar;
    }

    @Override // m0.h.a.a.j.s.e
    public void a(i iVar, f fVar, h hVar) {
        this.b.execute(new a(this, iVar, hVar, fVar));
    }
}
