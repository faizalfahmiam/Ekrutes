package m0.h.a.a.j;

import android.content.Context;
import java.util.Objects;
import java.util.concurrent.Executor;
import m0.h.a.a.j.q.j;
import m0.h.a.a.j.s.d;
import m0.h.a.a.j.s.h.f;
import m0.h.a.a.j.s.h.l;
import m0.h.a.a.j.s.h.m;
import m0.h.a.a.j.s.h.p;
import m0.h.a.a.j.s.h.q;
import m0.h.a.a.j.s.h.r;
import m0.h.a.a.j.s.i.a0;
import m0.h.a.a.j.s.i.e;
import m0.h.a.a.j.s.i.g;
import m0.h.a.a.j.s.i.t;
import m0.h.a.a.j.s.i.u;
import t0.a.b;

public final class c extends o {
    public w0.a.a<Executor> f;
    public w0.a.a<Context> g;
    public w0.a.a h;
    public w0.a.a i;
    public w0.a.a j;
    public w0.a.a<t> k;
    public w0.a.a<f> l;
    public w0.a.a<r> m;
    public w0.a.a<m0.h.a.a.j.s.c> n;
    public w0.a.a<l> o;
    public w0.a.a<p> p;
    public w0.a.a<n> q;

    public c(Context context, a aVar) {
        w0.a.a aVar2 = g.a;
        Object obj = t0.a.a.c;
        this.f = !(aVar2 instanceof t0.a.a) ? new t0.a.a(aVar2) : aVar2;
        Objects.requireNonNull(context, "instance cannot be null");
        b bVar = new b(context);
        this.g = bVar;
        m0.h.a.a.j.u.b bVar2 = m0.h.a.a.j.u.b.a;
        m0.h.a.a.j.u.c cVar = m0.h.a.a.j.u.c.a;
        j jVar = new j(bVar, bVar2, cVar);
        this.h = jVar;
        w0.a.a lVar = new m0.h.a.a.j.q.l(bVar, jVar);
        this.i = !(lVar instanceof t0.a.a) ? new t0.a.a(lVar) : lVar;
        a0 a0Var = new a0(this.g, e.a, m0.h.a.a.j.s.i.f.a);
        this.j = a0Var;
        u uVar = new u(bVar2, cVar, g.a, a0Var);
        w0.a.a<t> aVar3 = uVar instanceof t0.a.a ? uVar : new t0.a.a<>(uVar);
        this.k = aVar3;
        m0.h.a.a.j.s.f fVar = new m0.h.a.a.j.s.f(bVar2);
        this.l = fVar;
        w0.a.a<Context> aVar4 = this.g;
        m0.h.a.a.j.s.g gVar = new m0.h.a.a.j.s.g(aVar4, aVar3, fVar, cVar);
        this.m = gVar;
        w0.a.a<Executor> aVar5 = this.f;
        w0.a.a aVar6 = this.i;
        d dVar = new d(aVar5, aVar6, gVar, aVar3, aVar3);
        this.n = dVar;
        m mVar = new m(aVar4, aVar6, aVar3, gVar, aVar5, aVar3, bVar2);
        this.o = mVar;
        q qVar = new q(aVar5, aVar3, gVar, aVar3);
        this.p = qVar;
        w0.a.a pVar = new p(bVar2, cVar, dVar, mVar, qVar);
        this.q = !(pVar instanceof t0.a.a) ? new t0.a.a(pVar) : pVar;
    }
}
