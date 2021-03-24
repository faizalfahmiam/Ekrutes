package o0.h.a.b.e.e;

import o0.b.a.a.a;

public final class h3 extends l3 {
    public final int j;
    public final int k;

    public h3(byte[] bArr, int i, int i2) {
        super(bArr);
        g3.p(i, i + i2, bArr.length);
        this.j = i;
        this.k = i2;
    }

    @Override // o0.h.a.b.e.e.g3, o0.h.a.b.e.e.l3
    public final byte f(int i) {
        int i2 = this.k;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.i[this.j + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(a.G(22, "Index < 0: ", i));
        }
        StringBuilder sb = new StringBuilder(40);
        sb.append("Index > length: ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        throw new ArrayIndexOutOfBoundsException(sb.toString());
    }

    @Override // o0.h.a.b.e.e.g3, o0.h.a.b.e.e.l3
    public final int g() {
        return this.k;
    }

    @Override // o0.h.a.b.e.e.g3, o0.h.a.b.e.e.l3
    public final byte n(int i) {
        return this.i[this.j + i];
    }

    @Override // o0.h.a.b.e.e.l3
    public final int u() {
        return this.j;
    }
}
