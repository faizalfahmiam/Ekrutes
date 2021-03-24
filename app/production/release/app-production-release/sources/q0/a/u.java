package q0.a;

import n0.m;
import n0.q;
import n0.t;
import n0.x.c;
import n0.x.e;
import n0.z.c.i;
import q0.a.a.k;
import q0.a.m0.a;
import q0.a.m0.b;

/* JADX WARN: Incorrect class signature, class is equals to this class: <T:Ljava/lang/Object;>Lq0/a/u; */
public abstract class u<T> implements Runnable {
    public b f = a.a;
    public int g;

    public u(int i) {
        this.g = i;
    }

    public void e(Object obj, Throwable th) {
    }

    public abstract c<T> f();

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public <T> T g(Object obj) {
        return obj;
    }

    public final void h(Throwable th, Throwable th2) {
        if (th != null || th2 != null) {
            if (!(th == null || th2 == null)) {
                m0.k.a.a.k(th, th2);
            }
            if (th == null) {
                th = th2;
            }
            String str = "Fatal exception in coroutines machinery for " + this + ". " + "Please read KDoc to 'handleFatalException' method and report this incident to maintainers";
            if (th != null) {
                n0.a.a.a.u0.m.o1.c.K(f().c(), new q(str, th));
                return;
            }
            i.e();
            throw null;
        }
    }

    public abstract Object i();

    public final void run() {
        Object obj;
        Object obj2 = t.a;
        b bVar = this.f;
        try {
            c<T> f2 = f();
            if (f2 != null) {
                s sVar = (s) f2;
                c<T> cVar = sVar.l;
                e c = cVar.c();
                Object i = i();
                Object c2 = q0.a.a.a.c(c, sVar.j);
                try {
                    i iVar = (i) (!(i instanceof i) ? null : i);
                    Throwable th = iVar != null ? iVar.a : null;
                    c0 c0Var = n0.a.a.a.u0.m.o1.c.P(this.g) ? (c0) c.get(c0.e) : null;
                    if (th == null && c0Var != null && !c0Var.a()) {
                        th = c0Var.e();
                        e(i, th);
                        if (r.b) {
                            if (cVar instanceof n0.x.i.a.c) {
                                th = k.a(th, (n0.x.i.a.c) cVar);
                            }
                        }
                    } else if (th == null) {
                        obj = g(i);
                        cVar.b(obj);
                        bVar.a();
                        h(null, m.a(obj2));
                        return;
                    }
                    obj = m0.k.a.a.V(th);
                    cVar.b(obj);
                    try {
                        bVar.a();
                    } catch (Throwable th2) {
                        obj2 = m0.k.a.a.V(th2);
                    }
                    h(null, m.a(obj2));
                    return;
                } finally {
                    q0.a.a.a.a(c, c2);
                }
            } else {
                throw new q("null cannot be cast to non-null type kotlinx.coroutines.DispatchedContinuation<T>");
            }
        } catch (Throwable th3) {
            obj2 = m0.k.a.a.V(th3);
        }
        h(th, m.a(obj2));
    }
}
