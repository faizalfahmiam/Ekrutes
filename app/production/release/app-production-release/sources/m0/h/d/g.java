package m0.h.d;

public final class g extends h {
    public final h c;

    public g(h hVar) {
        super(hVar.a, hVar.b);
        this.c = hVar;
    }

    @Override // m0.h.d.h
    public byte[] a() {
        byte[] a = this.c.a();
        int i = this.a * this.b;
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) (255 - (a[i2] & 255));
        }
        return bArr;
    }

    @Override // m0.h.d.h
    public byte[] b(int i, byte[] bArr) {
        byte[] b = this.c.b(i, bArr);
        int i2 = this.a;
        for (int i3 = 0; i3 < i2; i3++) {
            b[i3] = (byte) (255 - (b[i3] & 255));
        }
        return b;
    }

    @Override // m0.h.d.h
    public boolean c() {
        return this.c.c();
    }

    @Override // m0.h.d.h
    public h d() {
        return new g(this.c.d());
    }
}
