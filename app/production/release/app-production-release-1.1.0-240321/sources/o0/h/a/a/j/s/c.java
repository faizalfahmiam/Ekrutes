package o0.h.a.a.j.s;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import o0.h.a.a.h;
import o0.h.a.a.j.f;
import o0.h.a.a.j.i;
import o0.h.a.a.j.n;
import o0.h.a.a.j.q.e;
import o0.h.a.a.j.s.h.r;
import o0.h.a.a.j.t.b;

public class c implements e {
    public static final Logger f = Logger.getLogger(n.class.getName());
    public final r a;
    public final Executor b;
    public final e c;
    public final o0.h.a.a.j.s.i.c d;
    public final b e;

    public c(Executor executor, e eVar, r rVar, o0.h.a.a.j.s.i.c cVar, b bVar) {
        this.b = executor;
        this.c = eVar;
        this.a = rVar;
        this.d = cVar;
        this.e = bVar;
    }

    @Override // o0.h.a.a.j.s.e
    public void a(i iVar, f fVar, h hVar) {
        this.b.execute(new a(this, iVar, hVar, fVar));
    }
}
