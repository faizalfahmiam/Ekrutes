package x0.a.m.e.b;

import x0.a.d;
import x0.a.e;
import x0.a.f;
import x0.a.g;
import x0.a.m.d.b;
import x0.a.m.g.j;

public final class g<T> extends a<T, T> {
    public final x0.a.g g;
    public final boolean h;
    public final int i;

    public static final class a<T> extends b<T> implements f<T>, Runnable {
        public final f<? super T> f;
        public final g.b g;
        public final boolean h;
        public final int i;
        public x0.a.m.c.b<T> j;
        public x0.a.j.b k;
        public Throwable l;
        public volatile boolean m;
        public volatile boolean n;
        public int o;
        public boolean p;

        public a(f<? super T> fVar, g.b bVar, boolean z, int i2) {
            this.f = fVar;
            this.g = bVar;
            this.h = z;
            this.i = i2;
        }

        @Override // x0.a.f
        public void a() {
            if (!this.m) {
                this.m = true;
                g();
            }
        }

        @Override // x0.a.f
        public void b(x0.a.j.b bVar) {
            if (x0.a.m.a.b.n(this.k, bVar)) {
                this.k = bVar;
                if (bVar instanceof x0.a.m.c.a) {
                    x0.a.m.c.a aVar = (x0.a.m.c.a) bVar;
                    int m2 = aVar.m(7);
                    if (m2 == 1) {
                        this.o = m2;
                        this.j = aVar;
                        this.m = true;
                        this.f.b(this);
                        g();
                        return;
                    } else if (m2 == 2) {
                        this.o = m2;
                        this.j = aVar;
                        this.f.b(this);
                        return;
                    }
                }
                this.j = new x0.a.m.f.a(this.i);
                this.f.b(this);
            }
        }

        @Override // x0.a.f
        public void c(Throwable th) {
            if (this.m) {
                o0.k.a.a.l2(th);
                return;
            }
            this.l = th;
            this.m = true;
            g();
        }

        public void clear() {
            this.j.clear();
        }

        @Override // x0.a.f
        public void d(T t) {
            if (!this.m) {
                if (this.o != 2) {
                    this.j.j(t);
                }
                g();
            }
        }

        public boolean e(boolean z, boolean z2, f<? super T> fVar) {
            if (this.n) {
                this.j.clear();
                return true;
            } else if (!z) {
                return false;
            } else {
                Throwable th = this.l;
                if (this.h) {
                    if (!z2) {
                        return false;
                    }
                    this.n = true;
                    if (th != null) {
                        fVar.c(th);
                    } else {
                        fVar.a();
                    }
                    this.g.f();
                    return true;
                } else if (th != null) {
                    this.n = true;
                    this.j.clear();
                    fVar.c(th);
                    this.g.f();
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    this.n = true;
                    fVar.a();
                    this.g.f();
                    return true;
                }
            }
        }

        @Override // x0.a.j.b
        public void f() {
            if (!this.n) {
                this.n = true;
                this.k.f();
                this.g.f();
                if (!this.p && getAndIncrement() == 0) {
                    this.j.clear();
                }
            }
        }

        public void g() {
            if (getAndIncrement() == 0) {
                this.g.b(this);
            }
        }

        public boolean isEmpty() {
            return this.j.isEmpty();
        }

        public T l() {
            return this.j.l();
        }

        @Override // x0.a.m.c.a
        public int m(int i2) {
            if ((i2 & 2) == 0) {
                return 0;
            }
            this.p = true;
            return 2;
        }

        public void run() {
            if (this.p) {
                int i2 = 1;
                while (!this.n) {
                    boolean z = this.m;
                    Throwable th = this.l;
                    if (this.h || !z || th == null) {
                        this.f.d(null);
                        if (z) {
                            this.n = true;
                            Throwable th2 = this.l;
                            if (th2 != null) {
                                this.f.c(th2);
                            } else {
                                this.f.a();
                            }
                        } else {
                            i2 = addAndGet(-i2);
                            if (i2 == 0) {
                                return;
                            }
                        }
                    } else {
                        this.n = true;
                        this.f.c(this.l);
                    }
                    this.g.f();
                    return;
                }
                return;
            }
            x0.a.m.c.b<T> bVar = this.j;
            f<? super T> fVar = this.f;
            int i3 = 1;
            while (!e(this.m, bVar.isEmpty(), fVar)) {
                while (true) {
                    boolean z2 = this.m;
                    try {
                        T l2 = bVar.l();
                        boolean z3 = l2 == null;
                        if (!e(z2, z3, fVar)) {
                            if (z3) {
                                i3 = addAndGet(-i3);
                                if (i3 == 0) {
                                    return;
                                }
                            } else {
                                fVar.d(l2);
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th3) {
                        o0.k.a.a.U2(th3);
                        this.n = true;
                        this.k.f();
                        bVar.clear();
                        fVar.c(th3);
                        this.g.f();
                        return;
                    }
                }
            }
        }
    }

    public g(e<T> eVar, x0.a.g gVar, boolean z, int i2) {
        super(eVar);
        this.g = gVar;
        this.h = z;
        this.i = i2;
    }

    @Override // x0.a.d
    public void c(f<? super T> fVar) {
        x0.a.g gVar = this.g;
        if (gVar instanceof j) {
            ((d) this.f).b(fVar);
            return;
        }
        g.b a2 = gVar.a();
        ((d) this.f).b(new a(fVar, a2, this.h, this.i));
    }
}
