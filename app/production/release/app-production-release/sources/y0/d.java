package y0;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import n0.d0.g;
import n0.q;
import n0.v.n;
import y0.l0.d.e;
import y0.l0.k.g;
import y0.v;
import y0.y;
import z0.f;
import z0.h;
import z0.i;
import z0.j;
import z0.k;
import z0.l;
import z0.s;
import z0.t;
import z0.x;
import z0.z;

public final class d implements Closeable, Flushable {
    public final e f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;

    public static final class a extends h0 {
        public final i h;
        public final e.c i;
        public final String j;
        public final String k;

        /* renamed from: y0.d$a$a  reason: collision with other inner class name */
        public static final class C0253a extends l {
            public final /* synthetic */ a g;
            public final /* synthetic */ z h;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0253a(a aVar, z zVar, z zVar2) {
                super(zVar2);
                this.g = aVar;
                this.h = zVar;
            }

            @Override // java.io.Closeable, z0.z, z0.l, java.lang.AutoCloseable
            public void close() {
                this.g.i.close();
                this.f.close();
            }
        }

        public a(e.c cVar, String str, String str2) {
            this.i = cVar;
            this.j = str;
            this.k = str2;
            z zVar = cVar.h.get(1);
            this.h = n0.a.a.a.u0.m.o1.c.l(new C0253a(this, zVar, zVar));
        }

        @Override // y0.h0
        public long a() {
            String str = this.k;
            if (str != null) {
                byte[] bArr = y0.l0.c.a;
                try {
                    return Long.parseLong(str);
                } catch (NumberFormatException unused) {
                }
            }
            return -1;
        }

        @Override // y0.h0
        public y f() {
            String str = this.j;
            if (str == null) {
                return null;
            }
            y.a aVar = y.f;
            return y.a.b(str);
        }

        @Override // y0.h0
        public i g() {
            return this.h;
        }
    }

    public final class c implements y0.l0.d.c {
        public final x a;
        public final x b;
        public boolean c;
        public final e.a d;

        public static final class a extends k {
            public final /* synthetic */ c g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(c cVar, x xVar) {
                super(xVar);
                this.g = cVar;
            }

            @Override // java.io.Closeable, z0.x, z0.k, java.lang.AutoCloseable
            public void close() {
                synchronized (d.this) {
                    c cVar = this.g;
                    if (!cVar.c) {
                        cVar.c = true;
                        d.this.g++;
                        this.f.close();
                        this.g.d.b();
                    }
                }
            }
        }

        public c(e.a aVar) {
            this.d = aVar;
            x d2 = aVar.d(1);
            this.a = d2;
            this.b = new a(this, d2);
        }

        @Override // y0.l0.d.c
        public void a() {
            synchronized (d.this) {
                if (!this.c) {
                    this.c = true;
                    d.this.h++;
                    y0.l0.c.d(this.a);
                    try {
                        this.d.a();
                    } catch (IOException unused) {
                    }
                }
            }
        }
    }

    public d(File file, long j2) {
        if (file != null) {
            this.f = new e(y0.l0.j.b.a, file, 201105, 2, j2, y0.l0.e.c.h);
        } else {
            n0.z.c.i.f("directory");
            throw null;
        }
    }

    public static final String a(w wVar) {
        if (wVar != null) {
            return j.j.c(wVar.j).j("MD5").n();
        }
        n0.z.c.i.f("url");
        throw null;
    }

    public static final Set<String> g(v vVar) {
        int size = vVar.size();
        TreeSet treeSet = null;
        for (int i2 = 0; i2 < size; i2++) {
            if (g.e("Vary", vVar.g(i2), true)) {
                String i3 = vVar.i(i2);
                if (treeSet == null) {
                    Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                    n0.z.c.i.b(comparator, "java.lang.String.CASE_INSENSITIVE_ORDER");
                    treeSet = new TreeSet(comparator);
                }
                for (String str : g.y(i3, new char[]{','}, false, 0, 6)) {
                    if (str != null) {
                        treeSet.add(g.J(str).toString());
                    } else {
                        throw new q("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                }
                continue;
            }
        }
        return treeSet != null ? treeSet : n.f;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f.close();
    }

    public final void f(d0 d0Var) {
        if (d0Var != null) {
            e eVar = this.f;
            w wVar = d0Var.b;
            if (wVar != null) {
                String n = j.j.c(wVar.j).j("MD5").n();
                synchronized (eVar) {
                    if (n != null) {
                        eVar.i();
                        eVar.a();
                        eVar.Y(n);
                        e.b bVar = eVar.l.get(n);
                        if (bVar != null) {
                            n0.z.c.i.b(bVar, "lruEntries[key] ?: return false");
                            eVar.W(bVar);
                            if (eVar.j <= eVar.f) {
                                eVar.q = false;
                            }
                        }
                    } else {
                        n0.z.c.i.f("key");
                        throw null;
                    }
                }
                return;
            }
            n0.z.c.i.f("url");
            throw null;
        }
        n0.z.c.i.f("request");
        throw null;
    }

    @Override // java.io.Flushable
    public void flush() {
        this.f.flush();
    }

    public static final class b {
        public static final String k = "OkHttp-Sent-Millis";
        public static final String l = "OkHttp-Received-Millis";
        public final String a;
        public final v b;
        public final String c;
        public final b0 d;
        public final int e;
        public final String f;
        public final v g;
        public final u h;
        public final long i;
        public final long j;

        static {
            g.a aVar = y0.l0.k.g.c;
            Objects.requireNonNull(y0.l0.k.g.a);
            Objects.requireNonNull(y0.l0.k.g.a);
        }

        public b(g0 g0Var) {
            v vVar;
            this.a = g0Var.g.b.j;
            g0 g0Var2 = g0Var.n;
            if (g0Var2 != null) {
                v vVar2 = g0Var2.g.d;
                Set<String> g2 = d.g(g0Var.l);
                if (g2.isEmpty()) {
                    vVar = y0.l0.c.b;
                } else {
                    v.a aVar = new v.a();
                    int size = vVar2.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        String g3 = vVar2.g(i2);
                        if (g2.contains(g3)) {
                            aVar.a(g3, vVar2.i(i2));
                        }
                    }
                    vVar = aVar.d();
                }
                this.b = vVar;
                this.c = g0Var.g.c;
                this.d = g0Var.h;
                this.e = g0Var.j;
                this.f = g0Var.i;
                this.g = g0Var.l;
                this.h = g0Var.k;
                this.i = g0Var.q;
                this.j = g0Var.r;
                return;
            }
            n0.z.c.i.e();
            throw null;
        }

        public final List<Certificate> a(i iVar) {
            t tVar = (t) iVar;
            try {
                long g2 = tVar.g();
                String v = tVar.v();
                if (g2 >= 0 && g2 <= ((long) Integer.MAX_VALUE)) {
                    if (!(v.length() > 0)) {
                        int i2 = (int) g2;
                        if (i2 == -1) {
                            return n0.v.l.f;
                        }
                        try {
                            CertificateFactory instance = CertificateFactory.getInstance("X.509");
                            ArrayList arrayList = new ArrayList(i2);
                            for (int i3 = 0; i3 < i2; i3++) {
                                String v2 = tVar.v();
                                f fVar = new f();
                                j a2 = j.j.a(v2);
                                if (a2 != null) {
                                    fVar.i0(a2);
                                    arrayList.add(instance.generateCertificate(new f.a(fVar)));
                                } else {
                                    n0.z.c.i.e();
                                    throw null;
                                }
                            }
                            return arrayList;
                        } catch (CertificateException e2) {
                            throw new IOException(e2.getMessage());
                        }
                    }
                }
                throw new IOException("expected an int but was \"" + g2 + v + '\"');
            } catch (NumberFormatException e3) {
                throw new IOException(e3.getMessage());
            }
        }

        public final void b(h hVar, List<? extends Certificate> list) {
            try {
                s sVar = (s) hVar;
                sVar.P((long) list.size());
                sVar.y(10);
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    byte[] encoded = ((Certificate) list.get(i2)).getEncoded();
                    j.a aVar = j.j;
                    n0.z.c.i.b(encoded, "bytes");
                    sVar.O(j.a.d(aVar, encoded, 0, 0, 3).f()).y(10);
                }
            } catch (CertificateEncodingException e2) {
                throw new IOException(e2.getMessage());
            }
        }

        public final void c(e.a aVar) {
            h k2 = n0.a.a.a.u0.m.o1.c.k(aVar.d(0));
            s sVar = (s) k2;
            sVar.O(this.a).y(10);
            sVar.O(this.c).y(10);
            sVar.P((long) this.b.size());
            sVar.y(10);
            int size = this.b.size();
            for (int i2 = 0; i2 < size; i2++) {
                sVar.O(this.b.g(i2)).O(": ").O(this.b.i(i2)).y(10);
            }
            sVar.O(new y0.l0.g.j(this.d, this.e, this.f).toString()).y(10);
            sVar.P((long) (this.g.size() + 2));
            sVar.y(10);
            int size2 = this.g.size();
            for (int i3 = 0; i3 < size2; i3++) {
                sVar.O(this.g.g(i3)).O(": ").O(this.g.i(i3)).y(10);
            }
            sVar.O(k).O(": ").P(this.i).y(10);
            sVar.O(l).O(": ").P(this.j).y(10);
            if (n0.d0.g.C(this.a, "https://", false)) {
                sVar.y(10);
                u uVar = this.h;
                if (uVar != null) {
                    sVar.O(uVar.c.a).y(10);
                    b(k2, this.h.b());
                    b(k2, this.h.d);
                    sVar.O(this.h.b.f).y(10);
                } else {
                    n0.z.c.i.e();
                    throw null;
                }
            }
            sVar.close();
        }

        public b(z zVar) {
            u uVar = null;
            if (zVar != null) {
                try {
                    i l2 = n0.a.a.a.u0.m.o1.c.l(zVar);
                    t tVar = (t) l2;
                    this.a = tVar.v();
                    this.c = tVar.v();
                    v.a aVar = new v.a();
                    try {
                        long g2 = tVar.g();
                        String v = tVar.v();
                        long j2 = 0;
                        if (g2 >= 0) {
                            long j3 = (long) Integer.MAX_VALUE;
                            if (g2 <= j3) {
                                boolean z = false;
                                if (!(v.length() > 0)) {
                                    int i2 = (int) g2;
                                    for (int i3 = 0; i3 < i2; i3++) {
                                        aVar.b(tVar.v());
                                    }
                                    this.b = aVar.d();
                                    y0.l0.g.j a2 = y0.l0.g.j.a(tVar.v());
                                    this.d = a2.a;
                                    this.e = a2.b;
                                    this.f = a2.c;
                                    v.a aVar2 = new v.a();
                                    try {
                                        long g3 = tVar.g();
                                        String v2 = tVar.v();
                                        if (g3 >= 0 && g3 <= j3) {
                                            if (!(v2.length() > 0)) {
                                                int i4 = (int) g3;
                                                for (int i5 = 0; i5 < i4; i5++) {
                                                    aVar2.b(tVar.v());
                                                }
                                                String str = k;
                                                String e2 = aVar2.e(str);
                                                String str2 = l;
                                                String e3 = aVar2.e(str2);
                                                aVar2.f(str);
                                                aVar2.f(str2);
                                                this.i = e2 != null ? Long.parseLong(e2) : 0;
                                                this.j = e3 != null ? Long.parseLong(e3) : j2;
                                                this.g = aVar2.d();
                                                if (n0.d0.g.C(this.a, "https://", false)) {
                                                    String v3 = tVar.v();
                                                    if (!(v3.length() > 0 ? true : z)) {
                                                        uVar = u.f.b(!tVar.x() ? k0.m.a(tVar.v()) : k0.SSL_3_0, i.t.b(tVar.v()), a(l2), a(l2));
                                                    } else {
                                                        throw new IOException("expected \"\" but was \"" + v3 + '\"');
                                                    }
                                                }
                                                this.h = uVar;
                                                return;
                                            }
                                        }
                                        throw new IOException("expected an int but was \"" + g3 + v2 + '\"');
                                    } catch (NumberFormatException e4) {
                                        throw new IOException(e4.getMessage());
                                    }
                                }
                            }
                        }
                        throw new IOException("expected an int but was \"" + g2 + v + '\"');
                    } catch (NumberFormatException e5) {
                        throw new IOException(e5.getMessage());
                    }
                } finally {
                    zVar.close();
                }
            } else {
                n0.z.c.i.f("rawSource");
                throw null;
            }
        }
    }
}
