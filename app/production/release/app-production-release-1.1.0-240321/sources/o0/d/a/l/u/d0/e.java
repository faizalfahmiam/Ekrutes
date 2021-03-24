package o0.d.a.l.u.d0;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import o0.d.a.j.a;
import o0.d.a.l.m;
import o0.d.a.l.u.d0.a;
import o0.d.a.l.u.d0.c;
import o0.d.a.l.u.f;

public class e implements a {
    public final k a;
    public final File b;
    public final long c;
    public final c d = new c();
    public a e;

    @Deprecated
    public e(File file, long j) {
        this.b = file;
        this.c = j;
        this.a = new k();
    }

    @Override // o0.d.a.l.u.d0.a
    public void a(m mVar, a.b bVar) {
        c.a aVar;
        String a2 = this.a.a(mVar);
        c cVar = this.d;
        synchronized (cVar) {
            aVar = cVar.a.get(a2);
            if (aVar == null) {
                c.b bVar2 = cVar.b;
                synchronized (bVar2.a) {
                    aVar = bVar2.a.poll();
                }
                if (aVar == null) {
                    aVar = new c.a();
                }
                cVar.a.put(a2, aVar);
            }
            aVar.b++;
        }
        aVar.a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + a2 + " for for Key: " + mVar);
            }
            try {
                o0.d.a.j.a c2 = c();
                if (c2.u(a2) == null) {
                    a.c i = c2.i(a2);
                    if (i != null) {
                        try {
                            f fVar = (f) bVar;
                            if (fVar.a.a(fVar.b, i.b(0), fVar.c)) {
                                o0.d.a.j.a.a(o0.d.a.j.a.this, i, true);
                                i.c = true;
                            }
                            if (!i.c) {
                                try {
                                    i.a();
                                } catch (IOException unused) {
                                }
                            }
                        } catch (Throwable th) {
                            if (!i.c) {
                                try {
                                    i.a();
                                } catch (IOException unused2) {
                                }
                            }
                            throw th;
                        }
                    } else {
                        throw new IllegalStateException("Had two simultaneous puts for: " + a2);
                    }
                }
            } catch (IOException e2) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e2);
                }
            }
        } finally {
            this.d.a(a2);
        }
    }

    @Override // o0.d.a.l.u.d0.a
    public File b(m mVar) {
        String a2 = this.a.a(mVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + a2 + " for for Key: " + mVar);
        }
        try {
            a.e u = c().u(a2);
            if (u != null) {
                return u.a[0];
            }
            return null;
        } catch (IOException e2) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e2);
            return null;
        }
    }

    public final synchronized o0.d.a.j.a c() {
        if (this.e == null) {
            this.e = o0.d.a.j.a.N(this.b, 1, 1, this.c);
        }
        return this.e;
    }
}
