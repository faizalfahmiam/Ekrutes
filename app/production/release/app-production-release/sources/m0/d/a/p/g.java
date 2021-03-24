package m0.d.a.p;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.karumi.dexter.BuildConfig;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import m0.d.a.e;
import m0.d.a.l.u.l;
import m0.d.a.l.u.r;
import m0.d.a.l.u.w;
import m0.d.a.p.h.h;
import m0.d.a.p.i.c;
import m0.d.a.r.f;
import m0.d.a.r.j;
import m0.d.a.r.k.d;

public final class g<R> implements b, m0.d.a.p.h.g, f {
    public static final boolean D = Log.isLoggable("Request", 2);
    public int A;
    public boolean B;
    public RuntimeException C;
    public final String a;
    public final d b;
    public final Object c;
    public final d<R> d;
    public final c e;
    public final Context f;
    public final m0.d.a.d g;
    public final Object h;
    public final Class<R> i;
    public final a<?> j;
    public final int k;
    public final int l;
    public final e m;
    public final h<R> n;
    public final List<d<R>> o;
    public final c<? super R> p;
    public final Executor q;
    public w<R> r;
    public l.d s;
    public long t;
    public volatile l u;
    public a v;
    public Drawable w;
    public Drawable x;
    public Drawable y;
    public int z;

    public enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    public g(Context context, m0.d.a.d dVar, Object obj, Object obj2, Class<R> cls, a<?> aVar, int i2, int i3, e eVar, h<R> hVar, d<R> dVar2, List<d<R>> list, c cVar, l lVar, c<? super R> cVar2, Executor executor) {
        this.a = D ? String.valueOf(hashCode()) : null;
        this.b = new d.b();
        this.c = obj;
        this.f = context;
        this.g = dVar;
        this.h = obj2;
        this.i = cls;
        this.j = aVar;
        this.k = i2;
        this.l = i3;
        this.m = eVar;
        this.n = hVar;
        this.d = dVar2;
        this.o = list;
        this.e = cVar;
        this.u = lVar;
        this.p = cVar2;
        this.q = executor;
        this.v = a.PENDING;
        if (this.C == null && dVar.h) {
            this.C = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // m0.d.a.p.b
    public boolean a() {
        boolean z2;
        synchronized (this.c) {
            z2 = this.v == a.CLEARED;
        }
        return z2;
    }

    @Override // m0.d.a.p.b
    public void b() {
        synchronized (this.c) {
            if (isRunning()) {
                clear();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x0082  */
    @Override // m0.d.a.p.b
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c() {
        /*
        // Method dump skipped, instructions count: 182
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.d.a.p.g.c():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003b, code lost:
        if (r1 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x003d, code lost:
        r5.u.f(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return;
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x002f  */
    @Override // m0.d.a.p.b
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void clear() {
        /*
            r5 = this;
            java.lang.Object r0 = r5.c
            monitor-enter(r0)
            r5.f()     // Catch:{ all -> 0x0043 }
            m0.d.a.r.k.d r1 = r5.b     // Catch:{ all -> 0x0043 }
            r1.a()     // Catch:{ all -> 0x0043 }
            m0.d.a.p.g$a r1 = r5.v     // Catch:{ all -> 0x0043 }
            m0.d.a.p.g$a r2 = m0.d.a.p.g.a.CLEARED     // Catch:{ all -> 0x0043 }
            if (r1 != r2) goto L_0x0013
            monitor-exit(r0)     // Catch:{ all -> 0x0043 }
            return
        L_0x0013:
            r5.g()     // Catch:{ all -> 0x0043 }
            m0.d.a.l.u.w<R> r1 = r5.r     // Catch:{ all -> 0x0043 }
            r3 = 0
            if (r1 == 0) goto L_0x001e
            r5.r = r3     // Catch:{ all -> 0x0043 }
            goto L_0x001f
        L_0x001e:
            r1 = r3
        L_0x001f:
            m0.d.a.p.c r3 = r5.e     // Catch:{ all -> 0x0043 }
            if (r3 == 0) goto L_0x002c
            boolean r3 = r3.g(r5)     // Catch:{ all -> 0x0043 }
            if (r3 == 0) goto L_0x002a
            goto L_0x002c
        L_0x002a:
            r3 = 0
            goto L_0x002d
        L_0x002c:
            r3 = 1
        L_0x002d:
            if (r3 == 0) goto L_0x0038
            m0.d.a.p.h.h<R> r3 = r5.n     // Catch:{ all -> 0x0043 }
            android.graphics.drawable.Drawable r4 = r5.i()     // Catch:{ all -> 0x0043 }
            r3.g(r4)     // Catch:{ all -> 0x0043 }
        L_0x0038:
            r5.v = r2     // Catch:{ all -> 0x0043 }
            monitor-exit(r0)     // Catch:{ all -> 0x0043 }
            if (r1 == 0) goto L_0x0042
            m0.d.a.l.u.l r0 = r5.u
            r0.f(r1)
        L_0x0042:
            return
        L_0x0043:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.d.a.p.g.clear():void");
    }

    @Override // m0.d.a.p.b
    public boolean d() {
        boolean z2;
        synchronized (this.c) {
            z2 = this.v == a.COMPLETE;
        }
        return z2;
    }

    @Override // m0.d.a.p.h.g
    public void e(int i2, int i3) {
        Object obj;
        Throwable th;
        int i4;
        int i5 = i2;
        this.b.a();
        Object obj2 = this.c;
        synchronized (obj2) {
            try {
                boolean z2 = D;
                if (z2) {
                    m("Got onSizeReady in " + f.a(this.t));
                }
                if (this.v == a.WAITING_FOR_SIZE) {
                    a aVar = a.RUNNING;
                    this.v = aVar;
                    float f2 = this.j.g;
                    if (i5 != Integer.MIN_VALUE) {
                        i5 = Math.round(((float) i5) * f2);
                    }
                    this.z = i5;
                    if (i3 == Integer.MIN_VALUE) {
                        i4 = i3;
                    } else {
                        i4 = Math.round(f2 * ((float) i3));
                    }
                    this.A = i4;
                    if (z2) {
                        m("finished setup for calling load in " + f.a(this.t));
                    }
                    l lVar = this.u;
                    m0.d.a.d dVar = this.g;
                    Object obj3 = this.h;
                    a<?> aVar2 = this.j;
                    try {
                        obj = obj2;
                    } catch (Throwable th2) {
                        th = th2;
                        obj = obj2;
                        while (true) {
                            try {
                                break;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        throw th;
                    }
                    try {
                    } catch (Throwable th4) {
                        th = th4;
                        while (true) {
                            break;
                        }
                        throw th;
                    }
                    try {
                        this.s = lVar.b(dVar, obj3, aVar2.q, this.z, this.A, aVar2.x, this.i, this.m, aVar2.h, aVar2.w, aVar2.r, aVar2.D, aVar2.v, aVar2.n, aVar2.B, aVar2.E, aVar2.C, this, this.q);
                        if (this.v != aVar) {
                            this.s = null;
                        }
                        if (z2) {
                            m("finished onSizeReady in " + f.a(this.t));
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        while (true) {
                            break;
                        }
                        throw th;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                obj = obj2;
                while (true) {
                    break;
                }
                throw th;
            }
        }
    }

    public final void f() {
        if (this.B) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    public final void g() {
        f();
        this.b.a();
        this.n.a(this);
        l.d dVar = this.s;
        if (dVar != null) {
            synchronized (l.this) {
                dVar.a.g(dVar.b);
            }
            this.s = null;
        }
    }

    public final Drawable h() {
        int i2;
        if (this.y == null) {
            a<?> aVar = this.j;
            Drawable drawable = aVar.t;
            this.y = drawable;
            if (drawable == null && (i2 = aVar.u) > 0) {
                this.y = l(i2);
            }
        }
        return this.y;
    }

    public final Drawable i() {
        int i2;
        if (this.x == null) {
            a<?> aVar = this.j;
            Drawable drawable = aVar.l;
            this.x = drawable;
            if (drawable == null && (i2 = aVar.m) > 0) {
                this.x = l(i2);
            }
        }
        return this.x;
    }

    @Override // m0.d.a.p.b
    public boolean isRunning() {
        boolean z2;
        synchronized (this.c) {
            a aVar = this.v;
            if (aVar != a.RUNNING) {
                if (aVar != a.WAITING_FOR_SIZE) {
                    z2 = false;
                }
            }
            z2 = true;
        }
        return z2;
    }

    public boolean j(b bVar) {
        int i2;
        int i3;
        Object obj;
        Class<R> cls;
        a<?> aVar;
        e eVar;
        int size;
        int i4;
        int i5;
        Object obj2;
        Class<R> cls2;
        a<?> aVar2;
        e eVar2;
        int size2;
        if (!(bVar instanceof g)) {
            return false;
        }
        synchronized (this.c) {
            i2 = this.k;
            i3 = this.l;
            obj = this.h;
            cls = this.i;
            aVar = this.j;
            eVar = this.m;
            List<d<R>> list = this.o;
            size = list != null ? list.size() : 0;
        }
        g gVar = (g) bVar;
        synchronized (gVar.c) {
            i4 = gVar.k;
            i5 = gVar.l;
            obj2 = gVar.h;
            cls2 = gVar.i;
            aVar2 = gVar.j;
            eVar2 = gVar.m;
            List<d<R>> list2 = gVar.o;
            size2 = list2 != null ? list2.size() : 0;
        }
        if (i2 == i4 && i3 == i5) {
            char[] cArr = j.a;
            return (obj == null ? obj2 == null : obj instanceof m0.d.a.l.v.l ? ((m0.d.a.l.v.l) obj).a(obj2) : obj.equals(obj2)) && cls.equals(cls2) && aVar.equals(aVar2) && eVar == eVar2 && size == size2;
        }
    }

    public final boolean k() {
        c cVar = this.e;
        return cVar == null || !cVar.e().b();
    }

    public final Drawable l(int i2) {
        Resources.Theme theme = this.j.z;
        if (theme == null) {
            theme = this.f.getTheme();
        }
        m0.d.a.d dVar = this.g;
        return m0.d.a.l.w.e.a.a(dVar, dVar, i2, theme);
    }

    public final void m(String str) {
        StringBuilder v2 = m0.b.a.a.a.v(str, " this: ");
        v2.append(this.a);
        Log.v("Request", v2.toString());
    }

    /* JADX INFO: finally extract failed */
    public final void n(r rVar, int i2) {
        boolean z2;
        this.b.a();
        synchronized (this.c) {
            Objects.requireNonNull(rVar);
            int i3 = this.g.i;
            if (i3 <= i2) {
                Log.w("Glide", "Load failed for " + this.h + " with size [" + this.z + "x" + this.A + "]", rVar);
                if (i3 <= 4) {
                    rVar.e("Glide");
                }
            }
            this.s = null;
            this.v = a.FAILED;
            boolean z3 = true;
            this.B = true;
            try {
                List<d<R>> list = this.o;
                if (list != null) {
                    z2 = false;
                    for (d<R> dVar : list) {
                        z2 |= dVar.b(rVar, this.h, this.n, k());
                    }
                } else {
                    z2 = false;
                }
                d<R> dVar2 = this.d;
                if (dVar2 == null || !dVar2.b(rVar, this.h, this.n, k())) {
                    z3 = false;
                }
                if (!z2 && !z3) {
                    q();
                }
                this.B = false;
                c cVar = this.e;
                if (cVar != null) {
                    cVar.a(this);
                }
            } catch (Throwable th) {
                this.B = false;
                throw th;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: m0.d.a.p.g<R> */
    /* JADX WARN: Multi-variable type inference failed */
    public void o(w<?> wVar, m0.d.a.l.a aVar) {
        Throwable th;
        this.b.a();
        try {
            synchronized (this.c) {
                try {
                    this.s = null;
                    if (wVar == null) {
                        n(new r("Expected to receive a Resource<R> with an object of " + this.i + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = wVar.get();
                    if (obj != null) {
                        if (this.i.isAssignableFrom(obj.getClass())) {
                            c cVar = this.e;
                            if (!(cVar == null || cVar.d(this))) {
                                try {
                                    this.r = null;
                                    this.v = a.COMPLETE;
                                    this.u.f(wVar);
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            } else {
                                p(wVar, obj, aVar);
                                return;
                            }
                        }
                    }
                    this.r = null;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Expected to receive an object of ");
                    sb.append(this.i);
                    sb.append(" but instead got ");
                    sb.append(obj != null ? obj.getClass() : BuildConfig.FLAVOR);
                    sb.append("{");
                    sb.append(obj);
                    sb.append("} inside Resource{");
                    sb.append(wVar);
                    sb.append("}.");
                    sb.append(obj != null ? BuildConfig.FLAVOR : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                    n(new r(sb.toString()), 5);
                    this.u.f(wVar);
                } catch (Throwable th3) {
                    th = th3;
                    throw th;
                }
            }
        } catch (Throwable th4) {
            if (0 != 0) {
                this.u.f(null);
            }
            throw th4;
        }
    }

    /* JADX INFO: finally extract failed */
    public final void p(w<R> wVar, R r2, m0.d.a.l.a aVar) {
        boolean z2;
        boolean k2 = k();
        this.v = a.COMPLETE;
        this.r = wVar;
        if (this.g.i <= 3) {
            StringBuilder s2 = m0.b.a.a.a.s("Finished loading ");
            s2.append(r2.getClass().getSimpleName());
            s2.append(" from ");
            s2.append(aVar);
            s2.append(" for ");
            s2.append(this.h);
            s2.append(" with size [");
            s2.append(this.z);
            s2.append("x");
            s2.append(this.A);
            s2.append("] in ");
            s2.append(f.a(this.t));
            s2.append(" ms");
            Log.d("Glide", s2.toString());
        }
        boolean z3 = true;
        this.B = true;
        try {
            List<d<R>> list = this.o;
            if (list != null) {
                z2 = false;
                for (d<R> dVar : list) {
                    z2 |= dVar.a(r2, this.h, this.n, aVar, k2);
                }
            } else {
                z2 = false;
            }
            d<R> dVar2 = this.d;
            if (dVar2 == null || !dVar2.a(r2, this.h, this.n, aVar, k2)) {
                z3 = false;
            }
            if (!z3 && !z2) {
                Objects.requireNonNull(this.p);
                this.n.b(r2, m0.d.a.p.i.a.a);
            }
            this.B = false;
            c cVar = this.e;
            if (cVar != null) {
                cVar.f(this);
            }
        } catch (Throwable th) {
            this.B = false;
            throw th;
        }
    }

    public final void q() {
        int i2;
        c cVar = this.e;
        if (cVar == null || cVar.c(this)) {
            Drawable drawable = null;
            if (this.h == null) {
                drawable = h();
            }
            if (drawable == null) {
                if (this.w == null) {
                    a<?> aVar = this.j;
                    Drawable drawable2 = aVar.j;
                    this.w = drawable2;
                    if (drawable2 == null && (i2 = aVar.k) > 0) {
                        this.w = l(i2);
                    }
                }
                drawable = this.w;
            }
            if (drawable == null) {
                drawable = i();
            }
            this.n.c(drawable);
        }
    }
}
