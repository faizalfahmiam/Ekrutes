package b1;

import java.security.MessageDigest;
import p0.a.a.a.u0.m.o1.c;
import p0.v.f;
import p0.z.c.i;

public final class w extends j {
    public final transient byte[][] k;
    public final transient int[] l;

    public w(byte[][] bArr, int[] iArr) {
        super(j.i.h);
        this.k = bArr;
        this.l = iArr;
    }

    public byte[] A() {
        byte[] bArr = new byte[m()];
        int length = this.k.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.l;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            f.f(this.k[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    public final j B() {
        return new j(A());
    }

    @Override // b1.j
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (jVar.m() != m() || !u(0, jVar, 0, m())) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // b1.j
    public String f() {
        return B().f();
    }

    @Override // b1.j
    public int hashCode() {
        int i = this.f;
        if (i != 0) {
            return i;
        }
        int length = this.k.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.l;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr = this.k[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.f = i3;
        return i3;
    }

    @Override // b1.j
    public j j(String str) {
        MessageDigest instance = MessageDigest.getInstance(str);
        int length = this.k.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.l;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            instance.update(this.k[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] digest = instance.digest();
        i.b(digest, "digest.digest()");
        return new j(digest);
    }

    @Override // b1.j
    public int m() {
        return this.l[this.k.length - 1];
    }

    @Override // b1.j
    public String n() {
        return B().n();
    }

    @Override // b1.j
    public byte[] p() {
        return A();
    }

    @Override // b1.j
    public byte t(int i) {
        int i2;
        c.o((long) this.l[this.k.length - 1], (long) i, 1);
        int f0 = c.f0(this, i);
        if (f0 == 0) {
            i2 = 0;
        } else {
            i2 = this.l[f0 - 1];
        }
        int[] iArr = this.l;
        byte[][] bArr = this.k;
        return bArr[f0][(i - i2) + iArr[bArr.length + f0]];
    }

    @Override // b1.j
    public String toString() {
        return B().toString();
    }

    @Override // b1.j
    public boolean u(int i, j jVar, int i2, int i3) {
        int i4;
        if (jVar == null) {
            i.f("other");
            throw null;
        } else if (i < 0 || i > m() - i3) {
            return false;
        } else {
            int i5 = i3 + i;
            int f0 = c.f0(this, i);
            while (i < i5) {
                if (f0 == 0) {
                    i4 = 0;
                } else {
                    i4 = this.l[f0 - 1];
                }
                int[] iArr = this.l;
                int i6 = iArr[this.k.length + f0];
                int min = Math.min(i5, (iArr[f0] - i4) + i4) - i;
                if (!jVar.v(i2, this.k[f0], (i - i4) + i6, min)) {
                    return false;
                }
                i2 += min;
                i += min;
                f0++;
            }
            return true;
        }
    }

    @Override // b1.j
    public boolean v(int i, byte[] bArr, int i2, int i3) {
        int i4;
        if (bArr == null) {
            i.f("other");
            throw null;
        } else if (i < 0 || i > m() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        } else {
            int i5 = i3 + i;
            int f0 = c.f0(this, i);
            while (i < i5) {
                if (f0 == 0) {
                    i4 = 0;
                } else {
                    i4 = this.l[f0 - 1];
                }
                int[] iArr = this.l;
                int i6 = iArr[this.k.length + f0];
                int min = Math.min(i5, (iArr[f0] - i4) + i4) - i;
                if (!c.h(this.k[f0], (i - i4) + i6, bArr, i2, min)) {
                    return false;
                }
                i2 += min;
                i += min;
                f0++;
            }
            return true;
        }
    }

    @Override // b1.j
    public j x() {
        return B().x();
    }

    @Override // b1.j
    public void z(f fVar, int i, int i2) {
        int i3;
        int i4 = i2 + i;
        int f0 = c.f0(this, i);
        while (i < i4) {
            if (f0 == 0) {
                i3 = 0;
            } else {
                i3 = this.l[f0 - 1];
            }
            int[] iArr = this.l;
            int i5 = iArr[this.k.length + f0];
            int min = Math.min(i4, (iArr[f0] - i3) + i3) - i;
            int i6 = (i - i3) + i5;
            u uVar = new u(this.k[f0], i6, i6 + min, true, false);
            u uVar2 = fVar.f;
            if (uVar2 == null) {
                uVar.g = uVar;
                uVar.f = uVar;
                fVar.f = uVar;
            } else {
                u uVar3 = uVar2.g;
                if (uVar3 != null) {
                    uVar3.b(uVar);
                } else {
                    i.e();
                    throw null;
                }
            }
            i += min;
            f0++;
        }
        fVar.g += (long) m();
    }
}
