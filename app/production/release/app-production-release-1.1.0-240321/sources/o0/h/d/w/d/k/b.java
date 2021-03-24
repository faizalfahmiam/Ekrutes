package o0.h.d.w.d.k;

public final class b {
    public static final b e = new b(929, 3);
    public final int[] a;
    public final int[] b;
    public final c c;
    public final c d;

    public b(int i, int i2) {
        this.a = new int[i];
        this.b = new int[i];
        int i3 = 1;
        for (int i4 = 0; i4 < i; i4++) {
            this.a[i4] = i3;
            i3 = (i3 * i2) % i;
        }
        for (int i5 = 0; i5 < i - 1; i5++) {
            this.b[this.a[i5]] = i5;
        }
        this.c = new c(this, new int[]{0});
        this.d = new c(this, new int[]{1});
    }

    public int a(int i, int i2) {
        return (i + i2) % 929;
    }

    public c b(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.c;
        } else {
            int[] iArr = new int[(i + 1)];
            iArr[0] = i2;
            return new c(this, iArr);
        }
    }

    public int c(int i) {
        if (i != 0) {
            return this.a[(929 - this.b[i]) - 1];
        }
        throw new ArithmeticException();
    }

    public int d(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.a;
        int[] iArr2 = this.b;
        return iArr[(iArr2[i] + iArr2[i2]) % 928];
    }

    public int e(int i, int i2) {
        return ((i + 929) - i2) % 929;
    }
}
