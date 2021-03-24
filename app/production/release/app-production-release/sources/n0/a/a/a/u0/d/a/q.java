package n0.a.a.a.u0.d.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n0.a.a.a.u0.b.a;
import n0.a.a.a.u0.b.l0;
import n0.a.a.a.u0.b.s;
import n0.a.a.a.u0.b.w0;
import n0.a.a.a.u0.d.a.a0.f;
import n0.a.a.a.u0.d.b.h;
import n0.a.a.a.u0.j.h;
import n0.l;
import n0.z.c.i;

public final class q implements h {
    public static final boolean c(a aVar, a aVar2) {
        if ((aVar2 instanceof f) && (aVar instanceof s)) {
            f fVar = (f) aVar2;
            fVar.j().size();
            s sVar = (s) aVar;
            sVar.j().size();
            l0 d1 = fVar.g0();
            i.b(d1, "subDescriptor.original");
            List<w0> j = d1.j();
            i.b(j, "subDescriptor.original.valueParameters");
            s a = sVar.a();
            i.b(a, "superDescriptor.original");
            List<w0> j2 = a.j();
            i.b(j2, "superDescriptor.original.valueParameters");
            Iterator it = ((ArrayList) n0.v.f.d0(j, j2)).iterator();
            while (it.hasNext()) {
                l lVar = (l) it.next();
                A a2 = lVar.f;
                B b = lVar.g;
                i.b(a2, "subParameter");
                boolean z = d((s) aVar2, a2) instanceof h.c;
                i.b(b, "superParameter");
                if (z != (d(sVar, b) instanceof h.c)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x00d6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final n0.a.a.a.u0.d.b.h d(n0.a.a.a.u0.b.s r6, n0.a.a.a.u0.b.w0 r7) {
        /*
        // Method dump skipped, instructions count: 330
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.d.a.q.d(n0.a.a.a.u0.b.s, n0.a.a.a.u0.b.w0):n0.a.a.a.u0.d.b.h");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00a1, code lost:
        if (n0.z.c.i.a(r1, m0.k.a.a.F(r4, false, false, 2)) != false) goto L_0x00a3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0037, code lost:
        if (n0.a.a.a.u0.d.a.d.d.contains(r1) == false) goto L_0x00a3;
     */
    @Override // n0.a.a.a.u0.j.h
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public n0.a.a.a.u0.j.h.b a(n0.a.a.a.u0.b.a r9, n0.a.a.a.u0.b.a r10, n0.a.a.a.u0.b.e r11) {
        /*
        // Method dump skipped, instructions count: 177
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.d.a.q.a(n0.a.a.a.u0.b.a, n0.a.a.a.u0.b.a, n0.a.a.a.u0.b.e):n0.a.a.a.u0.j.h$b");
    }

    @Override // n0.a.a.a.u0.j.h
    public h.a b() {
        return h.a.CONFLICTS_ONLY;
    }
}
