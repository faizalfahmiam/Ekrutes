package b1.h0.a;

import b1.a0;
import v0.a.d;
import v0.a.f;

public final class b<T> extends d<a0<T>> {
    public final b1.b<T> f;

    public static final class a implements v0.a.j.b {
        public final b1.b<?> f;
        public volatile boolean g;

        public a(b1.b<?> bVar) {
            this.f = bVar;
        }

        @Override // v0.a.j.b
        public void f() {
            this.g = true;
            this.f.cancel();
        }
    }

    public b(b1.b<T> bVar) {
        this.f = bVar;
    }

    @Override // v0.a.d
    public void c(f<? super a0<T>> fVar) {
        boolean z;
        Throwable th;
        b1.b<T> l = this.f.l();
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
                m0.k.a.a.U2(th);
                if (z) {
                    m0.k.a.a.l2(th);
                } else if (!aVar.g) {
                    try {
                        fVar.c(th);
                    } catch (Throwable th4) {
                        m0.k.a.a.U2(th4);
                        m0.k.a.a.l2(new v0.a.k.a(th, th4));
                    }
                }
            }
        }
    }
}
