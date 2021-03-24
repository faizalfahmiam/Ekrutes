package x0.a.m.e.b;

import java.util.Objects;
import x0.a.d;
import x0.a.e;
import x0.a.f;
import x0.a.l.b;
import x0.a.m.b.a;

public final class c<T> extends a<T, T> {
    public final b<? super T> g;
    public final b<? super Throwable> h;
    public final x0.a.l.a i;
    public final x0.a.l.a j;

    public static final class a<T> implements f<T>, x0.a.j.b {
        public final f<? super T> f;
        public final b<? super T> g;
        public final b<? super Throwable> h;
        public final x0.a.l.a i;
        public final x0.a.l.a j;
        public x0.a.j.b k;
        public boolean l;

        public a(f<? super T> fVar, b<? super T> bVar, b<? super Throwable> bVar2, x0.a.l.a aVar, x0.a.l.a aVar2) {
            this.f = fVar;
            this.g = bVar;
            this.h = bVar2;
            this.i = aVar;
            this.j = aVar2;
        }

        @Override // x0.a.f
        public void a() {
            if (!this.l) {
                try {
                    Objects.requireNonNull((a.C0259a) this.i);
                    this.l = true;
                    this.f.a();
                    try {
                        Objects.requireNonNull((a.C0259a) this.j);
                    } catch (Throwable th) {
                        o0.k.a.a.U2(th);
                        o0.k.a.a.l2(th);
                    }
                } catch (Throwable th2) {
                    o0.k.a.a.U2(th2);
                    c(th2);
                }
            }
        }

        @Override // x0.a.f
        public void b(x0.a.j.b bVar) {
            if (x0.a.m.a.b.n(this.k, bVar)) {
                this.k = bVar;
                this.f.b(this);
            }
        }

        @Override // x0.a.f
        public void c(Throwable th) {
            if (this.l) {
                o0.k.a.a.l2(th);
                return;
            }
            this.l = true;
            try {
                this.h.a(th);
            } catch (Throwable th2) {
                o0.k.a.a.U2(th2);
                th = new x0.a.k.a(th, th2);
            }
            this.f.c(th);
            try {
                Objects.requireNonNull((a.C0259a) this.j);
            } catch (Throwable th3) {
                o0.k.a.a.U2(th3);
                o0.k.a.a.l2(th3);
            }
        }

        @Override // x0.a.f
        public void d(T t) {
            if (!this.l) {
                try {
                    this.g.a(t);
                    this.f.d(t);
                } catch (Throwable th) {
                    o0.k.a.a.U2(th);
                    this.k.f();
                    c(th);
                }
            }
        }

        @Override // x0.a.j.b
        public void f() {
            this.k.f();
        }
    }

    public c(e<T> eVar, b<? super T> bVar, b<? super Throwable> bVar2, x0.a.l.a aVar, x0.a.l.a aVar2) {
        super(eVar);
        this.g = bVar;
        this.h = bVar2;
        this.i = aVar;
        this.j = aVar2;
    }

    @Override // x0.a.d
    public void c(f<? super T> fVar) {
        ((d) this.f).b(new a(fVar, this.g, this.h, this.i, this.j));
    }
}
