package m0.h.a.b.e.e;

import java.util.Arrays;
import java.util.Objects;

public final class s6 {
    public static final s6 f = new s6(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d;
    public boolean e;

    public s6() {
        this(0, new int[8], new Object[8], true);
    }

    public s6(int i, int[] iArr, Object[] objArr, boolean z) {
        this.d = -1;
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static void b(int i, Object obj, l7 l7Var) {
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            ((p3) l7Var).a.g(i2, ((Long) obj).longValue());
        } else if (i3 == 1) {
            ((p3) l7Var).a.z(i2, ((Long) obj).longValue());
        } else if (i3 == 2) {
            ((p3) l7Var).a.h(i2, (g3) obj);
        } else if (i3 == 3) {
            p3 p3Var = (p3) l7Var;
            p3Var.a.f(i2, 3);
            ((s6) obj).d(l7Var);
            p3Var.a.f(i2, 4);
        } else if (i3 == 5) {
            ((p3) l7Var).a.G(i2, ((Integer) obj).intValue());
        } else {
            int i4 = n4.f;
            throw new RuntimeException(new q4("Protocol message tag had invalid wire type."));
        }
    }

    public static s6 c() {
        return new s6(0, new int[8], new Object[8], true);
    }

    public final void a(int i, Object obj) {
        if (this.e) {
            int i2 = this.a;
            int[] iArr = this.b;
            if (i2 == iArr.length) {
                int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
                this.b = Arrays.copyOf(iArr, i3);
                this.c = Arrays.copyOf(this.c, i3);
            }
            int[] iArr2 = this.b;
            int i4 = this.a;
            iArr2[i4] = i;
            this.c[i4] = obj;
            this.a = i4 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void d(l7 l7Var) {
        if (this.a != 0) {
            Objects.requireNonNull(l7Var);
            for (int i = 0; i < this.a; i++) {
                b(this.b[i], this.c[i], l7Var);
            }
        }
    }

    public final int e() {
        int i;
        int i2 = this.d;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.a; i4++) {
            int i5 = this.b[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 == 0) {
                i = n3.E(i6, ((Long) this.c[i4]).longValue());
            } else if (i7 == 1) {
                ((Long) this.c[i4]).longValue();
                i = n3.N(i6);
            } else if (i7 == 2) {
                i = n3.w(i6, (g3) this.c[i4]);
            } else if (i7 == 3) {
                i3 = ((s6) this.c[i4]).e() + (n3.D(i6) << 1) + i3;
            } else if (i7 == 5) {
                ((Integer) this.c[i4]).intValue();
                i = n3.S(i6);
            } else {
                int i8 = n4.f;
                throw new IllegalStateException(new q4("Protocol message tag had invalid wire type."));
            }
            i3 = i + i3;
        }
        this.d = i3;
        return i3;
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof s6)) {
            return false;
        }
        s6 s6Var = (s6) obj;
        int i = this.a;
        if (i == s6Var.a) {
            int[] iArr = this.b;
            int[] iArr2 = s6Var.b;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    z = true;
                    break;
                } else if (iArr[i2] != iArr2[i2]) {
                    z = false;
                    break;
                } else {
                    i2++;
                }
            }
            if (z) {
                Object[] objArr = this.c;
                Object[] objArr2 = s6Var.c;
                int i3 = this.a;
                int i4 = 0;
                while (true) {
                    if (i4 >= i3) {
                        z2 = true;
                        break;
                    } else if (!objArr[i4].equals(objArr2[i4])) {
                        z2 = false;
                        break;
                    } else {
                        i4++;
                    }
                }
                return z2;
            }
        }
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.b;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i2 + i4) * 31;
        Object[] objArr = this.c;
        int i7 = this.a;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }
}
