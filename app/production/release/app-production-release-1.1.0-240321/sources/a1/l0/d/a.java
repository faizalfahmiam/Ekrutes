package a1.l0.d;

import a1.b0;
import a1.d;
import a1.d0;
import a1.g0;
import a1.l0.f.c;
import a1.u;
import a1.v;
import a1.x;
import p0.d0.g;
import p0.z.c.f;
import p0.z.c.i;

public final class a implements x {
    public static final C0002a b = new C0002a(null);
    public final d a;

    /* renamed from: a1.l0.d.a$a  reason: collision with other inner class name */
    public static final class C0002a {
        public C0002a(f fVar) {
        }

        public static final g0 a(C0002a aVar, g0 g0Var) {
            if ((g0Var != null ? g0Var.m : null) == null) {
                return g0Var;
            }
            if (g0Var != null) {
                d0 d0Var = g0Var.g;
                b0 b0Var = g0Var.h;
                int i = g0Var.j;
                String str = g0Var.i;
                u uVar = g0Var.k;
                v.a h = g0Var.l.h();
                g0 g0Var2 = g0Var.n;
                g0 g0Var3 = g0Var.o;
                g0 g0Var4 = g0Var.p;
                long j = g0Var.q;
                long j2 = g0Var.r;
                c cVar = g0Var.s;
                if (!(i >= 0)) {
                    throw new IllegalStateException(o0.b.a.a.a.c("code < 0: ", i).toString());
                } else if (d0Var == null) {
                    throw new IllegalStateException("request == null".toString());
                } else if (b0Var == null) {
                    throw new IllegalStateException("protocol == null".toString());
                } else if (str != null) {
                    return new g0(d0Var, b0Var, str, i, uVar, h.d(), null, g0Var2, g0Var3, g0Var4, j, j2, cVar);
                } else {
                    throw new IllegalStateException("message == null".toString());
                }
            } else {
                i.f("response");
                throw null;
            }
        }

        public final boolean b(String str) {
            return g.e("Content-Length", str, true) || g.e("Content-Encoding", str, true) || g.e("Content-Type", str, true);
        }

        public final boolean c(String str) {
            return !g.e("Connection", str, true) && !g.e("Keep-Alive", str, true) && !g.e("Proxy-Authenticate", str, true) && !g.e("Proxy-Authorization", str, true) && !g.e("TE", str, true) && !g.e("Trailers", str, true) && !g.e("Transfer-Encoding", str, true) && !g.e("Upgrade", str, true);
        }
    }

    public a(d dVar) {
        this.a = dVar;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:35:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [a1.d0, a1.g0] */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v91, types: [a1.l0.d.e$c] */
    /* JADX WARN: Type inference failed for: r2v92, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v95, types: [a1.h0] */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00e1, code lost:
        if (r2 != 0) goto L_0x00e6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0238, code lost:
        if (r2 > 0) goto L_0x0223;
     */
    /* JADX WARNING: Removed duplicated region for block: B:195:0x03fa  */
    /* JADX WARNING: Removed duplicated region for block: B:214:0x042a A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x047b  */
    /* JADX WARNING: Removed duplicated region for block: B:231:0x0495  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:358:0x069d  */
    /* JADX WARNING: Removed duplicated region for block: B:412:0x07a2  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:438:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 2 */
    @Override // a1.x
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public a1.g0 a(a1.x.a r41) {
        /*
        // Method dump skipped, instructions count: 1962
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.l0.d.a.a(a1.x$a):a1.g0");
    }
}
