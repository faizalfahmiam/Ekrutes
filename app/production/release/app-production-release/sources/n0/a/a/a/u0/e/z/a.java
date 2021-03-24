package n0.a.a.a.u0.e.z;

import java.util.ArrayList;
import java.util.List;
import n0.v.e;
import n0.v.f;
import n0.v.l;
import n0.z.c.i;

public abstract class a {
    public final int a;
    public final int b;
    public final int c;
    public final List<Integer> d;
    public final int[] e;

    public a(int... iArr) {
        if (iArr != null) {
            this.e = iArr;
            Integer Q0 = m0.k.a.a.Q0(iArr, 0);
            int i = -1;
            this.a = Q0 != null ? Q0.intValue() : -1;
            Integer Q02 = m0.k.a.a.Q0(iArr, 1);
            this.b = Q02 != null ? Q02.intValue() : -1;
            Integer Q03 = m0.k.a.a.Q0(iArr, 2);
            this.c = Q03 != null ? Q03.intValue() : i;
            this.d = iArr.length > 3 ? f.V(new e(iArr).subList(3, iArr.length)) : l.f;
            return;
        }
        i.f("numbers");
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x001e A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a(n0.a.a.a.u0.e.z.a r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L_0x0020
            int r0 = r4.a
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x0013
            int r0 = r5.a
            if (r0 != 0) goto L_0x001e
            int r0 = r4.b
            int r5 = r5.b
            if (r0 != r5) goto L_0x001e
            goto L_0x001f
        L_0x0013:
            int r3 = r5.a
            if (r0 != r3) goto L_0x001e
            int r0 = r4.b
            int r5 = r5.b
            if (r0 > r5) goto L_0x001e
            goto L_0x001f
        L_0x001e:
            r1 = 0
        L_0x001f:
            return r1
        L_0x0020:
            java.lang.String r5 = "ourVersion"
            n0.z.c.i.f(r5)
            r5 = 0
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.e.z.a.a(n0.a.a.a.u0.e.z.a):boolean");
    }

    public boolean equals(Object obj) {
        if (obj != null && i.a(getClass(), obj.getClass())) {
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && i.a(this.d, aVar.d);
        }
    }

    public int hashCode() {
        int i = this.a;
        int i2 = (i * 31) + this.b + i;
        int i3 = (i2 * 31) + this.c + i2;
        return this.d.hashCode() + (i3 * 31) + i3;
    }

    public String toString() {
        int[] iArr = this.e;
        ArrayList arrayList = new ArrayList();
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            if (!(i2 != -1)) {
                break;
            }
            arrayList.add(Integer.valueOf(i2));
        }
        return arrayList.isEmpty() ? "unknown" : f.x(arrayList, ".", null, null, 0, null, null, 62);
    }
}
