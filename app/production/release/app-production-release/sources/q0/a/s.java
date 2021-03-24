package q0.a;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import m0.b.a.a.a;
import n0.m;
import n0.x.e;
import n0.x.i.a.c;
import n0.z.c.i;
import q0.a.a.l;

public final class s<T> extends u<T> implements c, n0.x.c<T> {
    public static final AtomicReferenceFieldUpdater m = AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;
    public Object h;
    public final c i;
    public final Object j;
    public final o k;
    public final n0.x.c<T> l;

    @Override // n0.x.i.a.c
    public c a() {
        return this.i;
    }

    @Override // n0.x.c
    public void b(Object obj) {
        e c = this.l.c();
        Throwable a = m.a(obj);
        if (a != null) {
            obj = new i(a, false, 2);
        }
        Objects.requireNonNull(this.k);
        this.h = obj;
        this.g = 0;
        this.k.j(c, this);
    }

    @Override // n0.x.c
    public e c() {
        return this.l.c();
    }

    @Override // n0.x.i.a.c
    public StackTraceElement d() {
        return null;
    }

    @Override // q0.a.u
    public n0.x.c<T> f() {
        return this;
    }

    @Override // q0.a.u
    public Object i() {
        Object obj = this.h;
        boolean z = r.a;
        this.h = t.a;
        return obj;
    }

    public final Throwable j(d<?> dVar) {
        l lVar;
        do {
            Object obj = this._reusableCancellableContinuation;
            lVar = t.b;
            if (obj != lVar) {
                if (obj == null) {
                    return null;
                }
                if (!(obj instanceof Throwable)) {
                    throw new IllegalStateException(("Inconsistent state " + obj).toString());
                } else if (m.compareAndSet(this, obj, null)) {
                    return (Throwable) obj;
                } else {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
        } while (!m.compareAndSet(this, lVar, dVar));
        return null;
    }

    public final boolean k(e<?> eVar) {
        Object obj = this._reusableCancellableContinuation;
        if (obj != null) {
            return !(obj instanceof e) || obj == eVar;
        }
        return false;
    }

    public final boolean l(Throwable th) {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            l lVar = t.b;
            if (i.a(obj, lVar)) {
                if (m.compareAndSet(this, lVar, th)) {
                    return true;
                }
            } else if (obj instanceof Throwable) {
                return true;
            } else {
                if (m.compareAndSet(this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public String toString() {
        StringBuilder s = a.s("DispatchedContinuation[");
        s.append(this.k);
        s.append(", ");
        s.append(n0.a.a.a.u0.m.o1.c.o0(this.l));
        s.append(']');
        return s.toString();
    }
}
