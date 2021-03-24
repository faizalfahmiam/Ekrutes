package p0.a.a.a.u0.d.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p0.a.a.a.u0.b.a;
import p0.a.a.a.u0.b.l0;
import p0.a.a.a.u0.b.s;
import p0.a.a.a.u0.b.w0;
import p0.a.a.a.u0.d.a.a0.f;
import p0.a.a.a.u0.d.b.h;
import p0.a.a.a.u0.j.h;
import p0.l;
import p0.z.c.i;

public final class q implements h {
    public static final boolean c(a aVar, a aVar2) {
        if ((aVar2 instanceof f) && (aVar instanceof s)) {
            f fVar = (f) aVar2;
            fVar.j().size();
            s sVar = (s) aVar;
            sVar.j().size();
            l0 d12 = fVar.g0();
            i.b(d12, "subDescriptor.original");
            List<w0> j = d12.j();
            i.b(j, "subDescriptor.original.valueParameters");
            s a = sVar.a();
            i.b(a, "superDescriptor.original");
            List<w0> j2 = a.j();
            i.b(j2, "superDescriptor.original.valueParameters");
            Iterator it = ((ArrayList) p0.v.f.d0(j, j2)).iterator();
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
    public static final p0.a.a.a.u0.d.b.h d(p0.a.a.a.u0.b.s r6, p0.a.a.a.u0.b.w0 r7) {
        /*
        // Method dump skipped, instructions count: 330
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.d.a.q.d(p0.a.a.a.u0.b.s, p0.a.a.a.u0.b.w0):p0.a.a.a.u0.d.b.h");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00a1, code lost:
        if (p0.z.c.i.a(r1, o0.k.a.a.F(r4, false, false, 2)) != false) goto L_0x00a3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0037, code lost:
        if (p0.a.a.a.u0.d.a.d.d.contains(r1) == false) goto L_0x00a3;
     */
    @Override // p0.a.a.a.u0.j.h
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public p0.a.a.a.u0.j.h.b a(p0.a.a.a.u0.b.a r9, p0.a.a.a.u0.b.a r10, p0.a.a.a.u0.b.e r11) {
        /*
        // Method dump skipped, instructions count: 177
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.d.a.q.a(p0.a.a.a.u0.b.a, p0.a.a.a.u0.b.a, p0.a.a.a.u0.b.e):p0.a.a.a.u0.j.h$b");
    }

    @Override // p0.a.a.a.u0.j.h
    public h.a b() {
        return h.a.CONFLICTS_ONLY;
    }
}
