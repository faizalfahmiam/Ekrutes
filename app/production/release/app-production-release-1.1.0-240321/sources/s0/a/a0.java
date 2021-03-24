package s0.a;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import o0.b.a.a.a;
import p0.a.a.a.u0.m.o1.c;
import p0.t;
import p0.z.b.l;

public final class a0 extends e0<c0> {
    public static final AtomicIntegerFieldUpdater k = AtomicIntegerFieldUpdater.newUpdater(a0.class, "_invoked");
    private volatile int _invoked = 0;
    public final l<Throwable, t> j;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: p0.z.b.l<? super java.lang.Throwable, p0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    public a0(c0 c0Var, l<? super Throwable, t> lVar) {
        super(c0Var);
        this.j = lVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public /* bridge */ /* synthetic */ t i(Throwable th) {
        o(th);
        return t.a;
    }

    public void o(Throwable th) {
        if (k.compareAndSet(this, 0, 1)) {
            this.j.i(th);
        }
    }

    @Override // s0.a.a.h
    public String toString() {
        StringBuilder s = a.s("InvokeOnCancelling[");
        s.append(a0.class.getSimpleName());
        s.append('@');
        s.append(c.G(this));
        s.append(']');
        return s.toString();
    }
}
