package m0.h.d.v.r.f.d;

import m0.h.d.s.a;

public final class s {
    public final a a;
    public final m b = new m();
    public final StringBuilder c = new StringBuilder();

    public s(a aVar) {
        this.a = aVar;
    }

    public static int d(a aVar, int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (aVar.b(i + i4)) {
                i3 |= 1 << ((i2 - i4) - 1);
            }
        }
        return i3;
    }

    public String a(StringBuilder sb, int i) {
        String str = null;
        while (true) {
            o b2 = b(i, str);
            String a2 = r.a(b2.b);
            if (a2 != null) {
                sb.append(a2);
            }
            String valueOf = b2.d ? String.valueOf(b2.c) : null;
            int i2 = b2.a;
            if (i == i2) {
                return sb.toString();
            }
            i = i2;
            str = valueOf;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x005b, code lost:
        if (r5 >= 63) goto L_0x005f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x017b, code lost:
        if (r5 >= 253) goto L_0x017f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x02c7  */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x0391  */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x03a9  */
    /* JADX WARNING: Removed duplicated region for block: B:221:0x00d9 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:222:0x00f3 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:223:0x0258 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:225:0x036a A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00ec A[LOOP:1: B:10:0x0035->B:50:0x00ec, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0182  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public m0.h.d.v.r.f.d.o b(int r17, java.lang.String r18) {
        /*
        // Method dump skipped, instructions count: 1042
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.d.v.r.f.d.s.b(int, java.lang.String):m0.h.d.v.r.f.d.o");
    }

    public int c(int i, int i2) {
        return d(this.a, i, i2);
    }

    public final boolean e(int i) {
        int i2 = i + 3;
        if (i2 > this.a.g) {
            return false;
        }
        while (i < i2) {
            if (this.a.b(i)) {
                return false;
            }
            i++;
        }
        return true;
    }

    public final boolean f(int i) {
        if (i + 1 > this.a.g) {
            return false;
        }
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = i2 + i;
            a aVar = this.a;
            if (i3 >= aVar.g) {
                return true;
            }
            if (i2 == 2) {
                if (!aVar.b(i + 2)) {
                    return false;
                }
            } else if (aVar.b(i3)) {
                return false;
            }
        }
        return true;
    }
}
