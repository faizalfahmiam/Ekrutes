package m0.h.d.w.d;

import m0.h.d.p;

public final class f {
    public final a a;
    public final g[] b;
    public c c;
    public final int d;

    public f(a aVar, c cVar) {
        this.a = aVar;
        int i = aVar.a;
        this.d = i;
        this.c = cVar;
        this.b = new g[(i + 2)];
    }

    public static int b(int i, int i2, d dVar) {
        if (dVar.a()) {
            return i2;
        }
        if (!(i != -1 && dVar.c == (i % 3) * 3)) {
            return i2 + 1;
        }
        dVar.e = i;
        return 0;
    }

    public final void a(g gVar) {
        p pVar;
        p pVar2;
        if (gVar != null) {
            h hVar = (h) gVar;
            a aVar = this.a;
            d[] dVarArr = hVar.b;
            for (d dVar : dVarArr) {
                if (dVar != null) {
                    dVar.b();
                }
            }
            hVar.d(dVarArr, aVar);
            c cVar = hVar.a;
            boolean z = hVar.c;
            if (z) {
                pVar = cVar.b;
            } else {
                pVar = cVar.d;
            }
            if (z) {
                pVar2 = cVar.c;
            } else {
                pVar2 = cVar.e;
            }
            int b2 = hVar.b((int) pVar.b);
            int b3 = hVar.b((int) pVar2.b);
            int i = -1;
            int i2 = 0;
            int i3 = 1;
            while (b2 < b3) {
                if (dVarArr[b2] != null) {
                    d dVar2 = dVarArr[b2];
                    int i4 = dVar2.e;
                    int i5 = i4 - i;
                    if (i5 == 0) {
                        i2++;
                    } else {
                        if (i5 == 1) {
                            i3 = Math.max(i3, i2);
                        } else if (i5 < 0 || i4 >= aVar.e || i5 > b2) {
                            dVarArr[b2] = null;
                        } else {
                            if (i3 > 2) {
                                i5 *= i3 - 2;
                            }
                            boolean z2 = i5 >= b2;
                            for (int i6 = 1; i6 <= i5 && !z2; i6++) {
                                z2 = dVarArr[b2 - i6] != null;
                            }
                            if (z2) {
                                dVarArr[b2] = null;
                            }
                        }
                        i = dVar2.e;
                        i2 = 1;
                    }
                }
                b2++;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0076, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x007b, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x007c, code lost:
        r1.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x007f, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String toString() {
        /*
        // Method dump skipped, instructions count: 128
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.d.w.d.f.toString():java.lang.String");
    }
}
