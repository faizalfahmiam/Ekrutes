package m0.d.a.l.u;

import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import m0.d.a.l.m;
import m0.d.a.l.n;
import m0.d.a.l.o;
import m0.d.a.l.r;
import m0.d.a.l.t.e;
import m0.d.a.l.u.g;
import m0.d.a.l.u.j;
import m0.d.a.l.u.m;
import m0.d.a.r.k.a;
import m0.d.a.r.k.d;

public class i<R> implements g.a, Runnable, Comparable<i<?>>, a.d {
    public Object A;
    public Thread B;
    public m C;
    public m D;
    public Object E;
    public m0.d.a.l.a F;
    public m0.d.a.l.t.d<?> G;
    public volatile g H;
    public volatile boolean I;
    public volatile boolean J;
    public final h<R> f = new h<>();
    public final List<Throwable> g = new ArrayList();
    public final m0.d.a.r.k.d h = new d.b();
    public final d i;
    public final s0.h.i.c<i<?>> j;
    public final c<?> k = new c<>();
    public final e l = new e();
    public m0.d.a.d m;
    public m n;
    public m0.d.a.e o;
    public o p;
    public int q;
    public int r;
    public k s;
    public o t;
    public a<R> u;
    public int v;
    public g w;
    public f x;
    public long y;
    public boolean z;

    public interface a<R> {
    }

    public final class b<Z> implements j.a<Z> {
        public final m0.d.a.l.a a;

        public b(m0.d.a.l.a aVar) {
            this.a = aVar;
        }
    }

    public static class c<Z> {
        public m a;
        public r<Z> b;
        public v<Z> c;
    }

    public interface d {
    }

    public static class e {
        public boolean a;
        public boolean b;
        public boolean c;

        public final boolean a(boolean z) {
            return (this.c || z || this.b) && this.a;
        }
    }

    public enum f {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    public enum g {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    public i(d dVar, s0.h.i.c<i<?>> cVar) {
        this.i = dVar;
        this.j = cVar;
    }

    public final void A() {
        int ordinal = this.x.ordinal();
        if (ordinal == 0) {
            this.w = v(g.INITIALIZE);
            this.H = u();
        } else if (ordinal != 1) {
            if (ordinal == 2) {
                t();
                return;
            }
            StringBuilder s2 = m0.b.a.a.a.s("Unrecognized run reason: ");
            s2.append(this.x);
            throw new IllegalStateException(s2.toString());
        }
        z();
    }

    public final void B() {
        Throwable th;
        this.h.a();
        if (this.I) {
            if (this.g.isEmpty()) {
                th = null;
            } else {
                List<Throwable> list = this.g;
                th = list.get(list.size() - 1);
            }
            throw new IllegalStateException("Already notified", th);
        }
        this.I = true;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public int compareTo(i<?> iVar) {
        i<?> iVar2 = iVar;
        int ordinal = this.o.ordinal() - iVar2.o.ordinal();
        return ordinal == 0 ? this.v - iVar2.v : ordinal;
    }

    @Override // m0.d.a.l.u.g.a
    public void f() {
        this.x = f.SWITCH_TO_SOURCE_SERVICE;
        ((m) this.u).h(this);
    }

    @Override // m0.d.a.l.u.g.a
    public void j(m mVar, Exception exc, m0.d.a.l.t.d<?> dVar, m0.d.a.l.a aVar) {
        dVar.b();
        r rVar = new r("Fetching data failed", exc);
        Class<?> a2 = dVar.a();
        rVar.g = mVar;
        rVar.h = aVar;
        rVar.i = a2;
        this.g.add(rVar);
        if (Thread.currentThread() != this.B) {
            this.x = f.SWITCH_TO_SOURCE_SERVICE;
            ((m) this.u).h(this);
            return;
        }
        z();
    }

    @Override // m0.d.a.l.u.g.a
    public void l(m mVar, Object obj, m0.d.a.l.t.d<?> dVar, m0.d.a.l.a aVar, m mVar2) {
        this.C = mVar;
        this.E = obj;
        this.G = dVar;
        this.F = aVar;
        this.D = mVar2;
        if (Thread.currentThread() != this.B) {
            this.x = f.DECODE_DATA;
            ((m) this.u).h(this);
            return;
        }
        t();
    }

    @Override // m0.d.a.r.k.a.d
    public m0.d.a.r.k.d m() {
        return this.h;
    }

    public final <Data> w<R> n(m0.d.a.l.t.d<?> dVar, Data data, m0.d.a.l.a aVar) {
        if (data == null) {
            dVar.b();
            return null;
        }
        try {
            int i2 = m0.d.a.r.f.b;
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            w<R> p2 = p(data, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                w("Decoded result " + p2, elapsedRealtimeNanos, null);
            }
            return p2;
        } finally {
            dVar.b();
        }
    }

    public final <Data> w<R> p(Data data, m0.d.a.l.a aVar) {
        m0.d.a.l.t.e<Data> b2;
        u<Data, ?, R> d2 = this.f.d(data.getClass());
        o oVar = this.t;
        if (Build.VERSION.SDK_INT >= 26) {
            boolean z2 = aVar == m0.d.a.l.a.RESOURCE_DISK_CACHE || this.f.r;
            n<Boolean> nVar = m0.d.a.l.w.c.m.i;
            Boolean bool = (Boolean) oVar.c(nVar);
            if (bool == null || (bool.booleanValue() && !z2)) {
                oVar = new o();
                oVar.d(this.t);
                oVar.b.put(nVar, Boolean.valueOf(z2));
            }
        }
        m0.d.a.l.t.f fVar = this.m.b.e;
        synchronized (fVar) {
            e.a<?> aVar2 = fVar.a.get(data.getClass());
            if (aVar2 == null) {
                Iterator<e.a<?>> it = fVar.a.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    e.a<?> next = it.next();
                    if (next.a().isAssignableFrom(data.getClass())) {
                        aVar2 = next;
                        break;
                    }
                }
            }
            if (aVar2 == null) {
                aVar2 = m0.d.a.l.t.f.b;
            }
            b2 = aVar2.b(data);
        }
        try {
            return d2.a(b2, oVar, this.q, this.r, new b(aVar));
        } finally {
            b2.b();
        }
    }

    public void run() {
        m0.d.a.l.t.d<?> dVar = this.G;
        try {
            if (this.J) {
                x();
                if (dVar != null) {
                    dVar.b();
                    return;
                }
                return;
            }
            A();
            if (dVar != null) {
                dVar.b();
            }
        } catch (c e2) {
            throw e2;
        } catch (Throwable th) {
            if (dVar != null) {
                dVar.b();
            }
            throw th;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:16:0x0069 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r1v28. Raw type applied. Possible types: m0.d.a.l.u.w<R> */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Class<?>] */
    /* JADX WARN: Type inference failed for: r0v3, types: [m0.d.a.l.u.v] */
    /* JADX WARN: Type inference failed for: r0v9, types: [m0.d.a.l.u.v] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void t() {
        /*
        // Method dump skipped, instructions count: 354
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.d.a.l.u.i.t():void");
    }

    public final g u() {
        int ordinal = this.w.ordinal();
        if (ordinal == 1) {
            return new x(this.f, this);
        }
        if (ordinal == 2) {
            return new d(this.f, this);
        }
        if (ordinal == 3) {
            return new b0(this.f, this);
        }
        if (ordinal == 5) {
            return null;
        }
        StringBuilder s2 = m0.b.a.a.a.s("Unrecognized stage: ");
        s2.append(this.w);
        throw new IllegalStateException(s2.toString());
    }

    public final g v(g gVar) {
        g gVar2 = g.RESOURCE_CACHE;
        g gVar3 = g.DATA_CACHE;
        g gVar4 = g.FINISHED;
        int ordinal = gVar.ordinal();
        if (ordinal == 0) {
            return this.s.b() ? gVar2 : v(gVar2);
        }
        if (ordinal == 1) {
            return this.s.a() ? gVar3 : v(gVar3);
        }
        if (ordinal == 2) {
            return this.z ? gVar4 : g.SOURCE;
        }
        if (ordinal == 3 || ordinal == 5) {
            return gVar4;
        }
        throw new IllegalArgumentException("Unrecognized stage: " + gVar);
    }

    public final void w(String str, long j2, String str2) {
        StringBuilder v2 = m0.b.a.a.a.v(str, " in ");
        v2.append(m0.d.a.r.f.a(j2));
        v2.append(", load key: ");
        v2.append(this.p);
        v2.append(str2 != null ? m0.b.a.a.a.h(", ", str2) : BuildConfig.FLAVOR);
        v2.append(", thread: ");
        v2.append(Thread.currentThread().getName());
        Log.v("DecodeJob", v2.toString());
    }

    public final void x() {
        boolean a2;
        B();
        r rVar = new r("Failed to load resource", new ArrayList(this.g));
        m<?> mVar = (m) this.u;
        synchronized (mVar) {
            mVar.y = rVar;
        }
        synchronized (mVar) {
            mVar.g.a();
            if (mVar.C) {
                mVar.f();
            } else if (mVar.f.isEmpty()) {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            } else if (!mVar.z) {
                mVar.z = true;
                m mVar2 = mVar.q;
                m.e eVar = mVar.f;
                Objects.requireNonNull(eVar);
                ArrayList arrayList = new ArrayList(eVar.f);
                mVar.d(arrayList.size() + 1);
                ((l) mVar.k).e(mVar, mVar2, null);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    m.d dVar = (m.d) it.next();
                    dVar.b.execute(new m.a(dVar.a));
                }
                mVar.c();
            } else {
                throw new IllegalStateException("Already failed once");
            }
        }
        e eVar2 = this.l;
        synchronized (eVar2) {
            eVar2.c = true;
            a2 = eVar2.a(false);
        }
        if (a2) {
            y();
        }
    }

    public final void y() {
        e eVar = this.l;
        synchronized (eVar) {
            eVar.b = false;
            eVar.a = false;
            eVar.c = false;
        }
        c<?> cVar = this.k;
        cVar.a = null;
        cVar.b = null;
        cVar.c = null;
        h<R> hVar = this.f;
        hVar.c = null;
        hVar.d = null;
        hVar.n = null;
        hVar.g = null;
        hVar.k = null;
        hVar.i = null;
        hVar.o = null;
        hVar.j = null;
        hVar.p = null;
        hVar.a.clear();
        hVar.l = false;
        hVar.b.clear();
        hVar.m = false;
        this.I = false;
        this.m = null;
        this.n = null;
        this.t = null;
        this.o = null;
        this.p = null;
        this.u = null;
        this.w = null;
        this.H = null;
        this.B = null;
        this.C = null;
        this.E = null;
        this.F = null;
        this.G = null;
        this.y = 0;
        this.J = false;
        this.A = null;
        this.g.clear();
        this.j.a(this);
    }

    public final void z() {
        this.B = Thread.currentThread();
        int i2 = m0.d.a.r.f.b;
        this.y = SystemClock.elapsedRealtimeNanos();
        boolean z2 = false;
        while (!this.J && this.H != null && !(z2 = this.H.a())) {
            this.w = v(this.w);
            this.H = u();
            if (this.w == g.SOURCE) {
                this.x = f.SWITCH_TO_SOURCE_SERVICE;
                ((m) this.u).h(this);
                return;
            }
        }
        if ((this.w == g.FINISHED || this.J) && !z2) {
            x();
        }
    }
}
