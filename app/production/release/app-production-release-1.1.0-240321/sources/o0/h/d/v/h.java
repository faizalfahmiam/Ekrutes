package o0.h.d.v;

import java.util.Map;
import o0.h.d.e;
import o0.h.d.f;
import o0.h.d.j;
import o0.h.d.n;
import o0.h.d.p;
import o0.h.d.s.a;

public final class h extends k {
    public static final int[] b = {6, 8, 10, 12, 14};
    public static final int[] c = {1, 1, 1, 1};
    public static final int[][] d = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};
    public static final int[][] e = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};
    public int a = -1;

    public static int h(int[] iArr) {
        int[][] iArr2 = e;
        int length = iArr2.length;
        float f = 0.38f;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            float e2 = k.e(iArr, iArr2[i2], 0.5f);
            if (e2 < f) {
                i = i2;
                f = e2;
            } else if (e2 == f) {
                i = -1;
            }
        }
        if (i >= 0) {
            return i % 10;
        }
        throw j.h;
    }

    public static int[] i(a aVar, int i, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int i2 = aVar.g;
        int i3 = i;
        boolean z = false;
        int i4 = 0;
        while (i < i2) {
            if (aVar.b(i) != z) {
                iArr2[i4] = iArr2[i4] + 1;
            } else {
                if (i4 != length - 1) {
                    i4++;
                } else if (k.e(iArr2, iArr, 0.5f) < 0.38f) {
                    return new int[]{i3, i};
                } else {
                    i3 += iArr2[0] + iArr2[1];
                    int i5 = i4 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i5);
                    iArr2[i5] = 0;
                    iArr2[i4] = 0;
                    i4 = i5;
                }
                iArr2[i4] = 1;
                z = !z;
            }
            i++;
        }
        throw j.h;
    }

    /* JADX INFO: finally extract failed */
    @Override // o0.h.d.v.k
    public n c(int i, a aVar, Map<e, ?> map) {
        int[] iArr;
        boolean z;
        int i2 = aVar.g;
        int c2 = aVar.c(0);
        if (c2 != i2) {
            int[] i3 = i(aVar, c2, c);
            this.a = (i3[1] - i3[0]) / 4;
            j(aVar, i3[0]);
            int[][] iArr2 = d;
            aVar.j();
            try {
                int i4 = aVar.g;
                int c3 = aVar.c(0);
                if (c3 != i4) {
                    try {
                        iArr = i(aVar, c3, iArr2[0]);
                    } catch (j unused) {
                        iArr = i(aVar, c3, iArr2[1]);
                    }
                    j(aVar, iArr[0]);
                    int i5 = iArr[0];
                    int i6 = aVar.g;
                    iArr[0] = i6 - iArr[1];
                    iArr[1] = i6 - i5;
                    aVar.j();
                    StringBuilder sb = new StringBuilder(20);
                    int i7 = i3[1];
                    int i8 = iArr[0];
                    int[] iArr3 = new int[10];
                    int[] iArr4 = new int[5];
                    int[] iArr5 = new int[5];
                    while (i7 < i8) {
                        k.f(aVar, i7, iArr3);
                        for (int i9 = 0; i9 < 5; i9++) {
                            int i10 = i9 * 2;
                            iArr4[i9] = iArr3[i10];
                            iArr5[i9] = iArr3[i10 + 1];
                        }
                        sb.append((char) (h(iArr4) + 48));
                        sb.append((char) (h(iArr5) + 48));
                        for (int i11 = 0; i11 < 10; i11++) {
                            i7 += iArr3[i11];
                        }
                    }
                    String sb2 = sb.toString();
                    int[] iArr6 = map != null ? (int[]) map.get(e.ALLOWED_LENGTHS) : null;
                    if (iArr6 == null) {
                        iArr6 = b;
                    }
                    int length = sb2.length();
                    int length2 = iArr6.length;
                    int i12 = 0;
                    int i13 = 0;
                    while (true) {
                        if (i12 >= length2) {
                            z = false;
                            break;
                        }
                        int i14 = iArr6[i12];
                        if (length == i14) {
                            z = true;
                            break;
                        }
                        if (i14 > i13) {
                            i13 = i14;
                        }
                        i12++;
                    }
                    if (!z && length > i13) {
                        z = true;
                    }
                    if (z) {
                        float f = (float) i;
                        return new n(sb2, null, new p[]{new p((float) i3[1], f), new p((float) iArr[0], f)}, o0.h.d.a.ITF);
                    }
                    throw f.a();
                }
                throw j.h;
            } catch (Throwable th) {
                aVar.j();
                throw th;
            }
        } else {
            throw j.h;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0019 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x001a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(o0.h.d.s.a r3, int r4) {
        /*
            r2 = this;
            int r0 = r2.a
            int r0 = r0 * 10
            if (r0 >= r4) goto L_0x0007
            goto L_0x0008
        L_0x0007:
            r0 = r4
        L_0x0008:
            int r4 = r4 + -1
            if (r0 <= 0) goto L_0x0017
            if (r4 < 0) goto L_0x0017
            boolean r1 = r3.b(r4)
            if (r1 != 0) goto L_0x0017
            int r0 = r0 + -1
            goto L_0x0008
        L_0x0017:
            if (r0 != 0) goto L_0x001a
            return
        L_0x001a:
            o0.h.d.j r3 = o0.h.d.j.h
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.d.v.h.j(o0.h.d.s.a, int):void");
    }
}
