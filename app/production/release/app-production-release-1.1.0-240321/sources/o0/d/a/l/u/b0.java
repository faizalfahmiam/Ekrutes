package o0.d.a.l.u;

import android.os.SystemClock;
import android.util.Log;
import java.util.Collections;
import java.util.List;
import o0.d.a.l.a;
import o0.d.a.l.d;
import o0.d.a.l.m;
import o0.d.a.l.u.g;
import o0.d.a.l.v.n;
import o0.d.a.r.f;

public class b0 implements g, g.a {
    public final h<?> f;
    public final g.a g;
    public int h;
    public d i;
    public Object j;
    public volatile n.a<?> k;
    public e l;

    public b0(h<?> hVar, g.a aVar) {
        this.f = hVar;
        this.g = aVar;
    }

    /* JADX INFO: finally extract failed */
    @Override // o0.d.a.l.u.g
    public boolean a() {
        Object obj = this.j;
        if (obj != null) {
            this.j = null;
            int i2 = f.b;
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            try {
                d<X> e = this.f.e(obj);
                f fVar = new f(e, obj, this.f.i);
                m mVar = this.k.a;
                h<?> hVar = this.f;
                this.l = new e(mVar, hVar.n);
                hVar.b().a(this.l, fVar);
                if (Log.isLoggable("SourceGenerator", 2)) {
                    Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.l + ", data: " + obj + ", encoder: " + e + ", duration: " + f.a(elapsedRealtimeNanos));
                }
                this.k.c.b();
                this.i = new d(Collections.singletonList(this.k.a), this.f, this);
            } catch (Throwable th) {
                this.k.c.b();
                throw th;
            }
        }
        d dVar = this.i;
        if (dVar != null && dVar.a()) {
            return true;
        }
        this.i = null;
        this.k = null;
        boolean z = false;
        while (!z) {
            if (!(this.h < this.f.c().size())) {
                break;
            }
            List<n.a<?>> c = this.f.c();
            int i3 = this.h;
            this.h = i3 + 1;
            this.k = c.get(i3);
            if (this.k != null && (this.f.p.c(this.k.c.e()) || this.f.g(this.k.c.a()))) {
                this.k.c.f(this.f.o, new a0(this, this.k));
                z = true;
            }
        }
        return z;
    }

    @Override // o0.d.a.l.u.g
    public void cancel() {
        n.a<?> aVar = this.k;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // o0.d.a.l.u.g.a
    public void f() {
        throw new UnsupportedOperationException();
    }

    @Override // o0.d.a.l.u.g.a
    public void j(m mVar, Exception exc, o0.d.a.l.t.d<?> dVar, a aVar) {
        this.g.j(mVar, exc, dVar, this.k.c.e());
    }

    @Override // o0.d.a.l.u.g.a
    public void l(m mVar, Object obj, o0.d.a.l.t.d<?> dVar, a aVar, m mVar2) {
        this.g.l(mVar, obj, dVar, this.k.c.e(), mVar);
    }
}
