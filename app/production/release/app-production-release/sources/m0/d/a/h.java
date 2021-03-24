package m0.d.a;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import m0.d.a.c;
import m0.d.a.l.u.k;
import m0.d.a.m.c;
import m0.d.a.m.f;
import m0.d.a.m.i;
import m0.d.a.m.j;
import m0.d.a.m.m;
import m0.d.a.m.n;
import m0.d.a.m.p;
import m0.d.a.p.d;
import m0.d.a.p.e;

public class h implements ComponentCallbacks2, i {
    public static final e q;
    public final b f;
    public final Context g;
    public final m0.d.a.m.h h;
    public final n i;
    public final m j;
    public final p k = new p();
    public final Runnable l;
    public final Handler m;
    public final c n;
    public final CopyOnWriteArrayList<d<Object>> o;
    public e p;

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            h hVar = h.this;
            hVar.h.a(hVar);
        }
    }

    public class b implements c.a {
        public final n a;

        public b(n nVar) {
            this.a = nVar;
        }
    }

    static {
        e eVar = (e) new e().d(Bitmap.class);
        eVar.y = true;
        q = eVar;
        ((e) new e().d(m0.d.a.l.w.g.c.class)).y = true;
        e eVar2 = (e) ((e) ((e) new e().e(k.b)).p(e.LOW)).t(true);
    }

    public h(b bVar, m0.d.a.m.h hVar, m mVar, Context context) {
        e eVar;
        n nVar = new n();
        m0.d.a.m.d dVar = bVar.l;
        a aVar = new a();
        this.l = aVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.m = handler;
        this.f = bVar;
        this.h = hVar;
        this.j = mVar;
        this.i = nVar;
        this.g = context;
        Context applicationContext = context.getApplicationContext();
        b bVar2 = new b(nVar);
        Objects.requireNonNull((f) dVar);
        boolean z = s0.h.c.a.a(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        c eVar2 = z ? new m0.d.a.m.e(applicationContext, bVar2) : new j();
        this.n = eVar2;
        if (m0.d.a.r.j.g()) {
            handler.post(aVar);
        } else {
            hVar.a(this);
        }
        hVar.a(eVar2);
        this.o = new CopyOnWriteArrayList<>(bVar.h.e);
        d dVar2 = bVar.h;
        synchronized (dVar2) {
            if (dVar2.j == null) {
                Objects.requireNonNull((c.a) dVar2.d);
                e eVar3 = new e();
                eVar3.y = true;
                dVar2.j = eVar3;
            }
            eVar = dVar2.j;
        }
        synchronized (this) {
            e eVar4 = (e) eVar.clone();
            if (eVar4.y) {
                if (!eVar4.A) {
                    throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
                }
            }
            eVar4.A = true;
            eVar4.y = true;
            this.p = eVar4;
        }
        synchronized (bVar.m) {
            if (!bVar.m.contains(this)) {
                bVar.m.add(this);
            } else {
                throw new IllegalStateException("Cannot register already registered manager");
            }
        }
    }

    @Override // m0.d.a.m.i
    public synchronized void d() {
        q();
        this.k.d();
    }

    @Override // m0.d.a.m.i
    public synchronized void i() {
        r();
        this.k.i();
    }

    @Override // m0.d.a.m.i
    public synchronized void k() {
        this.k.k();
        for (m0.d.a.p.h.h<?> hVar : m0.d.a.r.j.e(this.k.f)) {
            m(hVar);
        }
        this.k.f.clear();
        n nVar = this.i;
        Iterator it = ((ArrayList) m0.d.a.r.j.e(nVar.a)).iterator();
        while (it.hasNext()) {
            nVar.a((m0.d.a.p.b) it.next());
        }
        nVar.b.clear();
        this.h.b(this);
        this.h.b(this.n);
        this.m.removeCallbacks(this.l);
        b bVar = this.f;
        synchronized (bVar.m) {
            if (bVar.m.contains(this)) {
                bVar.m.remove(this);
            } else {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
        }
    }

    public g<Drawable> l() {
        return new g<>(this.f, this, Drawable.class, this.g);
    }

    public void m(m0.d.a.p.h.h<?> hVar) {
        boolean z;
        if (hVar != null) {
            boolean s = s(hVar);
            m0.d.a.p.b f2 = hVar.f();
            if (!s) {
                b bVar = this.f;
                synchronized (bVar.m) {
                    Iterator<h> it = bVar.m.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (it.next().s(hVar)) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                }
                if (!z && f2 != null) {
                    hVar.j(null);
                    f2.clear();
                }
            }
        }
    }

    public g<Drawable> n(Integer num) {
        PackageInfo packageInfo;
        g<Drawable> l2 = l();
        l2.K = num;
        l2.N = true;
        Context context = l2.F;
        int i2 = m0.d.a.q.a.d;
        ConcurrentMap<String, m0.d.a.l.m> concurrentMap = m0.d.a.q.b.a;
        String packageName = context.getPackageName();
        m0.d.a.l.m mVar = m0.d.a.q.b.a.get(packageName);
        if (mVar == null) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e) {
                StringBuilder s = m0.b.a.a.a.s("Cannot resolve info for");
                s.append(context.getPackageName());
                Log.e("AppVersionSignature", s.toString(), e);
                packageInfo = null;
            }
            m0.d.a.q.d dVar = new m0.d.a.q.d(packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString());
            mVar = m0.d.a.q.b.a.putIfAbsent(packageName, dVar);
            if (mVar == null) {
                mVar = dVar;
            }
        }
        return l2.b((e) new e().s(new m0.d.a.q.a(context.getResources().getConfiguration().uiMode & 48, mVar)));
    }

    public g<Drawable> o(Object obj) {
        g<Drawable> l2 = l();
        l2.K = obj;
        l2.N = true;
        return l2;
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onLowMemory() {
    }

    public void onTrimMemory(int i2) {
    }

    public g<Drawable> p(String str) {
        g<Drawable> l2 = l();
        l2.K = str;
        l2.N = true;
        return l2;
    }

    public synchronized void q() {
        n nVar = this.i;
        nVar.c = true;
        Iterator it = ((ArrayList) m0.d.a.r.j.e(nVar.a)).iterator();
        while (it.hasNext()) {
            m0.d.a.p.b bVar = (m0.d.a.p.b) it.next();
            if (bVar.isRunning()) {
                bVar.b();
                nVar.b.add(bVar);
            }
        }
    }

    public synchronized void r() {
        n nVar = this.i;
        nVar.c = false;
        Iterator it = ((ArrayList) m0.d.a.r.j.e(nVar.a)).iterator();
        while (it.hasNext()) {
            m0.d.a.p.b bVar = (m0.d.a.p.b) it.next();
            if (!bVar.d() && !bVar.isRunning()) {
                bVar.c();
            }
        }
        nVar.b.clear();
    }

    public synchronized boolean s(m0.d.a.p.h.h<?> hVar) {
        m0.d.a.p.b f2 = hVar.f();
        if (f2 == null) {
            return true;
        }
        if (!this.i.a(f2)) {
            return false;
        }
        this.k.f.remove(hVar);
        hVar.j(null);
        return true;
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.i + ", treeNode=" + this.j + "}";
    }
}
