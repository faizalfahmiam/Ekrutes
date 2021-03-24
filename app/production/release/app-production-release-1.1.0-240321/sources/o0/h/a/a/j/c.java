package o0.h.a.a.j;

import android.content.Context;
import java.util.Objects;
import java.util.concurrent.Executor;
import o0.h.a.a.j.q.j;
import o0.h.a.a.j.s.d;
import o0.h.a.a.j.s.h.f;
import o0.h.a.a.j.s.h.l;
import o0.h.a.a.j.s.h.m;
import o0.h.a.a.j.s.h.p;
import o0.h.a.a.j.s.h.q;
import o0.h.a.a.j.s.h.r;
import o0.h.a.a.j.s.i.a0;
import o0.h.a.a.j.s.i.e;
import o0.h.a.a.j.s.i.g;
import o0.h.a.a.j.s.i.t;
import o0.h.a.a.j.s.i.u;
import v0.a.b;

public final class c extends o {
    public y0.a.a<Executor> f;
    public y0.a.a<Context> g;
    public y0.a.a h;
    public y0.a.a i;
    public y0.a.a j;
    public y0.a.a<t> k;
    public y0.a.a<f> l;
    public y0.a.a<r> m;
    public y0.a.a<o0.h.a.a.j.s.c> n;
    public y0.a.a<l> o;
    public y0.a.a<p> p;
    public y0.a.a<n> q;

    public c(Context context, a aVar) {
        y0.a.a aVar2 = g.a;
        Object obj = v0.a.a.c;
        this.f = !(aVar2 instanceof v0.a.a) ? new v0.a.a(aVar2) : aVar2;
        Objects.requireNonNull(context, "instance cannot be null");
        b bVar = new b(context);
        this.g = bVar;
        o0.h.a.a.j.u.b bVar2 = o0.h.a.a.j.u.b.a;
        o0.h.a.a.j.u.c cVar = o0.h.a.a.j.u.c.a;
        j jVar = new j(bVar, bVar2, cVar);
        this.h = jVar;
        y0.a.a lVar = new o0.h.a.a.j.q.l(bVar, jVar);
        this.i = !(lVar instanceof v0.a.a) ? new v0.a.a(lVar) : lVar;
        a0 a0Var = new a0(this.g, e.a, o0.h.a.a.j.s.i.f.a);
        this.j = a0Var;
        u uVar = new u(bVar2, cVar, g.a, a0Var);
        y0.a.a<t> aVar3 = uVar instanceof v0.a.a ? uVar : new v0.a.a<>(uVar);
        this.k = aVar3;
        o0.h.a.a.j.s.f fVar = new o0.h.a.a.j.s.f(bVar2);
        this.l = fVar;
        y0.a.a<Context> aVar4 = this.g;
        o0.h.a.a.j.s.g gVar = new o0.h.a.a.j.s.g(aVar4, aVar3, fVar, cVar);
        this.m = gVar;
        y0.a.a<Executor> aVar5 = this.f;
        y0.a.a aVar6 = this.i;
        d dVar = new d(aVar5, aVar6, gVar, aVar3, aVar3);
        this.n = dVar;
        m mVar = new m(aVar4, aVar6, aVar3, gVar, aVar5, aVar3, bVar2);
        this.o = mVar;
        q qVar = new q(aVar5, aVar3, gVar, aVar3);
        this.p = qVar;
        y0.a.a pVar = new p(bVar2, cVar, dVar, mVar, qVar);
        this.q = !(pVar instanceof v0.a.a) ? new v0.a.a(pVar) : pVar;
    }
}
