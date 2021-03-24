package y0;

import com.karumi.dexter.BuildConfig;
import java.util.concurrent.atomic.AtomicInteger;
import n0.z.c.f;
import n0.z.c.i;
import y0.l0.f.l;

public final class c0 implements f {
    public l f;
    public boolean g;
    public final a0 h;
    public final d0 i;
    public final boolean j;

    public final class a implements Runnable {
        public volatile AtomicInteger f = new AtomicInteger(0);
        public final g g;

        public a(g gVar) {
            this.g = gVar;
        }

        public final String a() {
            return c0.this.i.b.e;
        }

        /* JADX WARNING: Removed duplicated region for block: B:20:0x0059 A[Catch:{ all -> 0x007c }] */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x0081  */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x00a1  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
            // Method dump skipped, instructions count: 204
            */
            throw new UnsupportedOperationException("Method not decompiled: y0.c0.a.run():void");
        }
    }

    public c0(a0 a0Var, d0 d0Var, boolean z, f fVar) {
        this.h = a0Var;
        this.i = d0Var;
        this.j = z;
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x00ad  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final y0.g0 b() {
        /*
        // Method dump skipped, instructions count: 189
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.c0.b():y0.g0");
    }

    public final String c() {
        StringBuilder sb = new StringBuilder();
        l lVar = this.f;
        if (lVar != null) {
            sb.append(lVar.f() ? "canceled " : BuildConfig.FLAVOR);
            sb.append(this.j ? "web socket" : "call");
            sb.append(" to ");
            sb.append(this.i.b.h());
            return sb.toString();
        }
        i.g("transmitter");
        throw null;
    }

    @Override // y0.f
    public void cancel() {
        l lVar = this.f;
        if (lVar != null) {
            lVar.c();
        } else {
            i.g("transmitter");
            throw null;
        }
    }

    @Override // java.lang.Object
    public Object clone() {
        a0 a0Var = this.h;
        d0 d0Var = this.i;
        boolean z = this.j;
        if (a0Var == null) {
            i.f("client");
            throw null;
        } else if (d0Var != null) {
            c0 c0Var = new c0(a0Var, d0Var, z, null);
            c0Var.f = new l(a0Var, c0Var);
            return c0Var;
        } else {
            i.f("originalRequest");
            throw null;
        }
    }

    @Override // y0.f
    public g0 f() {
        p pVar;
        synchronized (this) {
            if (!this.g) {
                this.g = true;
            } else {
                throw new IllegalStateException("Already Executed".toString());
            }
        }
        l lVar = this.f;
        if (lVar != null) {
            lVar.c.h();
            l lVar2 = this.f;
            if (lVar2 != null) {
                lVar2.b();
                try {
                    p pVar2 = this.h.f;
                    synchronized (pVar2) {
                        pVar2.d.add(this);
                    }
                    return b();
                } finally {
                    pVar = this.h.f;
                    pVar.b(pVar.d, this);
                }
            } else {
                i.g("transmitter");
                throw null;
            }
        } else {
            i.g("transmitter");
            throw null;
        }
    }

    @Override // y0.f
    public d0 h() {
        return this.i;
    }

    @Override // y0.f
    public boolean i() {
        l lVar = this.f;
        if (lVar != null) {
            return lVar.f();
        }
        i.g("transmitter");
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0047, code lost:
        r1 = r4;
     */
    @Override // y0.f
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void u(y0.g r7) {
        /*
        // Method dump skipped, instructions count: 137
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.c0.u(y0.g):void");
    }
}
