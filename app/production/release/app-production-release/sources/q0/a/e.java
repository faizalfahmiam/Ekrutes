package q0.a;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import n0.m;
import n0.t;
import n0.x.h.a;
import n0.x.i.a.c;
import n0.z.b.l;
import q0.a.a.k;

public class e<T> extends u<T> implements d<T>, c {
    public static final AtomicIntegerFieldUpdater j = AtomicIntegerFieldUpdater.newUpdater(e.class, "_decision");
    public static final AtomicReferenceFieldUpdater k = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_state");
    private volatile int _decision = 0;
    public volatile Object _parentHandle = null;
    private volatile Object _state = b.f;
    public final n0.x.e h;
    public final n0.x.c<T> i;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: n0.x.c<? super T> */
    /* JADX WARN: Multi-variable type inference failed */
    public e(n0.x.c<? super T> cVar, int i2) {
        super(i2);
        this.i = cVar;
        this.h = cVar.c();
    }

    @Override // n0.x.i.a.c
    public c a() {
        n0.x.c<T> cVar = this.i;
        if (!(cVar instanceof c)) {
            cVar = null;
        }
        return (c) cVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: java.util.concurrent.atomic.AtomicIntegerFieldUpdater */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // n0.x.c
    public void b(Object obj) {
        Object obj2;
        Throwable a = m.a(obj);
        if (a != null) {
            if (r.b) {
                a = k.a(a, this);
            }
            obj = new i(a, false, 2);
        }
        int i2 = this.g;
        do {
            obj2 = this._state;
            if (!(obj2 instanceof k0)) {
                if (obj2 instanceof f) {
                    f fVar = (f) obj2;
                    Objects.requireNonNull(fVar);
                    if (f.c.compareAndSet(fVar, 0, 1)) {
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
        } while (!k.compareAndSet(this, obj2, obj));
        k();
        l(i2);
    }

    @Override // n0.x.c
    public n0.x.e c() {
        return this.h;
    }

    @Override // n0.x.i.a.c
    public StackTraceElement d() {
        return null;
    }

    @Override // q0.a.u
    public void e(Object obj, Throwable th) {
        if (obj instanceof k) {
            try {
                Objects.requireNonNull((k) obj);
                throw null;
            } catch (Throwable th2) {
                n0.x.e eVar = this.h;
                n0.a.a.a.u0.m.o1.c.K(eVar, new m("Exception in cancellation handler for " + this, th2));
            }
        }
    }

    @Override // q0.a.u
    public final n0.x.c<T> f() {
        return this.i;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // q0.a.u
    public <T> T g(Object obj) {
        Object obj2;
        if (obj instanceof j) {
            obj2 = (j) obj;
        } else if (!(obj instanceof k)) {
            return obj;
        } else {
            obj2 = (k) obj;
        }
        Objects.requireNonNull(obj2);
        return null;
    }

    @Override // q0.a.u
    public Object i() {
        return this._state;
    }

    public boolean j(Throwable th) {
        Object obj;
        boolean z;
        do {
            obj = this._state;
            if (!(obj instanceof k0)) {
                return false;
            }
            z = obj instanceof c;
        } while (!k.compareAndSet(this, obj, new f(this, th, z)));
        if (z) {
            try {
                ((c) obj).a(th);
            } catch (Throwable th2) {
                n0.x.e eVar = this.h;
                n0.a.a.a.u0.m.o1.c.K(eVar, new m("Exception in cancellation handler for " + this, th2));
            }
        }
        k();
        l(0);
        return true;
    }

    public final void k() {
        if (!o()) {
            v vVar = (v) this._parentHandle;
            if (vVar != null) {
                vVar.f();
            }
            this._parentHandle = j0.f;
        }
    }

    public final void l(int i2) {
        boolean z;
        boolean z2;
        while (true) {
            int i3 = this._decision;
            z = true;
            if (i3 == 0) {
                if (j.compareAndSet(this, 0, 2)) {
                    z2 = true;
                    break;
                }
            } else if (i3 == 1) {
                z2 = false;
            } else {
                throw new IllegalStateException("Already resumed".toString());
            }
        }
        if (!z2) {
            n0.x.c<T> f = f();
            if (!(i2 == 0 || i2 == 1)) {
                z = false;
            }
            if (!z || !(f instanceof s) || n0.a.a.a.u0.m.o1.c.P(i2) != n0.a.a.a.u0.m.o1.c.P(this.g)) {
                n0.a.a.a.u0.m.o1.c.e0(this, f, i2);
                return;
            }
            o oVar = ((s) f).k;
            n0.x.e c = f.c();
            Objects.requireNonNull(oVar);
            oVar.j(c, this);
        }
    }

    public final Object m() {
        boolean z;
        c0 c0Var;
        c0 c0Var2;
        Throwable j2;
        boolean z2 = !(this._state instanceof k0);
        if (this.g == 0) {
            n0.x.c<T> cVar = this.i;
            if (!(cVar instanceof s)) {
                cVar = null;
            }
            s sVar = (s) cVar;
            if (!(sVar == null || (j2 = sVar.j(this)) == null)) {
                if (!z2) {
                    j(j2);
                }
                z2 = true;
            }
        }
        if (!z2 && ((v) this._parentHandle) == null && (c0Var2 = (c0) this.i.c().get(c0.e)) != null) {
            c0Var2.start();
            v N = n0.a.a.a.u0.m.o1.c.N(c0Var2, true, false, new g(c0Var2, this), 2, null);
            this._parentHandle = N;
            if ((!(this._state instanceof k0)) && !o()) {
                N.f();
                this._parentHandle = j0.f;
            }
        }
        while (true) {
            int i2 = this._decision;
            z = false;
            if (i2 == 0) {
                if (j.compareAndSet(this, 0, 1)) {
                    z = true;
                    break;
                }
            } else if (i2 != 2) {
                throw new IllegalStateException("Already suspended".toString());
            }
        }
        if (z) {
            return a.f;
        }
        Object obj = this._state;
        if (obj instanceof i) {
            Throwable th = ((i) obj).a;
            if (r.b) {
                throw k.a(th, this);
            }
            throw th;
        } else if (this.g != 1 || (c0Var = (c0) this.h.get(c0.e)) == null || c0Var.a()) {
            return g(obj);
        } else {
            CancellationException e = c0Var.e();
            e(obj, e);
            if (r.b) {
                throw k.a(e, this);
            }
            throw e;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: java.util.concurrent.atomic.AtomicIntegerFieldUpdater */
    /* JADX WARN: Multi-variable type inference failed */
    public void n(l<? super Throwable, t> lVar) {
        Object obj;
        Throwable th = null;
        Object obj2 = null;
        do {
            obj = this._state;
            if (obj instanceof b) {
                if (obj2 == null) {
                    obj2 = lVar instanceof c ? (c) lVar : new z(lVar);
                }
            } else if (obj instanceof c) {
                p(lVar, obj);
                throw null;
            } else if (obj instanceof f) {
                f fVar = (f) obj;
                Objects.requireNonNull(fVar);
                if (i.b.compareAndSet(fVar, 0, 1)) {
                    try {
                        if (!(obj instanceof i)) {
                            obj = null;
                        }
                        i iVar = (i) obj;
                        if (iVar != null) {
                            th = iVar.a;
                        }
                        lVar.i(th);
                        return;
                    } catch (Throwable th2) {
                        n0.a.a.a.u0.m.o1.c.K(this.h, new m("Exception in cancellation handler for " + this, th2));
                        return;
                    }
                } else {
                    p(lVar, obj);
                    throw null;
                }
            } else {
                return;
            }
        } while (!k.compareAndSet(this, obj, obj2));
    }

    public final boolean o() {
        n0.x.c<T> cVar = this.i;
        return (cVar instanceof s) && ((s) cVar).k(this);
    }

    public final void p(l<? super Throwable, t> lVar, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + lVar + ", already has " + obj).toString());
    }

    public String toString() {
        return "CancellableContinuation" + '(' + n0.a.a.a.u0.m.o1.c.o0(this.i) + "){" + this._state + "}@" + n0.a.a.a.u0.m.o1.c.G(this);
    }
}
