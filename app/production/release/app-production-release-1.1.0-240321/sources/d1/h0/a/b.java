package d1.h0.a;

import d1.a0;
import x0.a.d;
import x0.a.f;

public final class b<T> extends d<a0<T>> {
    public final d1.b<T> f;

    public static final class a implements x0.a.j.b {
        public final d1.b<?> f;
        public volatile boolean g;

        public a(d1.b<?> bVar) {
            this.f = bVar;
        }

        @Override // x0.a.j.b
        public void f() {
            this.g = true;
            this.f.cancel();
        }
    }

    public b(d1.b<T> bVar) {
        this.f = bVar;
    }

    @Override // x0.a.d
    public void c(f<? super a0<T>> fVar) {
        boolean z;
        Throwable th;
        d1.b<T> l = this.f.l();
        a aVar = new a(l);
        fVar.b(aVar);
        if (!aVar.g) {
            try {
                a0<T> f2 = l.f();
                if (!aVar.g) {
                    fVar.d(f2);
                }
                if (!aVar.g) {
                    try {
                        fVar.a();
                    } catch (Throwable th2) {
                        th = th2;
                        z = true;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                z = false;
                o0.k.a.a.U2(th);
                if (z) {
                    o0.k.a.a.l2(th);
                } else if (!aVar.g) {
                    try {
                        fVar.c(th);
                    } catch (Throwable th4) {
                        o0.k.a.a.U2(th4);
                        o0.k.a.a.l2(new x0.a.k.a(th, th4));
                    }
                }
            }
        }
    }
}
