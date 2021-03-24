package o0.d.a.l.u;

import o0.d.a.l.m;
import o0.d.a.l.t.d;
import o0.d.a.l.u.g;
import o0.d.a.l.v.n;

public class a0 implements d.a<Object> {
    public final /* synthetic */ n.a f;
    public final /* synthetic */ b0 g;

    public a0(b0 b0Var, n.a aVar) {
        this.g = b0Var;
        this.f = aVar;
    }

    @Override // o0.d.a.l.t.d.a
    public void c(Exception exc) {
        b0 b0Var = this.g;
        n.a<?> aVar = this.f;
        n.a<?> aVar2 = b0Var.k;
        if (aVar2 != null && aVar2 == aVar) {
            b0 b0Var2 = this.g;
            n.a aVar3 = this.f;
            g.a aVar4 = b0Var2.g;
            e eVar = b0Var2.l;
            d<Data> dVar = aVar3.c;
            aVar4.j(eVar, exc, dVar, dVar.e());
        }
    }

    @Override // o0.d.a.l.t.d.a
    public void d(Object obj) {
        b0 b0Var = this.g;
        n.a<?> aVar = this.f;
        n.a<?> aVar2 = b0Var.k;
        if (aVar2 != null && aVar2 == aVar) {
            b0 b0Var2 = this.g;
            n.a aVar3 = this.f;
            k kVar = b0Var2.f.p;
            if (obj == null || !kVar.c(aVar3.c.e())) {
                g.a aVar4 = b0Var2.g;
                m mVar = aVar3.a;
                d<Data> dVar = aVar3.c;
                aVar4.l(mVar, obj, dVar, dVar.e(), b0Var2.l);
                return;
            }
            b0Var2.j = obj;
            b0Var2.g.f();
        }
    }
}
