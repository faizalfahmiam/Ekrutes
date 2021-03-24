package v0.a.m.e.b;

import java.util.Objects;
import v0.a.d;
import v0.a.e;
import v0.a.f;
import v0.a.l.b;
import v0.a.m.b.a;

public final class c<T> extends a<T, T> {
    public final b<? super T> g;
    public final b<? super Throwable> h;
    public final v0.a.l.a i;
    public final v0.a.l.a j;

    public static final class a<T> implements f<T>, v0.a.j.b {
        public final f<? super T> f;
        public final b<? super T> g;
        public final b<? super Throwable> h;
        public final v0.a.l.a i;
        public final v0.a.l.a j;
        public v0.a.j.b k;
        public boolean l;

        public a(f<? super T> fVar, b<? super T> bVar, b<? super Throwable> bVar2, v0.a.l.a aVar, v0.a.l.a aVar2) {
            this.f = fVar;
            this.g = bVar;
            this.h = bVar2;
            this.i = aVar;
            this.j = aVar2;
        }

        @Override // v0.a.f
        public void a() {
            if (!this.l) {
                try {
                    Objects.requireNonNull((a.C0245a) this.i);
                    this.l = true;
                    this.f.a();
                    try {
                        Objects.requireNonNull((a.C0245a) this.j);
                    } catch (Throwable th) {
                        m0.k.a.a.U2(th);
                        m0.k.a.a.l2(th);
                    }
                } catch (Throwable th2) {
                    m0.k.a.a.U2(th2);
                    c(th2);
                }
            }
        }

        @Override // v0.a.f
        public void b(v0.a.j.b bVar) {
            if (v0.a.m.a.b.n(this.k, bVar)) {
                this.k = bVar;
                this.f.b(this);
            }
        }

        @Override // v0.a.f
        public void c(Throwable th) {
            if (this.l) {
                m0.k.a.a.l2(th);
                return;
            }
            this.l = true;
            try {
                this.h.a(th);
            } catch (Throwable th2) {
                m0.k.a.a.U2(th2);
                th = new v0.a.k.a(th, th2);
            }
            this.f.c(th);
            try {
                Objects.requireNonNull((a.C0245a) this.j);
            } catch (Throwable th3) {
                m0.k.a.a.U2(th3);
                m0.k.a.a.l2(th3);
            }
        }

        @Override // v0.a.f
        public void d(T t) {
            if (!this.l) {
                try {
                    this.g.a(t);
                    this.f.d(t);
                } catch (Throwable th) {
                    m0.k.a.a.U2(th);
                    this.k.f();
                    c(th);
                }
            }
        }

        @Override // v0.a.j.b
        public void f() {
            this.k.f();
        }
    }

    public c(e<T> eVar, b<? super T> bVar, b<? super Throwable> bVar2, v0.a.l.a aVar, v0.a.l.a aVar2) {
        super(eVar);
        this.g = bVar;
        this.h = bVar2;
        this.i = aVar;
        this.j = aVar2;
    }

    @Override // v0.a.d
    public void c(f<? super T> fVar) {
        ((d) this.f).b(new a(fVar, this.g, this.h, this.i, this.j));
    }
}
