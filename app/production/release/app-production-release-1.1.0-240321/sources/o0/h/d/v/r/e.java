package o0.h.d.v.r;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o0.h.d.j;
import o0.h.d.n;
import o0.h.d.p;
import o0.h.d.q;
import o0.h.d.s.a;

public final class e extends a {
    public static final int[] i = {1, 10, 34, 70, 126};
    public static final int[] j = {4, 20, 48, 81};
    public static final int[] k = {0, 161, 961, 2015, 2715};
    public static final int[] l = {0, 336, 1036, 1516};
    public static final int[] m = {8, 6, 4, 3, 1};
    public static final int[] n = {2, 4, 6, 8};
    public static final int[][] o = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};
    public final List<d> g = new ArrayList();
    public final List<d> h = new ArrayList();

    public static void l(Collection<d> collection, d dVar) {
        if (dVar != null) {
            boolean z = false;
            Iterator<d> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                d next = it.next();
                if (next.a == dVar.a) {
                    next.d++;
                    z = true;
                    break;
                }
            }
            if (!z) {
                collection.add(dVar);
            }
        }
    }

    @Override // o0.h.d.l, o0.h.d.v.k
    public void b() {
        this.g.clear();
        this.h.clear();
    }

    @Override // o0.h.d.v.k
    public n c(int i2, a aVar, Map<o0.h.d.e, ?> map) {
        l(this.g, n(aVar, false, i2, map));
        aVar.j();
        l(this.h, n(aVar, true, i2, map));
        aVar.j();
        for (d dVar : this.g) {
            if (dVar.d > 1) {
                for (d dVar2 : this.h) {
                    if (dVar2.d > 1) {
                        int i3 = ((dVar2.b * 16) + dVar.b) % 79;
                        int i4 = (dVar.c.a * 9) + dVar2.c.a;
                        if (i4 > 72) {
                            i4--;
                        }
                        if (i4 > 8) {
                            i4--;
                        }
                        if (i3 == i4) {
                            String valueOf = String.valueOf((((long) dVar.a) * 4537077) + ((long) dVar2.a));
                            StringBuilder sb = new StringBuilder(14);
                            for (int length = 13 - valueOf.length(); length > 0; length--) {
                                sb.append('0');
                            }
                            sb.append(valueOf);
                            int i5 = 0;
                            for (int i6 = 0; i6 < 13; i6++) {
                                int charAt = sb.charAt(i6) - '0';
                                if ((i6 & 1) == 0) {
                                    charAt *= 3;
                                }
                                i5 += charAt;
                            }
                            int i7 = 10 - (i5 % 10);
                            if (i7 == 10) {
                                i7 = 0;
                            }
                            sb.append(i7);
                            p[] pVarArr = dVar.c.c;
                            p[] pVarArr2 = dVar2.c.c;
                            return new n(sb.toString(), null, new p[]{pVarArr[0], pVarArr[1], pVarArr2[0], pVarArr2[1]}, o0.h.d.a.RSS_14);
                        }
                    }
                }
                continue;
            }
        }
        throw j.h;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x009c, code lost:
        if (r4 < 4) goto L_0x00b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00b2, code lost:
        if (r4 < 4) goto L_0x00b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00b4, code lost:
        r14 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00b6, code lost:
        r14 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00b7, code lost:
        r15 = false;
     */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x0129  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x0136 A[LOOP:3: B:103:0x0134->B:104:0x0136, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0147 A[LOOP:4: B:106:0x0145->B:107:0x0147, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x0157  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x0187  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0102  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0111  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x011a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final o0.h.d.v.r.b m(o0.h.d.s.a r18, o0.h.d.v.r.c r19, boolean r20) {
        /*
        // Method dump skipped, instructions count: 448
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.d.v.r.e.m(o0.h.d.s.a, o0.h.d.v.r.c, boolean):o0.h.d.v.r.b");
    }

    public final d n(a aVar, boolean z, int i2, Map<o0.h.d.e, ?> map) {
        try {
            int[] o2 = o(aVar, z);
            c p = p(aVar, i2, z, o2);
            q qVar = map == null ? null : (q) map.get(o0.h.d.e.NEED_RESULT_POINT_CALLBACK);
            if (qVar != null) {
                float f = ((float) (o2[0] + o2[1])) / 2.0f;
                if (z) {
                    f = ((float) (aVar.g - 1)) - f;
                }
                qVar.a(new p(f, (float) i2));
            }
            b m2 = m(aVar, p, true);
            b m3 = m(aVar, p, false);
            return new d((m2.a * 1597) + m3.a, (m3.b * 4) + m2.b, p);
        } catch (j unused) {
            return null;
        }
    }

    public final int[] o(a aVar, boolean z) {
        int[] iArr = this.a;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        int i2 = aVar.g;
        int i3 = 0;
        boolean z2 = false;
        while (i3 < i2) {
            z2 = !aVar.b(i3);
            if (z == z2) {
                break;
            }
            i3++;
        }
        int i4 = i3;
        int i5 = 0;
        while (i3 < i2) {
            if (aVar.b(i3) != z2) {
                iArr[i5] = iArr[i5] + 1;
            } else {
                if (i5 != 3) {
                    i5++;
                } else if (a.j(iArr)) {
                    return new int[]{i4, i3};
                } else {
                    i4 += iArr[0] + iArr[1];
                    iArr[0] = iArr[2];
                    iArr[1] = iArr[3];
                    iArr[2] = 0;
                    iArr[3] = 0;
                    i5--;
                }
                iArr[i5] = 1;
                z2 = !z2;
            }
            i3++;
        }
        throw j.h;
    }

    public final c p(a aVar, int i2, boolean z, int[] iArr) {
        int i3;
        int i4;
        boolean b = aVar.b(iArr[0]);
        int i5 = iArr[0] - 1;
        while (i5 >= 0 && b != aVar.b(i5)) {
            i5--;
        }
        int i6 = i5 + 1;
        int[] iArr2 = this.a;
        System.arraycopy(iArr2, 0, iArr2, 1, iArr2.length - 1);
        iArr2[0] = iArr[0] - i6;
        int k2 = a.k(iArr2, o);
        int i7 = iArr[1];
        if (z) {
            int i8 = aVar.g;
            i3 = (i8 - 1) - i7;
            i4 = (i8 - 1) - i6;
        } else {
            i3 = i7;
            i4 = i6;
        }
        return new c(k2, new int[]{i6, iArr[1]}, i4, i3, i2);
    }
}
