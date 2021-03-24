package a1.l0.g;

import a1.a0;
import a1.d0;
import a1.e0;
import a1.g0;
import a1.l0.c;
import a1.w;
import a1.x;
import java.util.regex.Pattern;

public final class i implements x {
    public final a0 a;

    public i(a0 a0Var) {
        if (a0Var != null) {
            this.a = a0Var;
        } else {
            p0.z.c.i.f("client");
            throw null;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:35:0x00b8 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable, java.io.IOException, a1.l0.f.d] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r19v1, types: [javax.net.ssl.HostnameVerifier] */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x022b, code lost:
        if (r4.j == 408) goto L_0x028e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0233, code lost:
        if (r3.d(r0, 0) > 0) goto L_0x028e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x025e, code lost:
        if (r2.j == 503) goto L_0x028e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x0268, code lost:
        if (r3.d(r0, Integer.MAX_VALUE) != 0) goto L_0x028e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x028c, code lost:
        if ((!p0.z.c.i.a(r4, "HEAD")) != false) goto L_0x028e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:180:0x0322, code lost:
        r4.d();
        r12 = r48;
     */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x02b9  */
    /* JADX WARNING: Removed duplicated region for block: B:208:0x0296 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:209:0x0337 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00b7  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // a1.x
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public a1.g0 a(a1.x.a r48) {
        /*
        // Method dump skipped, instructions count: 854
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.l0.g.i.a(a1.x$a):a1.g0");
    }

    public final d0 b(g0 g0Var, String str) {
        String f;
        w i;
        e0 e0Var = null;
        if (!this.a.m || (f = g0.f(g0Var, "Location", null, 2)) == null || (i = g0Var.g.b.i(f)) == null) {
            return null;
        }
        if (!p0.z.c.i.a(i.b, g0Var.g.b.b) && !this.a.n) {
            return null;
        }
        d0.a aVar = new d0.a(g0Var.g);
        if (f.a(str)) {
            boolean a2 = p0.z.c.i.a(str, "PROPFIND");
            if (!p0.z.c.i.a(str, "PROPFIND")) {
                str = "GET";
            } else if (a2) {
                e0Var = g0Var.g.e;
            }
            aVar.e(str, e0Var);
            if (!a2) {
                aVar.f("Transfer-Encoding");
                aVar.f("Content-Length");
                aVar.f("Content-Type");
            }
        }
        if (!c.a(g0Var.g.b, i)) {
            aVar.f("Authorization");
        }
        aVar.a = i;
        return aVar.a();
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x0059 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x005a A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean c(java.io.IOException r3, a1.l0.f.l r4, boolean r5, a1.d0 r6) {
        /*
            r2 = this;
            a1.a0 r0 = r2.a
            boolean r0 = r0.k
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            if (r5 == 0) goto L_0x0011
            a1.e0 r6 = r6.e
            boolean r6 = r3 instanceof java.io.FileNotFoundException
            if (r6 == 0) goto L_0x0011
            return r1
        L_0x0011:
            boolean r6 = r3 instanceof java.net.ProtocolException
            r0 = 1
            if (r6 == 0) goto L_0x0017
            goto L_0x0033
        L_0x0017:
            boolean r6 = r3 instanceof java.io.InterruptedIOException
            if (r6 == 0) goto L_0x0022
            boolean r3 = r3 instanceof java.net.SocketTimeoutException
            if (r3 == 0) goto L_0x0033
            if (r5 != 0) goto L_0x0033
            goto L_0x0035
        L_0x0022:
            boolean r5 = r3 instanceof javax.net.ssl.SSLHandshakeException
            if (r5 == 0) goto L_0x002f
            java.lang.Throwable r5 = r3.getCause()
            boolean r5 = r5 instanceof java.security.cert.CertificateException
            if (r5 == 0) goto L_0x002f
            goto L_0x0033
        L_0x002f:
            boolean r3 = r3 instanceof javax.net.ssl.SSLPeerUnverifiedException
            if (r3 == 0) goto L_0x0035
        L_0x0033:
            r3 = 0
            goto L_0x0036
        L_0x0035:
            r3 = 1
        L_0x0036:
            if (r3 != 0) goto L_0x0039
            return r1
        L_0x0039:
            a1.l0.f.d r3 = r4.f
            r5 = 0
            if (r3 == 0) goto L_0x005e
            a1.l0.f.h r6 = r3.g
            monitor-enter(r6)
            boolean r3 = r3.d     // Catch:{ all -> 0x005b }
            monitor-exit(r6)
            if (r3 == 0) goto L_0x0056
            a1.l0.f.d r3 = r4.f
            if (r3 == 0) goto L_0x0052
            boolean r3 = r3.c()
            if (r3 == 0) goto L_0x0056
            r3 = 1
            goto L_0x0057
        L_0x0052:
            p0.z.c.i.e()
            throw r5
        L_0x0056:
            r3 = 0
        L_0x0057:
            if (r3 != 0) goto L_0x005a
            return r1
        L_0x005a:
            return r0
        L_0x005b:
            r3 = move-exception
            monitor-exit(r6)
            throw r3
        L_0x005e:
            p0.z.c.i.e()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.l0.g.i.c(java.io.IOException, a1.l0.f.l, boolean, a1.d0):boolean");
    }

    public final int d(g0 g0Var, int i) {
        String f = g0.f(g0Var, "Retry-After", null, 2);
        if (f == null) {
            return i;
        }
        Pattern compile = Pattern.compile("\\d+");
        p0.z.c.i.b(compile, "Pattern.compile(pattern)");
        if (!compile.matcher(f).matches()) {
            return Integer.MAX_VALUE;
        }
        Integer valueOf = Integer.valueOf(f);
        p0.z.c.i.b(valueOf, "Integer.valueOf(header)");
        return valueOf.intValue();
    }
}
