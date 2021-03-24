package m0.d.a.l.u;

import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import m0.d.a.l.m;
import m0.d.a.l.o;
import m0.d.a.l.s;
import m0.d.a.l.u.a;
import m0.d.a.l.u.d0.a;
import m0.d.a.l.u.d0.e;
import m0.d.a.l.u.d0.f;
import m0.d.a.l.u.d0.h;
import m0.d.a.l.u.d0.i;
import m0.d.a.l.u.i;
import m0.d.a.l.u.q;
import m0.d.a.p.g;
import m0.d.a.r.k.a;

public class l implements n, i.a, q.a {
    public static final boolean i = Log.isLoggable("Engine", 2);
    public final t a;
    public final p b;
    public final i c;
    public final b d;
    public final z e;
    public final c f;
    public final a g;
    public final a h;

    public static class a {
        public final i.d a;
        public final s0.h.i.c<i<?>> b = m0.d.a.r.k.a.a(150, new C0034a());
        public int c;

        /* renamed from: m0.d.a.l.u.l$a$a  reason: collision with other inner class name */
        public class C0034a implements a.b<i<?>> {
            public C0034a() {
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // m0.d.a.r.k.a.b
            public i<?> a() {
                a aVar = a.this;
                return new i(aVar.a, aVar.b);
            }
        }

        public a(i.d dVar) {
            this.a = dVar;
        }
    }

    public static class b {
        public final m0.d.a.l.u.e0.a a;
        public final m0.d.a.l.u.e0.a b;
        public final m0.d.a.l.u.e0.a c;
        public final m0.d.a.l.u.e0.a d;
        public final n e;
        public final q.a f;
        public final s0.h.i.c<m<?>> g = m0.d.a.r.k.a.a(150, new a());

        public class a implements a.b<m<?>> {
            public a() {
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // m0.d.a.r.k.a.b
            public m<?> a() {
                b bVar = b.this;
                return new m(bVar.a, bVar.b, bVar.c, bVar.d, bVar.e, bVar.f, bVar.g);
            }
        }

        public b(m0.d.a.l.u.e0.a aVar, m0.d.a.l.u.e0.a aVar2, m0.d.a.l.u.e0.a aVar3, m0.d.a.l.u.e0.a aVar4, n nVar, q.a aVar5) {
            this.a = aVar;
            this.b = aVar2;
            this.c = aVar3;
            this.d = aVar4;
            this.e = nVar;
            this.f = aVar5;
        }
    }

    public static class c implements i.d {
        public final a.AbstractC0030a a;
        public volatile m0.d.a.l.u.d0.a b;

        public c(a.AbstractC0030a aVar) {
            this.a = aVar;
        }

        public m0.d.a.l.u.d0.a a() {
            if (this.b == null) {
                synchronized (this) {
                    if (this.b == null) {
                        m0.d.a.l.u.d0.d dVar = (m0.d.a.l.u.d0.d) this.a;
                        f fVar = (f) dVar.b;
                        File cacheDir = fVar.a.getCacheDir();
                        e eVar = null;
                        if (cacheDir == null) {
                            cacheDir = null;
                        } else if (fVar.b != null) {
                            cacheDir = new File(cacheDir, fVar.b);
                        }
                        if (cacheDir != null) {
                            if (!cacheDir.mkdirs()) {
                                if (cacheDir.exists()) {
                                    if (!cacheDir.isDirectory()) {
                                    }
                                }
                            }
                            eVar = new e(cacheDir, dVar.a);
                        }
                        this.b = eVar;
                    }
                    if (this.b == null) {
                        this.b = new m0.d.a.l.u.d0.b();
                    }
                }
            }
            return this.b;
        }
    }

    public class d {
        public final m<?> a;
        public final m0.d.a.p.f b;

        public d(m0.d.a.p.f fVar, m<?> mVar) {
            this.b = fVar;
            this.a = mVar;
        }
    }

    public l(m0.d.a.l.u.d0.i iVar, a.AbstractC0030a aVar, m0.d.a.l.u.e0.a aVar2, m0.d.a.l.u.e0.a aVar3, m0.d.a.l.u.e0.a aVar4, m0.d.a.l.u.e0.a aVar5, boolean z) {
        this.c = iVar;
        c cVar = new c(aVar);
        this.f = cVar;
        a aVar6 = new a(z);
        this.h = aVar6;
        synchronized (this) {
            synchronized (aVar6) {
                aVar6.d = this;
            }
        }
        this.b = new p();
        this.a = new t();
        this.d = new b(aVar2, aVar3, aVar4, aVar5, this, this);
        this.g = new a(cVar);
        this.e = new z();
        ((h) iVar).d = this;
    }

    public static void d(String str, long j, m mVar) {
        StringBuilder v = m0.b.a.a.a.v(str, " in ");
        v.append(m0.d.a.r.f.a(j));
        v.append("ms, key: ");
        v.append(mVar);
        Log.v("Engine", v.toString());
    }

    @Override // m0.d.a.l.u.q.a
    public void a(m mVar, q<?> qVar) {
        a aVar = this.h;
        synchronized (aVar) {
            a.b remove = aVar.b.remove(mVar);
            if (remove != null) {
                remove.c = null;
                remove.clear();
            }
        }
        if (qVar.f) {
            w wVar = (w) ((h) this.c).d(mVar, qVar);
        } else {
            this.e.a(qVar, false);
        }
    }

    public <R> d b(m0.d.a.d dVar, Object obj, m mVar, int i2, int i3, Class<?> cls, Class<R> cls2, m0.d.a.e eVar, k kVar, Map<Class<?>, s<?>> map, boolean z, boolean z2, o oVar, boolean z3, boolean z4, boolean z5, boolean z6, m0.d.a.p.f fVar, Executor executor) {
        long j;
        if (i) {
            int i4 = m0.d.a.r.f.b;
            j = SystemClock.elapsedRealtimeNanos();
        } else {
            j = 0;
        }
        Objects.requireNonNull(this.b);
        o oVar2 = new o(obj, mVar, i2, i3, map, cls, cls2, oVar);
        synchronized (this) {
            q<?> c2 = c(oVar2, z3, j);
            if (c2 == null) {
                return g(dVar, obj, mVar, i2, i3, cls, cls2, eVar, kVar, map, z, z2, oVar, z3, z4, z5, z6, fVar, executor, oVar2, j);
            }
            ((g) fVar).o(c2, m0.d.a.l.a.MEMORY_CACHE);
            return null;
        }
    }

    public final q<?> c(o oVar, boolean z, long j) {
        q<?> qVar;
        Y remove;
        Y y;
        if (!z) {
            return null;
        }
        a aVar = this.h;
        synchronized (aVar) {
            a.b bVar = aVar.b.get(oVar);
            if (bVar == null) {
                qVar = null;
            } else {
                qVar = (q) bVar.get();
                if (qVar == null) {
                    aVar.b(bVar);
                }
            }
        }
        if (qVar != null) {
            qVar.a();
        }
        if (qVar != null) {
            if (i) {
                d("Loaded resource from active resources", j, oVar);
            }
            return qVar;
        }
        h hVar = (h) this.c;
        synchronized (hVar) {
            remove = hVar.a.remove(oVar);
            if (remove != null) {
                hVar.c -= (long) hVar.b(remove);
            }
        }
        Y y2 = remove;
        if (y2 == null) {
            y = null;
        } else {
            y = y2 instanceof q ? y2 : new q<>(y2, true, true, oVar, this);
        }
        if (y != null) {
            y.a();
            this.h.a(oVar, y);
        }
        if (y == null) {
            return null;
        }
        if (i) {
            d("Loaded resource from cache", j, oVar);
        }
        return y;
    }

    public synchronized void e(m<?> mVar, m mVar2, q<?> qVar) {
        if (qVar != null) {
            if (qVar.f) {
                this.h.a(mVar2, qVar);
            }
        }
        t tVar = this.a;
        Objects.requireNonNull(tVar);
        Map<m, m<?>> a2 = tVar.a(mVar.u);
        if (mVar.equals(a2.get(mVar2))) {
            a2.remove(mVar2);
        }
    }

    public void f(w<?> wVar) {
        if (wVar instanceof q) {
            ((q) wVar).e();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r23v0, resolved type: java.lang.Class<R> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00ec  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <R> m0.d.a.l.u.l.d g(m0.d.a.d r17, java.lang.Object r18, m0.d.a.l.m r19, int r20, int r21, java.lang.Class<?> r22, java.lang.Class<R> r23, m0.d.a.e r24, m0.d.a.l.u.k r25, java.util.Map<java.lang.Class<?>, m0.d.a.l.s<?>> r26, boolean r27, boolean r28, m0.d.a.l.o r29, boolean r30, boolean r31, boolean r32, boolean r33, m0.d.a.p.f r34, java.util.concurrent.Executor r35, m0.d.a.l.u.o r36, long r37) {
        /*
        // Method dump skipped, instructions count: 281
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.d.a.l.u.l.g(m0.d.a.d, java.lang.Object, m0.d.a.l.m, int, int, java.lang.Class, java.lang.Class, m0.d.a.e, m0.d.a.l.u.k, java.util.Map, boolean, boolean, m0.d.a.l.o, boolean, boolean, boolean, boolean, m0.d.a.p.f, java.util.concurrent.Executor, m0.d.a.l.u.o, long):m0.d.a.l.u.l$d");
    }
}
