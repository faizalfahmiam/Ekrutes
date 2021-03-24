package q0.a;

import m0.b.a.a.a;
import n0.a.a.a.u0.m.o1.c;
import n0.t;
import n0.z.b.l;

public final class z extends c {
    public final l<Throwable, t> f;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: n0.z.b.l<? super java.lang.Throwable, n0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    public z(l<? super Throwable, t> lVar) {
        this.f = lVar;
    }

    @Override // q0.a.c
    public void a(Throwable th) {
        this.f.i(th);
    }

    @Override // n0.z.b.l
    public Object i(Object obj) {
        this.f.i((Throwable) obj);
        return t.a;
    }

    public String toString() {
        StringBuilder s = a.s("InvokeOnCancel[");
        s.append(c.F(this.f));
        s.append('@');
        s.append(c.G(this));
        s.append(']');
        return s.toString();
    }
}
