package m0.d.a.l.u;

import java.util.Objects;
import m0.d.a.r.k.a;
import m0.d.a.r.k.d;
import s0.h.i.c;

public final class v<Z> implements w<Z>, a.d {
    public static final c<v<?>> j = m0.d.a.r.k.a.a(20, new a());
    public final d f = new d.b();
    public w<Z> g;
    public boolean h;
    public boolean i;

    public class a implements a.b<v<?>> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // m0.d.a.r.k.a.b
        public v<?> a() {
            return new v();
        }
    }

    public static <Z> v<Z> a(w<Z> wVar) {
        v<Z> vVar = (v<Z>) j.b();
        Objects.requireNonNull(vVar, "Argument must not be null");
        vVar.i = false;
        vVar.h = true;
        vVar.g = wVar;
        return vVar;
    }

    @Override // m0.d.a.l.u.w
    public int b() {
        return this.g.b();
    }

    @Override // m0.d.a.l.u.w
    public Class<Z> c() {
        return this.g.c();
    }

    @Override // m0.d.a.l.u.w
    public synchronized void d() {
        this.f.a();
        this.i = true;
        if (!this.h) {
            this.g.d();
            this.g = null;
            j.a(this);
        }
    }

    public synchronized void e() {
        this.f.a();
        if (this.h) {
            this.h = false;
            if (this.i) {
                d();
            }
        } else {
            throw new IllegalStateException("Already unlocked");
        }
    }

    @Override // m0.d.a.l.u.w
    public Z get() {
        return this.g.get();
    }

    @Override // m0.d.a.r.k.a.d
    public d m() {
        return this.f;
    }
}
