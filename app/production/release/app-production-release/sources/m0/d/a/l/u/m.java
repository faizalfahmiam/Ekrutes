package m0.d.a.l.u;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import m0.d.a.l.u.i;
import m0.d.a.l.u.q;
import m0.d.a.p.f;
import m0.d.a.p.g;
import m0.d.a.r.k.a;
import m0.d.a.r.k.d;

public class m<R> implements i.a<R>, a.d {
    public static final c D = new c();
    public q<?> A;
    public i<R> B;
    public volatile boolean C;
    public final e f = new e();
    public final m0.d.a.r.k.d g = new d.b();
    public final q.a h;
    public final s0.h.i.c<m<?>> i;
    public final c j;
    public final n k;
    public final m0.d.a.l.u.e0.a l;
    public final m0.d.a.l.u.e0.a m;
    public final m0.d.a.l.u.e0.a n;
    public final m0.d.a.l.u.e0.a o;
    public final AtomicInteger p = new AtomicInteger();
    public m0.d.a.l.m q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public w<?> v;
    public m0.d.a.l.a w;
    public boolean x;
    public r y;
    public boolean z;

    public class a implements Runnable {
        public final f f;

        public a(f fVar) {
            this.f = fVar;
        }

        public void run() {
            g gVar = (g) this.f;
            gVar.b.a();
            synchronized (gVar.c) {
                synchronized (m.this) {
                    if (m.this.f.f.contains(new d(this.f, m0.d.a.r.e.b))) {
                        m mVar = m.this;
                        f fVar = this.f;
                        Objects.requireNonNull(mVar);
                        try {
                            ((g) fVar).n(mVar.y, 5);
                        } catch (Throwable th) {
                            throw new c(th);
                        }
                    }
                    m.this.c();
                }
            }
        }
    }

    public class b implements Runnable {
        public final f f;

        public b(f fVar) {
            this.f = fVar;
        }

        public void run() {
            g gVar = (g) this.f;
            gVar.b.a();
            synchronized (gVar.c) {
                synchronized (m.this) {
                    if (m.this.f.f.contains(new d(this.f, m0.d.a.r.e.b))) {
                        m.this.A.a();
                        m mVar = m.this;
                        f fVar = this.f;
                        Objects.requireNonNull(mVar);
                        try {
                            ((g) fVar).o(mVar.A, mVar.w);
                            m.this.g(this.f);
                        } catch (Throwable th) {
                            throw new c(th);
                        }
                    }
                    m.this.c();
                }
            }
        }
    }

    public static class c {
    }

    public static final class d {
        public final f a;
        public final Executor b;

        public d(f fVar, Executor executor) {
            this.a = fVar;
            this.b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.a.equals(((d) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    public static final class e implements Iterable<d> {
        public final List<d> f = new ArrayList(2);

        public boolean isEmpty() {
            return this.f.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator<d> iterator() {
            return this.f.iterator();
        }
    }

    public m(m0.d.a.l.u.e0.a aVar, m0.d.a.l.u.e0.a aVar2, m0.d.a.l.u.e0.a aVar3, m0.d.a.l.u.e0.a aVar4, n nVar, q.a aVar5, s0.h.i.c<m<?>> cVar) {
        c cVar2 = D;
        this.l = aVar;
        this.m = aVar2;
        this.n = aVar3;
        this.o = aVar4;
        this.k = nVar;
        this.h = aVar5;
        this.i = cVar;
        this.j = cVar2;
    }

    public synchronized void a(f fVar, Executor executor) {
        Runnable runnable;
        this.g.a();
        this.f.f.add(new d(fVar, executor));
        boolean z2 = true;
        if (this.x) {
            d(1);
            runnable = new b(fVar);
        } else if (this.z) {
            d(1);
            runnable = new a(fVar);
        } else {
            if (this.C) {
                z2 = false;
            }
            s0.x.f.a(z2, "Cannot add callbacks to a cancelled EngineJob");
        }
        executor.execute(runnable);
    }

    public void b() {
        if (!e()) {
            this.C = true;
            i<R> iVar = this.B;
            iVar.J = true;
            g gVar = iVar.H;
            if (gVar != null) {
                gVar.cancel();
            }
            n nVar = this.k;
            m0.d.a.l.m mVar = this.q;
            l lVar = (l) nVar;
            synchronized (lVar) {
                t tVar = lVar.a;
                Objects.requireNonNull(tVar);
                Map<m0.d.a.l.m, m<?>> a2 = tVar.a(this.u);
                if (equals(a2.get(mVar))) {
                    a2.remove(mVar);
                }
            }
        }
    }

    public void c() {
        q<?> qVar;
        synchronized (this) {
            this.g.a();
            s0.x.f.a(e(), "Not yet complete!");
            int decrementAndGet = this.p.decrementAndGet();
            s0.x.f.a(decrementAndGet >= 0, "Can't decrement below 0");
            if (decrementAndGet == 0) {
                qVar = this.A;
                f();
            } else {
                qVar = null;
            }
        }
        if (qVar != null) {
            qVar.e();
        }
    }

    public synchronized void d(int i2) {
        q<?> qVar;
        s0.x.f.a(e(), "Not yet complete!");
        if (this.p.getAndAdd(i2) == 0 && (qVar = this.A) != null) {
            qVar.a();
        }
    }

    public final boolean e() {
        return this.z || this.x || this.C;
    }

    public final synchronized void f() {
        boolean a2;
        if (this.q != null) {
            this.f.f.clear();
            this.q = null;
            this.A = null;
            this.v = null;
            this.z = false;
            this.C = false;
            this.x = false;
            i<R> iVar = this.B;
            i.e eVar = iVar.l;
            synchronized (eVar) {
                eVar.a = true;
                a2 = eVar.a(false);
            }
            if (a2) {
                iVar.y();
            }
            this.B = null;
            this.y = null;
            this.w = null;
            this.i.a(this);
        } else {
            throw new IllegalArgumentException();
        }
    }

    public synchronized void g(f fVar) {
        boolean z2;
        this.g.a();
        this.f.f.remove(new d(fVar, m0.d.a.r.e.b));
        if (this.f.isEmpty()) {
            b();
            if (!this.x) {
                if (!this.z) {
                    z2 = false;
                    if (z2 && this.p.get() == 0) {
                        f();
                    }
                }
            }
            z2 = true;
            f();
        }
    }

    public void h(i<?> iVar) {
        (this.s ? this.n : this.t ? this.o : this.m).a.execute(iVar);
    }

    @Override // m0.d.a.r.k.a.d
    public m0.d.a.r.k.d m() {
        return this.g;
    }
}
