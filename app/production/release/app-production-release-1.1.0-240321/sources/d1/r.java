package d1;

import o0.k.a.a;
import p0.z.c.i;
import s0.a.d;

public final class r implements d<T> {
    public final /* synthetic */ d a;

    public r(d dVar) {
        this.a = dVar;
    }

    @Override // d1.d
    public void a(b<T> bVar, a0<T> a0Var) {
        if (bVar == null) {
            i.f("call");
            throw null;
        } else if (a0Var != null) {
            this.a.b(a0Var);
        } else {
            i.f("response");
            throw null;
        }
    }

    @Override // d1.d
    public void b(b<T> bVar, Throwable th) {
        if (bVar == null) {
            i.f("call");
            throw null;
        } else if (th != null) {
            this.a.b(a.V(th));
        } else {
            i.f("t");
            throw null;
        }
    }
}
