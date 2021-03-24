package s0.a;

import o0.b.a.a.a;
import p0.a.a.a.u0.m.o1.c;
import p0.t;
import p0.z.b.l;

public final class b0 extends f0<c0> {
    public final l<Throwable, t> j;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: p0.z.b.l<? super java.lang.Throwable, p0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    public b0(c0 c0Var, l<? super Throwable, t> lVar) {
        super(c0Var);
        this.j = lVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public t i(Throwable th) {
        this.j.i(th);
        return t.a;
    }

    @Override // s0.a.a.h
    public String toString() {
        StringBuilder s = a.s("InvokeOnCompletion[");
        s.append(b0.class.getSimpleName());
        s.append('@');
        s.append(c.G(this));
        s.append(']');
        return s.toString();
    }
}
