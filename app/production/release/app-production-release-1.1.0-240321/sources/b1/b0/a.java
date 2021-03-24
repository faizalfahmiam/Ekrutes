package b1.b0;

import b1.f;
import b1.q;
import b1.u;
import p0.a.a.a.u0.m.o1.c;
import p0.z.c.i;

public final class a {
    public static final byte[] a = c.j("0123456789abcdef");

    public static final String a(f fVar, long j) {
        if (fVar != null) {
            if (j > 0) {
                long j2 = j - 1;
                if (fVar.X(j2) == ((byte) 13)) {
                    String e0 = fVar.e0(j2, p0.d0.a.a);
                    fVar.b(2);
                    return e0;
                }
            }
            String e02 = fVar.e0(j, p0.d0.a.a);
            fVar.b(1);
            return e02;
        }
        i.f("$this$readUtf8Line");
        throw null;
    }

    public static final int b(f fVar, q qVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        u uVar;
        if (fVar == null) {
            i.f("$this$selectPrefix");
            throw null;
        } else if (qVar != null) {
            u uVar2 = fVar.f;
            if (uVar2 != null) {
                byte[] bArr = uVar2.a;
                int i5 = uVar2.b;
                int i6 = uVar2.c;
                int[] iArr = qVar.g;
                u uVar3 = uVar2;
                int i7 = 0;
                int i8 = -1;
                loop0:
                while (true) {
                    int i9 = i7 + 1;
                    int i10 = iArr[i7];
                    int i11 = i9 + 1;
                    int i12 = iArr[i9];
                    if (i12 != -1) {
                        i8 = i12;
                    }
                    if (uVar3 == null) {
                        break;
                    }
                    if (i10 < 0) {
                        int i13 = (i10 * -1) + i11;
                        while (true) {
                            int i14 = i5 + 1;
                            int i15 = i11 + 1;
                            if ((bArr[i5] & 255) != iArr[i11]) {
                                return i8;
                            }
                            boolean z2 = i15 == i13;
                            if (i14 != i6) {
                                i4 = i6;
                                i2 = i14;
                                uVar = uVar3;
                            } else if (uVar3 != null) {
                                u uVar4 = uVar3.f;
                                if (uVar4 != null) {
                                    i2 = uVar4.b;
                                    byte[] bArr2 = uVar4.a;
                                    i4 = uVar4.c;
                                    if (uVar4 != uVar2) {
                                        uVar = uVar4;
                                        bArr = bArr2;
                                    } else if (!z2) {
                                        break loop0;
                                    } else {
                                        bArr = bArr2;
                                        uVar = null;
                                    }
                                } else {
                                    i.e();
                                    throw null;
                                }
                            } else {
                                i.e();
                                throw null;
                            }
                            if (z2) {
                                i3 = iArr[i15];
                                uVar3 = uVar;
                                i = i4;
                                break;
                            }
                            i5 = i2;
                            i6 = i4;
                            i11 = i15;
                            uVar3 = uVar;
                        }
                    } else {
                        int i16 = i5 + 1;
                        int i17 = bArr[i5] & 255;
                        int i18 = i11 + i10;
                        while (i11 != i18) {
                            if (i17 == iArr[i11]) {
                                i3 = iArr[i11 + i10];
                                if (i16 == i6) {
                                    uVar3 = uVar3.f;
                                    if (uVar3 != null) {
                                        int i19 = uVar3.b;
                                        byte[] bArr3 = uVar3.a;
                                        i = uVar3.c;
                                        if (uVar3 == uVar2) {
                                            uVar3 = null;
                                        }
                                        i2 = i19;
                                        bArr = bArr3;
                                    } else {
                                        i.e();
                                        throw null;
                                    }
                                } else {
                                    i = i6;
                                    i2 = i16;
                                }
                            } else {
                                i11++;
                            }
                        }
                        return i8;
                    }
                    if (i3 >= 0) {
                        return i3;
                    }
                    i7 = -i3;
                    i5 = i2;
                    i6 = i;
                }
                if (z) {
                    return -2;
                }
                return i8;
            } else if (z) {
                return -2;
            } else {
                return -1;
            }
        } else {
            i.f("options");
            throw null;
        }
    }
}
