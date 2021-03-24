package m0.d.a.l.u;

import java.util.Objects;
import m0.d.a.l.m;

public class q<Z> implements w<Z> {
    public final boolean f;
    public final boolean g;
    public final w<Z> h;
    public final a i;
    public final m j;
    public int k;
    public boolean l;

    public interface a {
        void a(m mVar, q<?> qVar);
    }

    public q(w<Z> wVar, boolean z, boolean z2, m mVar, a aVar) {
        Objects.requireNonNull(wVar, "Argument must not be null");
        this.h = wVar;
        this.f = z;
        this.g = z2;
        this.j = mVar;
        Objects.requireNonNull(aVar, "Argument must not be null");
        this.i = aVar;
    }

    public synchronized void a() {
        if (!this.l) {
            this.k++;
        } else {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
    }

    @Override // m0.d.a.l.u.w
    public int b() {
        return this.h.b();
    }

    @Override // m0.d.a.l.u.w
    public Class<Z> c() {
        return this.h.c();
    }

    @Override // m0.d.a.l.u.w
    public synchronized void d() {
        if (this.k > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        } else if (!this.l) {
            this.l = true;
            if (this.g) {
                this.h.d();
            }
        } else {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
    }

    public void e() {
        boolean z;
        synchronized (this) {
            int i2 = this.k;
            if (i2 > 0) {
                z = true;
                int i3 = i2 - 1;
                this.k = i3;
                if (i3 != 0) {
                    z = false;
                }
            } else {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
        }
        if (z) {
            this.i.a(this.j, this);
        }
    }

    @Override // m0.d.a.l.u.w
    public Z get() {
        return this.h.get();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f + ", listener=" + this.i + ", key=" + this.j + ", acquired=" + this.k + ", isRecycled=" + this.l + ", resource=" + this.h + '}';
    }
}
