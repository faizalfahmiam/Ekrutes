package z0;

import n0.v.f;
import n0.z.c.i;

public final class u {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public u f;
    public u g;

    public u() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    public u(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        if (bArr != null) {
            this.a = bArr;
            this.b = i;
            this.c = i2;
            this.d = z;
            this.e = z2;
            return;
        }
        i.f("data");
        throw null;
    }

    public final u a() {
        u uVar = this.f;
        u uVar2 = uVar != this ? uVar : null;
        u uVar3 = this.g;
        if (uVar3 != null) {
            uVar3.f = uVar;
            u uVar4 = this.f;
            if (uVar4 != null) {
                uVar4.g = uVar3;
                this.f = null;
                this.g = null;
                return uVar2;
            }
            i.e();
            throw null;
        }
        i.e();
        throw null;
    }

    public final u b(u uVar) {
        uVar.g = this;
        uVar.f = this.f;
        u uVar2 = this.f;
        if (uVar2 != null) {
            uVar2.g = uVar;
            this.f = uVar;
            return uVar;
        }
        i.e();
        throw null;
    }

    public final u c() {
        this.d = true;
        return new u(this.a, this.b, this.c, true, false);
    }

    public final void d(u uVar, int i) {
        if (uVar == null) {
            i.f("sink");
            throw null;
        } else if (uVar.e) {
            int i2 = uVar.c;
            if (i2 + i > 8192) {
                if (!uVar.d) {
                    int i3 = uVar.b;
                    if ((i2 + i) - i3 <= 8192) {
                        byte[] bArr = uVar.a;
                        f.g(bArr, bArr, 0, i3, i2, 2);
                        uVar.c -= uVar.b;
                        uVar.b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            byte[] bArr2 = this.a;
            byte[] bArr3 = uVar.a;
            int i4 = uVar.c;
            int i5 = this.b;
            f.f(bArr2, bArr3, i4, i5, i5 + i);
            uVar.c += i;
            this.b += i;
        } else {
            throw new IllegalStateException("only owner can write".toString());
        }
    }
}
