package y0.l0.g;

import n0.d0.g;
import n0.z.c.i;
import y0.g0;
import y0.l0.c;
import z0.j;

public final class e {
    static {
        j.a aVar = j.j;
        aVar.c("\"\\");
        aVar.c("\t ,=");
    }

    public static final boolean a(g0 g0Var) {
        if (i.a(g0Var.g.c, "HEAD")) {
            return false;
        }
        int i = g0Var.j;
        if (((i >= 100 && i < 200) || i == 204 || i == 304) && c.k(g0Var) == -1 && !g.e("chunked", g0.f(g0Var, "Transfer-Encoding", null, 2), true)) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:102:0x01d2, code lost:
        if (r3 != false) goto L_0x01d5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x01e7, code lost:
        if (okhttp3.internal.publicsuffix.PublicSuffixDatabase.g.a(r10) == null) goto L_0x0220;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x01cd, code lost:
        if (y0.l0.c.f.a(r0) == false) goto L_0x01cf;
     */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x0223  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x022d A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void b(y0.o r35, y0.w r36, y0.v r37) {
        /*
        // Method dump skipped, instructions count: 619
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.l0.g.e.b(y0.o, y0.w, y0.v):void");
    }
}
