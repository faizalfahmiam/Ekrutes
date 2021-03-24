package a1;

import a1.f;
import a1.l0.c;
import a1.l0.f.l;
import a1.l0.m.d;
import a1.s;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import p0.z.c.i;

public class a0 implements Cloneable, f.a {
    public static final List<b0> H = c.l(b0.HTTP_2, b0.HTTP_1_1);
    public static final List<l> I = c.l(l.g, l.h);
    public static final b J = new b(null);
    public final h A;
    public final a1.l0.m.c B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final p f;
    public final k g;
    public final List<x> h;
    public final List<x> i;
    public final s.b j;
    public final boolean k;
    public final c l;
    public final boolean m;
    public final boolean n;
    public final o o;
    public final d p;
    public final r q;
    public final Proxy r;
    public final ProxySelector s;
    public final c t;
    public final SocketFactory u;
    public final SSLSocketFactory v;
    public final X509TrustManager w;
    public final List<l> x;
    public final List<b0> y;
    public final HostnameVerifier z;

    public static final class a {
        public int A;
        public int B;
        public p a = new p();
        public k b = new k();
        public final List<x> c = new ArrayList();
        public final List<x> d = new ArrayList();
        public s.b e;
        public boolean f;
        public c g;
        public boolean h;
        public boolean i;
        public o j;
        public d k;
        public r l;
        public Proxy m;
        public ProxySelector n;
        public c o;
        public SocketFactory p;
        public SSLSocketFactory q;
        public X509TrustManager r;
        public List<l> s;
        public List<? extends b0> t;
        public HostnameVerifier u;
        public h v;
        public a1.l0.m.c w;
        public int x;
        public int y;
        public int z;

        public a() {
            s sVar = s.a;
            byte[] bArr = c.a;
            this.e = new a1.l0.a(sVar);
            this.f = true;
            c cVar = c.a;
            this.g = cVar;
            this.h = true;
            this.i = true;
            this.j = o.a;
            this.l = r.a;
            this.o = cVar;
            SocketFactory socketFactory = SocketFactory.getDefault();
            i.b(socketFactory, "SocketFactory.getDefault()");
            this.p = socketFactory;
            b bVar = a0.J;
            this.s = a0.I;
            this.t = a0.H;
            this.u = d.a;
            this.v = h.c;
            this.y = 10000;
            this.z = 10000;
            this.A = 10000;
        }
    }

    public static final class b {
        public b(p0.z.c.f fVar) {
        }
    }

    public a0() {
        this(new a());
    }

    /* JADX DEBUG: Type inference failed for r1v0. Raw type applied. Possible types: java.util.List<? extends a1.b0>, java.util.List<a1.b0> */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x004b, code lost:
        if (r0 != null) goto L_0x0050;
     */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00f5  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x010b  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0166  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public a0(a1.a0.a r7) {
        /*
        // Method dump skipped, instructions count: 364
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.a0.<init>(a1.a0$a):void");
    }

    @Override // a1.f.a
    public f b(d0 d0Var) {
        if (d0Var != null) {
            c0 c0Var = new c0(this, d0Var, false, null);
            c0Var.f = new l(this, c0Var);
            return c0Var;
        }
        i.f("request");
        throw null;
    }

    public a c() {
        a aVar = new a();
        aVar.a = this.f;
        aVar.b = this.g;
        p0.v.f.b(aVar.c, this.h);
        p0.v.f.b(aVar.d, this.i);
        aVar.e = this.j;
        aVar.f = this.k;
        aVar.g = this.l;
        aVar.h = this.m;
        aVar.i = this.n;
        aVar.j = this.o;
        aVar.k = this.p;
        aVar.l = this.q;
        aVar.m = this.r;
        aVar.n = this.s;
        aVar.o = this.t;
        aVar.p = this.u;
        aVar.q = this.v;
        aVar.r = this.w;
        aVar.s = this.x;
        aVar.t = this.y;
        aVar.u = this.z;
        aVar.v = this.A;
        aVar.w = this.B;
        aVar.x = this.C;
        aVar.y = this.D;
        aVar.z = this.E;
        aVar.A = this.F;
        aVar.B = this.G;
        return aVar;
    }

    @Override // java.lang.Object
    public Object clone() {
        return super.clone();
    }
}
