package v0.a.m.e.b;

import java.util.concurrent.TimeUnit;
import v0.a.d;
import v0.a.e;
import v0.a.f;
import v0.a.g;

public final class b<T> extends a<T, T> {
    public final long g;
    public final TimeUnit h;
    public final g i;
    public final boolean j;

    public static final class a<T> implements f<T>, v0.a.j.b {
        public final f<? super T> f;
        public final long g;
        public final TimeUnit h;
        public final g.b i;
        public final boolean j;
        public v0.a.j.b k;

        /* renamed from: v0.a.m.e.b.b$a$a  reason: collision with other inner class name */
        public final class RunnableC0246a implements Runnable {
            public RunnableC0246a() {
            }

            public void run() {
                try {
                    a.this.f.a();
                } finally {
                    a.this.i.f();
                }
            }
        }

        /* renamed from: v0.a.m.e.b.b$a$b  reason: collision with other inner class name */
        public final class RunnableC0247b implements Runnable {
            public final Throwable f;

            public RunnableC0247b(Throwable th) {
                this.f = th;
            }

            public void run() {
                try {
                    a.this.f.c(this.f);
                } finally {
                    a.this.i.f();
                }
            }
        }

        /* JADX WARN: Field signature parse error: f */
        public final class c implements Runnable {
            public final Object f;

            /* JADX WARN: Failed to parse method signature: (TT)V */
            public c(Object obj) {
                this.f = obj;
            }

            public void run() {
                a.this.f.d((Object) this.f);
            }
        }

        public a(f<? super T> fVar, long j2, TimeUnit timeUnit, g.b bVar, boolean z) {
            this.f = fVar;
            this.g = j2;
            this.h = timeUnit;
            this.i = bVar;
            this.j = z;
        }

        @Override // v0.a.f
        public void a() {
            this.i.c(new RunnableC0246a(), this.g, this.h);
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
            this.i.c(new RunnableC0247b(th), this.j ? this.g : 0, this.h);
        }

        @Override // v0.a.f
        public void d(T t) {
            this.i.c(new c(t), this.g, this.h);
        }

        @Override // v0.a.j.b
        public void f() {
            this.k.f();
            this.i.f();
        }
    }

    public b(e<T> eVar, long j2, TimeUnit timeUnit, g gVar, boolean z) {
        super(eVar);
        this.g = j2;
        this.h = timeUnit;
        this.i = gVar;
        this.j = z;
    }

    @Override // v0.a.d
    public void c(f<? super T> fVar) {
        v0.a.n.a aVar = this.j ? fVar : new v0.a.n.a(fVar);
        ((d) this.f).b(new a(aVar, this.g, this.h, this.i.a(), this.j));
    }
}
