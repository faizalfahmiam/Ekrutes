package a1.l0.h;

import a1.a0;
import a1.d0;
import a1.g0;
import a1.j0;
import a1.l0.f.g;
import a1.l0.g.j;
import a1.o;
import a1.v;
import a1.w;
import b1.h;
import b1.i;
import b1.m;
import b1.x;
import b1.z;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p0.q;

public final class a implements a1.l0.g.d {
    public int a;
    public long b;
    public v c;
    public final a0 d;
    public final g e;
    public final i f;
    public final h g;

    /* renamed from: a1.l0.h.a$a  reason: collision with other inner class name */
    public abstract class AbstractC0006a implements z {
        public final m f;
        public boolean g;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public AbstractC0006a() {
            this.f = new m(a.this.f.d());
        }

        @Override // b1.z
        public long H(b1.f fVar, long j) {
            try {
                return a.this.f.H(fVar, j);
            } catch (IOException e) {
                g gVar = a.this.e;
                if (gVar == null) {
                    p0.z.c.i.e();
                    throw null;
                }
                gVar.h();
                a();
                throw e;
            }
        }

        public final void a() {
            a aVar = a.this;
            int i = aVar.a;
            if (i != 6) {
                if (i == 5) {
                    a.i(aVar, this.f);
                    a.this.a = 6;
                    return;
                }
                StringBuilder s = o0.b.a.a.a.s("state: ");
                s.append(a.this.a);
                throw new IllegalStateException(s.toString());
            }
        }

        @Override // b1.z
        public b1.a0 d() {
            return this.f;
        }
    }

    public final class b implements x {
        public final m f;
        public boolean g;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
            this.f = new m(a.this.g.d());
        }

        @Override // b1.x, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (!this.g) {
                this.g = true;
                a.this.g.O("0\r\n\r\n");
                a.i(a.this, this.f);
                a.this.a = 3;
            }
        }

        @Override // b1.x
        public b1.a0 d() {
            return this.f;
        }

        @Override // b1.x, java.io.Flushable
        public synchronized void flush() {
            if (!this.g) {
                a.this.g.flush();
            }
        }

        @Override // b1.x
        public void k(b1.f fVar, long j) {
            if (fVar == null) {
                p0.z.c.i.f("source");
                throw null;
            } else if (!(!this.g)) {
                throw new IllegalStateException("closed".toString());
            } else if (j != 0) {
                a.this.g.o(j);
                a.this.g.O("\r\n");
                a.this.g.k(fVar, j);
                a.this.g.O("\r\n");
            }
        }
    }

    public final class c extends AbstractC0006a {
        public long i;
        public boolean j;
        public final w k;
        public final /* synthetic */ a l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(a aVar, w wVar) {
            super();
            if (wVar != null) {
                this.l = aVar;
                this.k = wVar;
                this.i = -1;
                this.j = true;
                return;
            }
            p0.z.c.i.f("url");
            throw null;
        }

        @Override // b1.z, a1.l0.h.a.AbstractC0006a
        public long H(b1.f fVar, long j2) {
            if (fVar != null) {
                boolean z = true;
                if (!(j2 >= 0)) {
                    throw new IllegalArgumentException(o0.b.a.a.a.e("byteCount < 0: ", j2).toString());
                } else if (!(!this.g)) {
                    throw new IllegalStateException("closed".toString());
                } else if (!this.j) {
                    return -1;
                } else {
                    long j3 = this.i;
                    if (j3 == 0 || j3 == -1) {
                        if (j3 != -1) {
                            this.l.f.v();
                        }
                        try {
                            this.i = this.l.f.Q();
                            String v = this.l.f.v();
                            if (v != null) {
                                String obj = p0.d0.g.J(v).toString();
                                if (this.i >= 0) {
                                    if (obj.length() <= 0) {
                                        z = false;
                                    }
                                    if (!z || p0.d0.g.C(obj, ";", false)) {
                                        if (this.i == 0) {
                                            this.j = false;
                                            a aVar = this.l;
                                            aVar.c = aVar.l();
                                            a aVar2 = this.l;
                                            a0 a0Var = aVar2.d;
                                            if (a0Var != null) {
                                                o oVar = a0Var.o;
                                                w wVar = this.k;
                                                v vVar = aVar2.c;
                                                if (vVar != null) {
                                                    a1.l0.g.e.b(oVar, wVar, vVar);
                                                    a();
                                                } else {
                                                    p0.z.c.i.e();
                                                    throw null;
                                                }
                                            } else {
                                                p0.z.c.i.e();
                                                throw null;
                                            }
                                        }
                                        if (!this.j) {
                                            return -1;
                                        }
                                    }
                                }
                                throw new ProtocolException("expected chunk size and optional extensions" + " but was \"" + this.i + obj + '\"');
                            }
                            throw new q("null cannot be cast to non-null type kotlin.CharSequence");
                        } catch (NumberFormatException e) {
                            throw new ProtocolException(e.getMessage());
                        }
                    }
                    long H = super.H(fVar, Math.min(j2, this.i));
                    if (H == -1) {
                        g gVar = this.l.e;
                        if (gVar == null) {
                            p0.z.c.i.e();
                            throw null;
                        }
                        gVar.h();
                        ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                        a();
                        throw protocolException;
                    }
                    this.i -= H;
                    return H;
                }
            } else {
                p0.z.c.i.f("sink");
                throw null;
            }
        }

        @Override // b1.z, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.g) {
                if (this.j && !a1.l0.c.h(this, 100, TimeUnit.MILLISECONDS)) {
                    g gVar = this.l.e;
                    if (gVar != null) {
                        gVar.h();
                        a();
                    } else {
                        p0.z.c.i.e();
                        throw null;
                    }
                }
                this.g = true;
            }
        }
    }

    public final class d extends AbstractC0006a {
        public long i;

        public d(long j2) {
            super();
            this.i = j2;
            if (j2 == 0) {
                a();
            }
        }

        @Override // b1.z, a1.l0.h.a.AbstractC0006a
        public long H(b1.f fVar, long j2) {
            if (fVar != null) {
                if (!(j2 >= 0)) {
                    throw new IllegalArgumentException(o0.b.a.a.a.e("byteCount < 0: ", j2).toString());
                } else if (!this.g) {
                    long j3 = this.i;
                    if (j3 == 0) {
                        return -1;
                    }
                    long H = super.H(fVar, Math.min(j3, j2));
                    if (H == -1) {
                        g gVar = a.this.e;
                        if (gVar == null) {
                            p0.z.c.i.e();
                            throw null;
                        }
                        gVar.h();
                        ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                        a();
                        throw protocolException;
                    }
                    long j4 = this.i - H;
                    this.i = j4;
                    if (j4 == 0) {
                        a();
                    }
                    return H;
                } else {
                    throw new IllegalStateException("closed".toString());
                }
            } else {
                p0.z.c.i.f("sink");
                throw null;
            }
        }

        @Override // b1.z, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.g) {
                if (this.i != 0 && !a1.l0.c.h(this, 100, TimeUnit.MILLISECONDS)) {
                    g gVar = a.this.e;
                    if (gVar != null) {
                        gVar.h();
                        a();
                    } else {
                        p0.z.c.i.e();
                        throw null;
                    }
                }
                this.g = true;
            }
        }
    }

    public final class e implements x {
        public final m f;
        public boolean g;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public e() {
            this.f = new m(a.this.g.d());
        }

        @Override // b1.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.g) {
                this.g = true;
                a.i(a.this, this.f);
                a.this.a = 3;
            }
        }

        @Override // b1.x
        public b1.a0 d() {
            return this.f;
        }

        @Override // b1.x, java.io.Flushable
        public void flush() {
            if (!this.g) {
                a.this.g.flush();
            }
        }

        @Override // b1.x
        public void k(b1.f fVar, long j) {
            if (fVar == null) {
                p0.z.c.i.f("source");
                throw null;
            } else if (!this.g) {
                a1.l0.c.c(fVar.g, 0, j);
                a.this.g.k(fVar, j);
            } else {
                throw new IllegalStateException("closed".toString());
            }
        }
    }

    public final class f extends AbstractC0006a {
        public boolean i;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public f(a aVar) {
            super();
        }

        @Override // b1.z, a1.l0.h.a.AbstractC0006a
        public long H(b1.f fVar, long j) {
            if (fVar != null) {
                if (!(j >= 0)) {
                    throw new IllegalArgumentException(o0.b.a.a.a.e("byteCount < 0: ", j).toString());
                } else if (!(!this.g)) {
                    throw new IllegalStateException("closed".toString());
                } else if (this.i) {
                    return -1;
                } else {
                    long H = super.H(fVar, j);
                    if (H != -1) {
                        return H;
                    }
                    this.i = true;
                    a();
                    return -1;
                }
            } else {
                p0.z.c.i.f("sink");
                throw null;
            }
        }

        @Override // b1.z, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.g) {
                if (!this.i) {
                    a();
                }
                this.g = true;
            }
        }
    }

    public a(a0 a0Var, g gVar, i iVar, h hVar) {
        if (iVar == null) {
            p0.z.c.i.f("source");
            throw null;
        } else if (hVar != null) {
            this.d = a0Var;
            this.e = gVar;
            this.f = iVar;
            this.g = hVar;
            this.b = (long) 262144;
        } else {
            p0.z.c.i.f("sink");
            throw null;
        }
    }

    public static final void i(a aVar, m mVar) {
        Objects.requireNonNull(aVar);
        b1.a0 a0Var = mVar.e;
        mVar.e = b1.a0.d;
        a0Var.a();
        a0Var.b();
    }

    @Override // a1.l0.g.d
    public void a() {
        this.g.flush();
    }

    @Override // a1.l0.g.d
    public void b(d0 d0Var) {
        g gVar = this.e;
        if (gVar != null) {
            Proxy.Type type = gVar.q.b.type();
            p0.z.c.i.b(type, "realConnection!!.route().proxy.type()");
            StringBuilder sb = new StringBuilder();
            sb.append(d0Var.c);
            sb.append(' ');
            w wVar = d0Var.b;
            if (!wVar.a && type == Proxy.Type.HTTP) {
                sb.append(wVar);
            } else {
                String b2 = wVar.b();
                String d2 = wVar.d();
                if (d2 != null) {
                    b2 = o0.b.a.a.a.L(b2, '?', d2);
                }
                sb.append(b2);
            }
            sb.append(" HTTP/1.1");
            String sb2 = sb.toString();
            p0.z.c.i.b(sb2, "StringBuilder().apply(builderAction).toString()");
            m(d0Var.d, sb2);
            return;
        }
        p0.z.c.i.e();
        throw null;
    }

    @Override // a1.l0.g.d
    public void c() {
        this.g.flush();
    }

    @Override // a1.l0.g.d
    public void cancel() {
        Socket socket;
        g gVar = this.e;
        if (gVar != null && (socket = gVar.b) != null) {
            a1.l0.c.e(socket);
        }
    }

    @Override // a1.l0.g.d
    public long d(g0 g0Var) {
        if (!a1.l0.g.e.a(g0Var)) {
            return 0;
        }
        if (p0.d0.g.e("chunked", g0.f(g0Var, "Transfer-Encoding", null, 2), true)) {
            return -1;
        }
        return a1.l0.c.k(g0Var);
    }

    @Override // a1.l0.g.d
    public z e(g0 g0Var) {
        if (!a1.l0.g.e.a(g0Var)) {
            return j(0);
        }
        boolean z = true;
        if (p0.d0.g.e("chunked", g0.f(g0Var, "Transfer-Encoding", null, 2), true)) {
            w wVar = g0Var.g.b;
            if (this.a != 4) {
                z = false;
            }
            if (z) {
                this.a = 5;
                return new c(this, wVar);
            }
            StringBuilder s = o0.b.a.a.a.s("state: ");
            s.append(this.a);
            throw new IllegalStateException(s.toString().toString());
        }
        long k = a1.l0.c.k(g0Var);
        if (k != -1) {
            return j(k);
        }
        if (this.a != 4) {
            z = false;
        }
        if (z) {
            this.a = 5;
            g gVar = this.e;
            if (gVar != null) {
                gVar.h();
                return new f(this);
            }
            p0.z.c.i.e();
            throw null;
        }
        StringBuilder s2 = o0.b.a.a.a.s("state: ");
        s2.append(this.a);
        throw new IllegalStateException(s2.toString().toString());
    }

    @Override // a1.l0.g.d
    public x f(d0 d0Var, long j) {
        boolean z = true;
        if (p0.d0.g.e("chunked", d0Var.b("Transfer-Encoding"), true)) {
            if (this.a != 1) {
                z = false;
            }
            if (z) {
                this.a = 2;
                return new b();
            }
            StringBuilder s = o0.b.a.a.a.s("state: ");
            s.append(this.a);
            throw new IllegalStateException(s.toString().toString());
        } else if (j != -1) {
            if (this.a != 1) {
                z = false;
            }
            if (z) {
                this.a = 2;
                return new e();
            }
            StringBuilder s2 = o0.b.a.a.a.s("state: ");
            s2.append(this.a);
            throw new IllegalStateException(s2.toString().toString());
        } else {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
    }

    @Override // a1.l0.g.d
    public g0.a g(boolean z) {
        String str;
        j0 j0Var;
        a1.a aVar;
        w wVar;
        int i = this.a;
        boolean z2 = true;
        if (!(i == 1 || i == 3)) {
            z2 = false;
        }
        if (z2) {
            try {
                j a2 = j.a(k());
                g0.a aVar2 = new g0.a();
                aVar2.g(a2.a);
                aVar2.c = a2.b;
                aVar2.f(a2.c);
                aVar2.e(l());
                if (z && a2.b == 100) {
                    return null;
                }
                if (a2.b == 100) {
                    this.a = 3;
                    return aVar2;
                }
                this.a = 4;
                return aVar2;
            } catch (EOFException e2) {
                g gVar = this.e;
                if (gVar == null || (j0Var = gVar.q) == null || (aVar = j0Var.a) == null || (wVar = aVar.a) == null || (str = wVar.h()) == null) {
                    str = "unknown";
                }
                throw new IOException(o0.b.a.a.a.h("unexpected end of stream on ", str), e2);
            }
        } else {
            StringBuilder s = o0.b.a.a.a.s("state: ");
            s.append(this.a);
            throw new IllegalStateException(s.toString().toString());
        }
    }

    @Override // a1.l0.g.d
    public g h() {
        return this.e;
    }

    public final z j(long j) {
        if (this.a == 4) {
            this.a = 5;
            return new d(j);
        }
        StringBuilder s = o0.b.a.a.a.s("state: ");
        s.append(this.a);
        throw new IllegalStateException(s.toString().toString());
    }

    public final String k() {
        String I = this.f.I(this.b);
        this.b -= (long) I.length();
        return I;
    }

    public final v l() {
        v.a aVar = new v.a();
        while (true) {
            String k = k();
            if (!(k.length() > 0)) {
                return aVar.d();
            }
            aVar.b(k);
        }
    }

    public final void m(v vVar, String str) {
        if (vVar == null) {
            p0.z.c.i.f("headers");
            throw null;
        } else if (str != null) {
            if (this.a == 0) {
                this.g.O(str).O("\r\n");
                int size = vVar.size();
                for (int i = 0; i < size; i++) {
                    this.g.O(vVar.g(i)).O(": ").O(vVar.i(i)).O("\r\n");
                }
                this.g.O("\r\n");
                this.a = 1;
                return;
            }
            StringBuilder s = o0.b.a.a.a.s("state: ");
            s.append(this.a);
            throw new IllegalStateException(s.toString().toString());
        } else {
            p0.z.c.i.f("requestLine");
            throw null;
        }
    }
}
