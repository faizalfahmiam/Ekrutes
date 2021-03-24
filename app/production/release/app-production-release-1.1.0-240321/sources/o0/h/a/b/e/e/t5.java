package o0.h.a.b.e.e;

import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import o0.b.a.a.a;
import o0.h.a.b.b.p.d;
import sun.misc.Unsafe;

public final class t5<T> implements f6<T> {
    public static final int[] p = new int[0];
    public static final Unsafe q = z6.k();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final o5 e;
    public final boolean f;
    public final boolean g;
    public final int[] h;
    public final int i;
    public final int j;
    public final v5 k;
    public final y4 l;
    public final t6<?, ?> m;
    public final v3<?> n;
    public final l5 o;

    /* JADX WARN: Incorrect args count in method signature: ([I[Ljava/lang/Object;IILo0/h/a/b/e/e/o5;ZZ[IIILo0/h/a/b/e/e/v5;Lo0/h/a/b/e/e/y4;Lo0/h/a/b/e/e/t6<**>;Lo0/h/a/b/e/e/v3<*>;Lo0/h/a/b/e/e/l5;)V */
    public t5(int[] iArr, Object[] objArr, int i2, int i3, o5 o5Var, boolean z, int[] iArr2, int i4, int i5, v5 v5Var, y4 y4Var, t6 t6Var, v3 v3Var, l5 l5Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i2;
        this.d = i3;
        boolean z2 = o5Var instanceof g4;
        this.g = z;
        this.f = v3Var != null && v3Var.e(o5Var);
        this.h = iArr2;
        this.i = i4;
        this.j = i5;
        this.k = v5Var;
        this.l = y4Var;
        this.m = t6Var;
        this.n = v3Var;
        this.e = o5Var;
        this.o = l5Var;
    }

    public static <T> float F(T t, long j2) {
        return ((Float) z6.r(t, j2)).floatValue();
    }

    public static <T> int J(T t, long j2) {
        return ((Integer) z6.r(t, j2)).intValue();
    }

    public static <T> long L(T t, long j2) {
        return ((Long) z6.r(t, j2)).longValue();
    }

    public static s6 M(Object obj) {
        g4 g4Var = (g4) obj;
        s6 s6Var = g4Var.zzb;
        if (s6Var != s6.f) {
            return s6Var;
        }
        s6 c2 = s6.c();
        g4Var.zzb = c2;
        return c2;
    }

    public static <T> boolean N(T t, long j2) {
        return ((Boolean) z6.r(t, j2)).booleanValue();
    }

    /* JADX WARN: Incorrect args count in method signature: <T:Ljava/lang/Object;>(Ljava/lang/Class<TT;>;Lo0/h/a/b/e/e/m5;Lo0/h/a/b/e/e/v5;Lo0/h/a/b/e/e/y4;Lo0/h/a/b/e/e/t6<**>;Lo0/h/a/b/e/e/v3<*>;Lo0/h/a/b/e/e/l5;)Lo0/h/a/b/e/e/t5<TT;>; */
    public static t5 n(m5 m5Var, v5 v5Var, y4 y4Var, t6 t6Var, v3 v3Var, l5 l5Var) {
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        d6 d6Var;
        int i13;
        String str;
        Object[] objArr;
        boolean z;
        int i14;
        int i15;
        int i16;
        Field field;
        int i17;
        char charAt;
        int i18;
        int i19;
        Field field2;
        Field field3;
        int i20;
        char charAt2;
        int i21;
        char charAt3;
        int i22;
        char charAt4;
        int i23;
        char charAt5;
        int i24;
        char charAt6;
        int i25;
        char charAt7;
        int i26;
        char charAt8;
        int i27;
        char charAt9;
        int i28;
        char charAt10;
        int i29;
        char charAt11;
        int i30;
        char charAt12;
        int i31;
        char charAt13;
        if (m5Var instanceof d6) {
            d6 d6Var2 = (d6) m5Var;
            int i32 = 0;
            boolean z2 = ((d6Var2.d & 1) == 1 ? (char) 1 : 2) == 2;
            String str2 = d6Var2.b;
            int length = str2.length();
            if (str2.charAt(0) >= 55296) {
                int i33 = 1;
                while (true) {
                    i2 = i33 + 1;
                    if (str2.charAt(i33) < 55296) {
                        break;
                    }
                    i33 = i2;
                }
            } else {
                i2 = 1;
            }
            int i34 = i2 + 1;
            int charAt14 = str2.charAt(i2);
            if (charAt14 >= 55296) {
                int i35 = charAt14 & 8191;
                int i36 = 13;
                while (true) {
                    i31 = i34 + 1;
                    charAt13 = str2.charAt(i34);
                    if (charAt13 < 55296) {
                        break;
                    }
                    i35 |= (charAt13 & 8191) << i36;
                    i36 += 13;
                    i34 = i31;
                }
                charAt14 = i35 | (charAt13 << i36);
                i34 = i31;
            }
            if (charAt14 == 0) {
                iArr = p;
                i8 = 0;
                i7 = 0;
                i6 = 0;
                i5 = 0;
                i4 = 0;
                i3 = 0;
            } else {
                int i37 = i34 + 1;
                int charAt15 = str2.charAt(i34);
                if (charAt15 >= 55296) {
                    int i38 = charAt15 & 8191;
                    int i39 = 13;
                    while (true) {
                        i30 = i37 + 1;
                        charAt12 = str2.charAt(i37);
                        if (charAt12 < 55296) {
                            break;
                        }
                        i38 |= (charAt12 & 8191) << i39;
                        i39 += 13;
                        i37 = i30;
                    }
                    charAt15 = i38 | (charAt12 << i39);
                    i37 = i30;
                }
                int i40 = i37 + 1;
                int charAt16 = str2.charAt(i37);
                if (charAt16 >= 55296) {
                    int i41 = charAt16 & 8191;
                    int i42 = 13;
                    while (true) {
                        i29 = i40 + 1;
                        charAt11 = str2.charAt(i40);
                        if (charAt11 < 55296) {
                            break;
                        }
                        i41 |= (charAt11 & 8191) << i42;
                        i42 += 13;
                        i40 = i29;
                    }
                    charAt16 = i41 | (charAt11 << i42);
                    i40 = i29;
                }
                int i43 = i40 + 1;
                i7 = str2.charAt(i40);
                if (i7 >= 55296) {
                    int i44 = i7 & 8191;
                    int i45 = 13;
                    while (true) {
                        i28 = i43 + 1;
                        charAt10 = str2.charAt(i43);
                        if (charAt10 < 55296) {
                            break;
                        }
                        i44 |= (charAt10 & 8191) << i45;
                        i45 += 13;
                        i43 = i28;
                    }
                    i7 = i44 | (charAt10 << i45);
                    i43 = i28;
                }
                int i46 = i43 + 1;
                i6 = str2.charAt(i43);
                if (i6 >= 55296) {
                    int i47 = i6 & 8191;
                    int i48 = 13;
                    while (true) {
                        i27 = i46 + 1;
                        charAt9 = str2.charAt(i46);
                        if (charAt9 < 55296) {
                            break;
                        }
                        i47 |= (charAt9 & 8191) << i48;
                        i48 += 13;
                        i46 = i27;
                    }
                    i6 = i47 | (charAt9 << i48);
                    i46 = i27;
                }
                int i49 = i46 + 1;
                i5 = str2.charAt(i46);
                if (i5 >= 55296) {
                    int i50 = i5 & 8191;
                    int i51 = 13;
                    while (true) {
                        i26 = i49 + 1;
                        charAt8 = str2.charAt(i49);
                        if (charAt8 < 55296) {
                            break;
                        }
                        i50 |= (charAt8 & 8191) << i51;
                        i51 += 13;
                        i49 = i26;
                    }
                    i5 = i50 | (charAt8 << i51);
                    i49 = i26;
                }
                int i52 = i49 + 1;
                int charAt17 = str2.charAt(i49);
                if (charAt17 >= 55296) {
                    int i53 = charAt17 & 8191;
                    int i54 = 13;
                    while (true) {
                        i25 = i52 + 1;
                        charAt7 = str2.charAt(i52);
                        if (charAt7 < 55296) {
                            break;
                        }
                        i53 |= (charAt7 & 8191) << i54;
                        i54 += 13;
                        i52 = i25;
                    }
                    charAt17 = i53 | (charAt7 << i54);
                    i52 = i25;
                }
                int i55 = i52 + 1;
                int charAt18 = str2.charAt(i52);
                if (charAt18 >= 55296) {
                    int i56 = charAt18 & 8191;
                    int i57 = 13;
                    while (true) {
                        i24 = i55 + 1;
                        charAt6 = str2.charAt(i55);
                        if (charAt6 < 55296) {
                            break;
                        }
                        i56 |= (charAt6 & 8191) << i57;
                        i57 += 13;
                        i55 = i24;
                    }
                    charAt18 = i56 | (charAt6 << i57);
                    i55 = i24;
                }
                int i58 = i55 + 1;
                i3 = str2.charAt(i55);
                if (i3 >= 55296) {
                    int i59 = i3 & 8191;
                    int i60 = i58;
                    int i61 = 13;
                    while (true) {
                        i23 = i60 + 1;
                        charAt5 = str2.charAt(i60);
                        if (charAt5 < 55296) {
                            break;
                        }
                        i59 |= (charAt5 & 8191) << i61;
                        i61 += 13;
                        i60 = i23;
                    }
                    i3 = i59 | (charAt5 << i61);
                    i58 = i23;
                }
                i4 = (charAt15 << 1) + charAt16;
                i8 = charAt17;
                iArr = new int[(i3 + charAt17 + charAt18)];
                i32 = charAt15;
                i34 = i58;
            }
            Unsafe unsafe = q;
            Object[] objArr2 = d6Var2.c;
            Class<?> cls = d6Var2.a.getClass();
            int[] iArr2 = new int[(i5 * 3)];
            Object[] objArr3 = new Object[(i5 << 1)];
            int i62 = i3 + i8;
            int i63 = i3;
            int i64 = i34;
            int i65 = i62;
            int i66 = 0;
            int i67 = 0;
            while (i64 < length) {
                int i68 = i64 + 1;
                int charAt19 = str2.charAt(i64);
                if (charAt19 >= 55296) {
                    int i69 = charAt19 & 8191;
                    int i70 = i68;
                    int i71 = 13;
                    while (true) {
                        i22 = i70 + 1;
                        charAt4 = str2.charAt(i70);
                        i9 = i3;
                        if (charAt4 < 55296) {
                            break;
                        }
                        i69 |= (charAt4 & 8191) << i71;
                        i71 += 13;
                        i70 = i22;
                        i3 = i9;
                    }
                    charAt19 = i69 | (charAt4 << i71);
                    i10 = i22;
                } else {
                    i9 = i3;
                    i10 = i68;
                }
                int i72 = i10 + 1;
                int charAt20 = str2.charAt(i10);
                if (charAt20 >= 55296) {
                    int i73 = charAt20 & 8191;
                    int i74 = i72;
                    int i75 = 13;
                    while (true) {
                        i21 = i74 + 1;
                        charAt3 = str2.charAt(i74);
                        i11 = i6;
                        if (charAt3 < 55296) {
                            break;
                        }
                        i73 |= (charAt3 & 8191) << i75;
                        i75 += 13;
                        i74 = i21;
                        i6 = i11;
                    }
                    charAt20 = i73 | (charAt3 << i75);
                    i12 = i21;
                } else {
                    i11 = i6;
                    i12 = i72;
                }
                int i76 = charAt20 & 255;
                if ((charAt20 & 1024) != 0) {
                    iArr[i66] = i67;
                    i66++;
                }
                if (i76 >= 51) {
                    int i77 = i12 + 1;
                    int charAt21 = str2.charAt(i12);
                    char c2 = 55296;
                    if (charAt21 >= 55296) {
                        int i78 = 13;
                        int i79 = charAt21 & 8191;
                        int i80 = i77;
                        while (true) {
                            i20 = i80 + 1;
                            charAt2 = str2.charAt(i80);
                            if (charAt2 < c2) {
                                break;
                            }
                            i79 |= (charAt2 & 8191) << i78;
                            i78 += 13;
                            i80 = i20;
                            c2 = 55296;
                        }
                        charAt21 = i79 | (charAt2 << i78);
                        i19 = i20;
                    } else {
                        i19 = i77;
                    }
                    int i81 = i76 - 51;
                    d6Var = d6Var2;
                    if (i81 == 9 || i81 == 17) {
                        objArr3[((i67 / 3) << 1) + 1] = objArr2[i4];
                        i4++;
                    } else if (i81 == 12 && !z2) {
                        objArr3[((i67 / 3) << 1) + 1] = objArr2[i4];
                        i4++;
                    }
                    int i82 = charAt21 << 1;
                    Object obj = objArr2[i82];
                    if (obj instanceof Field) {
                        field2 = (Field) obj;
                    } else {
                        field2 = p(cls, (String) obj);
                        objArr2[i82] = field2;
                    }
                    i15 = (int) unsafe.objectFieldOffset(field2);
                    int i83 = i82 + 1;
                    Object obj2 = objArr2[i83];
                    if (obj2 instanceof Field) {
                        field3 = (Field) obj2;
                    } else {
                        field3 = p(cls, (String) obj2);
                        objArr2[i83] = field3;
                    }
                    int objectFieldOffset = (int) unsafe.objectFieldOffset(field3);
                    str = str2;
                    z = z2;
                    i12 = i19;
                    i13 = i4;
                    i16 = objectFieldOffset;
                    objArr = objArr3;
                    i14 = 0;
                } else {
                    d6Var = d6Var2;
                    int i84 = i4 + 1;
                    Field p2 = p(cls, (String) objArr2[i4]);
                    if (i76 == 9 || i76 == 17) {
                        objArr3[((i67 / 3) << 1) + 1] = p2.getType();
                    } else {
                        if (i76 == 27 || i76 == 49) {
                            i18 = i84 + 1;
                            objArr3[((i67 / 3) << 1) + 1] = objArr2[i84];
                        } else if (i76 == 12 || i76 == 30 || i76 == 44) {
                            if (!z2) {
                                i18 = i84 + 1;
                                objArr3[((i67 / 3) << 1) + 1] = objArr2[i84];
                            }
                        } else if (i76 == 50) {
                            int i85 = i63 + 1;
                            iArr[i63] = i67;
                            int i86 = (i67 / 3) << 1;
                            i18 = i84 + 1;
                            objArr3[i86] = objArr2[i84];
                            if ((charAt20 & 2048) != 0) {
                                i84 = i18 + 1;
                                objArr3[i86 + 1] = objArr2[i18];
                                objArr = objArr3;
                                i63 = i85;
                                z = z2;
                                i15 = (int) unsafe.objectFieldOffset(p2);
                                if ((charAt20 & 4096) == 4096 || i76 > 17) {
                                    i13 = i84;
                                    str = str2;
                                    i16 = 1048575;
                                    i14 = 0;
                                } else {
                                    int i87 = i12 + 1;
                                    int charAt22 = str2.charAt(i12);
                                    if (charAt22 >= 55296) {
                                        int i88 = charAt22 & 8191;
                                        int i89 = 13;
                                        while (true) {
                                            i17 = i87 + 1;
                                            charAt = str2.charAt(i87);
                                            if (charAt < 55296) {
                                                break;
                                            }
                                            i88 |= (charAt & 8191) << i89;
                                            i89 += 13;
                                            i87 = i17;
                                        }
                                        charAt22 = i88 | (charAt << i89);
                                        i87 = i17;
                                    }
                                    int i90 = (charAt22 / 32) + (i32 << 1);
                                    Object obj3 = objArr2[i90];
                                    i13 = i84;
                                    if (obj3 instanceof Field) {
                                        field = (Field) obj3;
                                    } else {
                                        field = p(cls, (String) obj3);
                                        objArr2[i90] = field;
                                    }
                                    str = str2;
                                    i16 = (int) unsafe.objectFieldOffset(field);
                                    i14 = charAt22 % 32;
                                    i12 = i87;
                                }
                                if (i76 >= 18 && i76 <= 49) {
                                    iArr[i65] = i15;
                                    i65++;
                                }
                            } else {
                                i63 = i85;
                            }
                        }
                        i84 = i18;
                    }
                    z = z2;
                    objArr = objArr3;
                    i15 = (int) unsafe.objectFieldOffset(p2);
                    if ((charAt20 & 4096) == 4096) {
                    }
                    i13 = i84;
                    str = str2;
                    i16 = 1048575;
                    i14 = 0;
                    iArr[i65] = i15;
                    i65++;
                }
                int i91 = i67 + 1;
                iArr2[i67] = charAt19;
                int i92 = i91 + 1;
                iArr2[i91] = ((charAt20 & 512) != 0 ? 536870912 : 0) | ((charAt20 & 256) != 0 ? 268435456 : 0) | (i76 << 20) | i15;
                i67 = i92 + 1;
                iArr2[i92] = (i14 << 20) | i16;
                z2 = z;
                i64 = i12;
                i7 = i7;
                length = length;
                i3 = i9;
                i6 = i11;
                objArr3 = objArr;
                str2 = str;
                i4 = i13;
                d6Var2 = d6Var;
            }
            return new t5(iArr2, objArr3, i7, i6, d6Var2.a, z2, iArr, i3, i62, v5Var, y4Var, t6Var, v3Var, l5Var);
        }
        o6 o6Var = (o6) m5Var;
        throw new NoSuchMethodError();
    }

    public static Field p(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(a.b(arrays, name.length() + a.b(str, 40)));
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            throw new RuntimeException(a.l(sb, " not found. Known fields are ", arrays));
        }
    }

    public static List<?> q(Object obj, long j2) {
        return (List) z6.r(obj, j2);
    }

    public static void r(int i2, Object obj, l7 l7Var) {
        if (obj instanceof String) {
            ((p3) l7Var).a.k(i2, (String) obj);
            return;
        }
        ((p3) l7Var).a.h(i2, (g3) obj);
    }

    public static <UT, UB> void s(t6<UT, UB> t6Var, T t, l7 l7Var) {
        t6Var.c(t6Var.e(t), l7Var);
    }

    public static <T> double y(T t, long j2) {
        return ((Double) z6.r(t, j2)).doubleValue();
    }

    public final Object A(int i2) {
        return this.b[(i2 / 3) << 1];
    }

    public final void B(T t, int i2) {
        int i3 = this.a[i2 + 2];
        long j2 = (long) (1048575 & i3);
        if (j2 != 1048575) {
            z6.f.e(t, j2, (1 << (i3 >>> 20)) | z6.b(t, j2));
        }
    }

    public final void C(T t, int i2, int i3) {
        z6.f.e(t, (long) (this.a[i3 + 2] & 1048575), i2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:192:0x043e  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0034  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void D(T r19, o0.h.a.b.e.e.l7 r20) {
        /*
        // Method dump skipped, instructions count: 1256
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.e.e.t5.D(java.lang.Object, o0.h.a.b.e.e.l7):void");
    }

    public final void E(T t, T t2, int i2) {
        int[] iArr = this.a;
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2];
        long j2 = (long) (i3 & 1048575);
        if (w(t2, i4, i2)) {
            Object r = z6.r(t, j2);
            Object r2 = z6.r(t2, j2);
            if (r != null && r2 != null) {
                z6.f(t, j2, j4.c(r, r2));
                C(t, i4, i2);
            } else if (r2 != null) {
                z6.f(t, j2, r2);
                C(t, i4, i2);
            }
        }
    }

    public final k4 G(int i2) {
        return (k4) this.b[((i2 / 3) << 1) + 1];
    }

    public final boolean H(T t, T t2, int i2) {
        return v(t, i2) == v(t2, i2);
    }

    public final int I(int i2) {
        return this.a[i2 + 1];
    }

    public final int K(int i2) {
        return this.a[i2 + 2];
    }

    @Override // o0.h.a.b.e.e.f6
    public final T a() {
        return (T) this.k.b(this.e);
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00ce, code lost:
        if (r3 != null) goto L_0x00e2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00e0, code lost:
        if (r3 != null) goto L_0x00e2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00e2, code lost:
        r7 = r3.hashCode();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00e6, code lost:
        r2 = (r2 * 53) + r7;
     */
    @Override // o0.h.a.b.e.e.f6
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int b(T r9) {
        /*
        // Method dump skipped, instructions count: 476
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.e.e.t5.b(java.lang.Object):int");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v15, resolved type: o0.h.a.b.e.e.f6 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v11, resolved type: o0.h.a.b.e.e.f6 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v22, resolved type: o0.h.a.b.e.e.f6 */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // o0.h.a.b.e.e.f6
    public final boolean c(T t) {
        int i2;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            boolean z = true;
            if (i6 >= this.i) {
                return !this.f || this.n.b(t).m();
            }
            int i7 = this.h[i6];
            int i8 = this.a[i7];
            int I = I(i7);
            int i9 = this.a[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = q.getInt(t, (long) i10);
                }
                i2 = i5;
                i3 = i10;
            } else {
                i3 = i4;
                i2 = i5;
            }
            if (((268435456 & I) != 0) && !x(t, i7, i3, i2, i11)) {
                return false;
            }
            int i12 = (267386880 & I) >>> 20;
            if (i12 != 9 && i12 != 17) {
                if (i12 != 27) {
                    if (i12 == 60 || i12 == 68) {
                        if (w(t, i8, i7) && !o(i7).c(z6.r(t, (long) (I & 1048575)))) {
                            return false;
                        }
                    } else if (i12 != 49) {
                        if (i12 == 50 && !this.o.e(z6.r(t, (long) (I & 1048575))).isEmpty()) {
                            this.o.f(A(i7));
                            throw null;
                        }
                    }
                }
                List list = (List) z6.r(t, (long) (I & 1048575));
                if (!list.isEmpty()) {
                    f6 o2 = o(i7);
                    int i13 = 0;
                    while (true) {
                        if (i13 >= list.size()) {
                            break;
                        } else if (!o2.c(list.get(i13))) {
                            z = false;
                            break;
                        } else {
                            i13++;
                        }
                    }
                }
                if (!z) {
                    return false;
                }
            } else if (x(t, i7, i3, i2, i11) && !o(i7).c(z6.r(t, (long) (I & 1048575)))) {
                return false;
            }
            i6++;
            i4 = i3;
            i5 = i2;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x005c, code lost:
        if (o0.h.a.b.e.e.h6.j(o0.h.a.b.e.e.z6.r(r10, r6), o0.h.a.b.e.e.z6.r(r11, r6)) != false) goto L_0x01b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0070, code lost:
        if (o0.h.a.b.e.e.z6.i(r10, r6) == o0.h.a.b.e.e.z6.i(r11, r6)) goto L_0x01b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0082, code lost:
        if (o0.h.a.b.e.e.z6.b(r10, r6) == o0.h.a.b.e.e.z6.b(r11, r6)) goto L_0x01b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0096, code lost:
        if (o0.h.a.b.e.e.z6.i(r10, r6) == o0.h.a.b.e.e.z6.i(r11, r6)) goto L_0x01b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00a8, code lost:
        if (o0.h.a.b.e.e.z6.b(r10, r6) == o0.h.a.b.e.e.z6.b(r11, r6)) goto L_0x01b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00ba, code lost:
        if (o0.h.a.b.e.e.z6.b(r10, r6) == o0.h.a.b.e.e.z6.b(r11, r6)) goto L_0x01b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00cc, code lost:
        if (o0.h.a.b.e.e.z6.b(r10, r6) == o0.h.a.b.e.e.z6.b(r11, r6)) goto L_0x01b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00e2, code lost:
        if (o0.h.a.b.e.e.h6.j(o0.h.a.b.e.e.z6.r(r10, r6), o0.h.a.b.e.e.z6.r(r11, r6)) != false) goto L_0x01b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00f8, code lost:
        if (o0.h.a.b.e.e.h6.j(o0.h.a.b.e.e.z6.r(r10, r6), o0.h.a.b.e.e.z6.r(r11, r6)) != false) goto L_0x01b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x010e, code lost:
        if (o0.h.a.b.e.e.h6.j(o0.h.a.b.e.e.z6.r(r10, r6), o0.h.a.b.e.e.z6.r(r11, r6)) != false) goto L_0x01b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0120, code lost:
        if (o0.h.a.b.e.e.z6.m(r10, r6) == o0.h.a.b.e.e.z6.m(r11, r6)) goto L_0x01b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0132, code lost:
        if (o0.h.a.b.e.e.z6.b(r10, r6) == o0.h.a.b.e.e.z6.b(r11, r6)) goto L_0x01b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0146, code lost:
        if (o0.h.a.b.e.e.z6.i(r10, r6) == o0.h.a.b.e.e.z6.i(r11, r6)) goto L_0x01b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0157, code lost:
        if (o0.h.a.b.e.e.z6.b(r10, r6) == o0.h.a.b.e.e.z6.b(r11, r6)) goto L_0x01b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x016a, code lost:
        if (o0.h.a.b.e.e.z6.i(r10, r6) == o0.h.a.b.e.e.z6.i(r11, r6)) goto L_0x01b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x017d, code lost:
        if (o0.h.a.b.e.e.z6.i(r10, r6) == o0.h.a.b.e.e.z6.i(r11, r6)) goto L_0x01b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0196, code lost:
        if (java.lang.Float.floatToIntBits(o0.h.a.b.e.e.z6.n(r10, r6)) == java.lang.Float.floatToIntBits(o0.h.a.b.e.e.z6.n(r11, r6))) goto L_0x01b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01b1, code lost:
        if (java.lang.Double.doubleToLongBits(o0.h.a.b.e.e.z6.q(r10, r6)) == java.lang.Double.doubleToLongBits(o0.h.a.b.e.e.z6.q(r11, r6))) goto L_0x01b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0038, code lost:
        if (o0.h.a.b.e.e.h6.j(o0.h.a.b.e.e.z6.r(r10, r6), o0.h.a.b.e.e.z6.r(r11, r6)) != false) goto L_0x01b4;
     */
    @Override // o0.h.a.b.e.e.f6
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d(T r10, T r11) {
        /*
        // Method dump skipped, instructions count: 626
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.e.e.t5.d(java.lang.Object, java.lang.Object):boolean");
    }

    @Override // o0.h.a.b.e.e.f6
    public final void e(T t) {
        int i2;
        int i3 = this.i;
        while (true) {
            i2 = this.j;
            if (i3 >= i2) {
                break;
            }
            long I = (long) (I(this.h[i3]) & 1048575);
            Object r = z6.r(t, I);
            if (r != null) {
                z6.f(t, I, this.o.h(r));
            }
            i3++;
        }
        int length = this.h.length;
        while (i2 < length) {
            this.l.b(t, (long) this.h[i2]);
            i2++;
        }
        this.m.h(t);
        if (this.f) {
            this.n.g(t);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:137:0x02ff, code lost:
        if ((r5 instanceof o0.h.a.b.e.e.g3) != false) goto L_0x0301;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x0309, code lost:
        r5 = o0.h.a.b.e.e.n3.o(r8, (java.lang.String) r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:207:0x0422, code lost:
        if ((r8 instanceof o0.h.a.b.e.e.g3) != false) goto L_0x0691;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:308:0x068f, code lost:
        if ((r8 instanceof o0.h.a.b.e.e.g3) != false) goto L_0x0691;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:310:0x0698, code lost:
        r8 = o0.h.a.b.e.e.n3.o(r10, (java.lang.String) r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x009a, code lost:
        if ((r5 instanceof o0.h.a.b.e.e.g3) != false) goto L_0x0301;
     */
    @Override // o0.h.a.b.e.e.f6
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int f(T r15) {
        /*
        // Method dump skipped, instructions count: 2162
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.e.e.t5.f(java.lang.Object):int");
    }

    @Override // o0.h.a.b.e.e.f6
    public final void g(T t, T t2) {
        Objects.requireNonNull(t2);
        for (int i2 = 0; i2 < this.a.length; i2 += 3) {
            int I = I(i2);
            long j2 = (long) (1048575 & I);
            int i3 = this.a[i2];
            switch ((I & 267386880) >>> 20) {
                case 0:
                    if (v(t2, i2)) {
                        z6.d(t, j2, z6.q(t2, j2));
                        B(t, i2);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (v(t2, i2)) {
                        z6.f.d(t, j2, z6.n(t2, j2));
                        B(t, i2);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (!v(t2, i2)) {
                        break;
                    }
                    z6.e(t, j2, z6.i(t2, j2));
                    B(t, i2);
                    break;
                case 3:
                    if (!v(t2, i2)) {
                        break;
                    }
                    z6.e(t, j2, z6.i(t2, j2));
                    B(t, i2);
                    break;
                case 4:
                    if (!v(t2, i2)) {
                        break;
                    }
                    z6.f.e(t, j2, z6.b(t2, j2));
                    B(t, i2);
                    break;
                case 5:
                    if (!v(t2, i2)) {
                        break;
                    }
                    z6.e(t, j2, z6.i(t2, j2));
                    B(t, i2);
                    break;
                case 6:
                    if (!v(t2, i2)) {
                        break;
                    }
                    z6.f.e(t, j2, z6.b(t2, j2));
                    B(t, i2);
                    break;
                case 7:
                    if (v(t2, i2)) {
                        z6.f.g(t, j2, z6.m(t2, j2));
                        B(t, i2);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!v(t2, i2)) {
                        break;
                    }
                    z6.f(t, j2, z6.r(t2, j2));
                    B(t, i2);
                    break;
                case 9:
                case 17:
                    u(t, t2, i2);
                    break;
                case 10:
                    if (!v(t2, i2)) {
                        break;
                    }
                    z6.f(t, j2, z6.r(t2, j2));
                    B(t, i2);
                    break;
                case 11:
                    if (!v(t2, i2)) {
                        break;
                    }
                    z6.f.e(t, j2, z6.b(t2, j2));
                    B(t, i2);
                    break;
                case 12:
                    if (!v(t2, i2)) {
                        break;
                    }
                    z6.f.e(t, j2, z6.b(t2, j2));
                    B(t, i2);
                    break;
                case 13:
                    if (!v(t2, i2)) {
                        break;
                    }
                    z6.f.e(t, j2, z6.b(t2, j2));
                    B(t, i2);
                    break;
                case 14:
                    if (!v(t2, i2)) {
                        break;
                    }
                    z6.e(t, j2, z6.i(t2, j2));
                    B(t, i2);
                    break;
                case 15:
                    if (!v(t2, i2)) {
                        break;
                    }
                    z6.f.e(t, j2, z6.b(t2, j2));
                    B(t, i2);
                    break;
                case 16:
                    if (!v(t2, i2)) {
                        break;
                    }
                    z6.e(t, j2, z6.i(t2, j2));
                    B(t, i2);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.l.a(t, t2, j2);
                    break;
                case 50:
                    l5 l5Var = this.o;
                    Class<?> cls = h6.a;
                    z6.f(t, j2, l5Var.d(z6.r(t, j2), z6.r(t2, j2)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (!w(t2, i3, i2)) {
                        break;
                    }
                    z6.f(t, j2, z6.r(t2, j2));
                    C(t, i3, i2);
                    break;
                case 60:
                case R.styleable.AppCompatTheme_editTextStyle:
                    E(t, t2, i2);
                    break;
                case 61:
                case R.styleable.AppCompatTheme_dividerHorizontal:
                case R.styleable.AppCompatTheme_dividerVertical:
                case R.styleable.AppCompatTheme_dropDownListViewStyle:
                case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight:
                case R.styleable.AppCompatTheme_editTextBackground:
                case R.styleable.AppCompatTheme_editTextColor:
                    if (!w(t2, i3, i2)) {
                        break;
                    }
                    z6.f(t, j2, z6.r(t2, j2));
                    C(t, i3, i2);
                    break;
            }
        }
        t6<?, ?> t6Var = this.m;
        Class<?> cls2 = h6.a;
        t6Var.d(t, t6Var.g(t6Var.e(t), t6Var.e(t2)));
        if (this.f) {
            h6.i(this.n, t, t2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x04fd  */
    @Override // o0.h.a.b.e.e.f6
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h(T r13, o0.h.a.b.e.e.l7 r14) {
        /*
        // Method dump skipped, instructions count: 1450
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.e.e.t5.h(java.lang.Object, o0.h.a.b.e.e.l7):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v16, types: [int] */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x0333, code lost:
        if (r0 == r0) goto L_0x037c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x037a, code lost:
        if (r0 == r15) goto L_0x037c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x005d  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // o0.h.a.b.e.e.f6
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(T r29, byte[] r30, int r31, int r32, o0.h.a.b.e.e.c3 r33) {
        /*
        // Method dump skipped, instructions count: 1032
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.e.e.t5.i(java.lang.Object, byte[], int, int, o0.h.a.b.e.e.c3):void");
    }

    public final int j(T t, byte[] bArr, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j2, int i9, c3 c3Var) {
        int i10;
        Object obj;
        Object obj2;
        Object obj3;
        long j3;
        int i11;
        Unsafe unsafe = q;
        long j4 = (long) (this.a[i9 + 2] & 1048575);
        boolean z = true;
        switch (i8) {
            case 51:
                if (i6 == 1) {
                    obj = Double.valueOf(Double.longBitsToDouble(d.N(bArr, i2)));
                    unsafe.putObject(t, j2, obj);
                    i10 = i2 + 8;
                    unsafe.putInt(t, j4, i5);
                    return i10;
                }
                return i2;
            case 52:
                if (i6 == 5) {
                    obj2 = Float.valueOf(Float.intBitsToFloat(d.s(bArr, i2)));
                    unsafe.putObject(t, j2, obj2);
                    i10 = i2 + 4;
                    unsafe.putInt(t, j4, i5);
                    return i10;
                }
                return i2;
            case 53:
            case 54:
                if (i6 == 0) {
                    i10 = d.M(bArr, i2, c3Var);
                    j3 = c3Var.b;
                    obj3 = Long.valueOf(j3);
                    unsafe.putObject(t, j2, obj3);
                    unsafe.putInt(t, j4, i5);
                    return i10;
                }
                return i2;
            case 55:
            case R.styleable.AppCompatTheme_dividerHorizontal:
                if (i6 == 0) {
                    i10 = d.t(bArr, i2, c3Var);
                    i11 = c3Var.a;
                    obj3 = Integer.valueOf(i11);
                    unsafe.putObject(t, j2, obj3);
                    unsafe.putInt(t, j4, i5);
                    return i10;
                }
                return i2;
            case 56:
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight:
                if (i6 == 1) {
                    obj = Long.valueOf(d.N(bArr, i2));
                    unsafe.putObject(t, j2, obj);
                    i10 = i2 + 8;
                    unsafe.putInt(t, j4, i5);
                    return i10;
                }
                return i2;
            case 57:
            case R.styleable.AppCompatTheme_dropDownListViewStyle:
                if (i6 == 5) {
                    obj2 = Integer.valueOf(d.s(bArr, i2));
                    unsafe.putObject(t, j2, obj2);
                    i10 = i2 + 4;
                    unsafe.putInt(t, j4, i5);
                    return i10;
                }
                return i2;
            case 58:
                if (i6 == 0) {
                    i10 = d.M(bArr, i2, c3Var);
                    if (c3Var.b == 0) {
                        z = false;
                    }
                    obj3 = Boolean.valueOf(z);
                    unsafe.putObject(t, j2, obj3);
                    unsafe.putInt(t, j4, i5);
                    return i10;
                }
                return i2;
            case 59:
                if (i6 == 2) {
                    i10 = d.t(bArr, i2, c3Var);
                    int i12 = c3Var.a;
                    if (i12 == 0) {
                        obj3 = BuildConfig.FLAVOR;
                        unsafe.putObject(t, j2, obj3);
                        unsafe.putInt(t, j4, i5);
                        return i10;
                    } else if ((i7 & 536870912) == 0 || a7.b(bArr, i10, i10 + i12)) {
                        unsafe.putObject(t, j2, new String(bArr, i10, i12, j4.a));
                        i10 += i12;
                        unsafe.putInt(t, j4, i5);
                        return i10;
                    } else {
                        throw n4.e();
                    }
                }
                return i2;
            case 60:
                if (i6 == 2) {
                    i10 = d.r(o(i9), bArr, i2, i3, c3Var);
                    Object object = unsafe.getInt(t, j4) == i5 ? unsafe.getObject(t, j2) : null;
                    obj3 = c3Var.c;
                    if (object != null) {
                        obj3 = j4.c(object, obj3);
                    }
                    unsafe.putObject(t, j2, obj3);
                    unsafe.putInt(t, j4, i5);
                    return i10;
                }
                return i2;
            case 61:
                if (i6 == 2) {
                    i10 = d.R(bArr, i2, c3Var);
                    obj3 = c3Var.c;
                    unsafe.putObject(t, j2, obj3);
                    unsafe.putInt(t, j4, i5);
                    return i10;
                }
                return i2;
            case R.styleable.AppCompatTheme_dividerVertical:
                if (i6 == 0) {
                    int t2 = d.t(bArr, i2, c3Var);
                    int i13 = c3Var.a;
                    k4 k4Var = (k4) this.b[((i9 / 3) << 1) + 1];
                    if (k4Var == null || k4Var.c(i13)) {
                        unsafe.putObject(t, j2, Integer.valueOf(i13));
                        i10 = t2;
                        unsafe.putInt(t, j4, i5);
                        return i10;
                    }
                    M(t).a(i4, Long.valueOf((long) i13));
                    return t2;
                }
                return i2;
            case R.styleable.AppCompatTheme_editTextBackground:
                if (i6 == 0) {
                    i10 = d.t(bArr, i2, c3Var);
                    i11 = m3.b(c3Var.a);
                    obj3 = Integer.valueOf(i11);
                    unsafe.putObject(t, j2, obj3);
                    unsafe.putInt(t, j4, i5);
                    return i10;
                }
                return i2;
            case R.styleable.AppCompatTheme_editTextColor:
                if (i6 == 0) {
                    i10 = d.M(bArr, i2, c3Var);
                    j3 = m3.a(c3Var.b);
                    obj3 = Long.valueOf(j3);
                    unsafe.putObject(t, j2, obj3);
                    unsafe.putInt(t, j4, i5);
                    return i10;
                }
                return i2;
            case R.styleable.AppCompatTheme_editTextStyle:
                if (i6 == 3) {
                    i10 = d.q(o(i9), bArr, i2, i3, (i4 & -8) | 4, c3Var);
                    Object object2 = unsafe.getInt(t, j4) == i5 ? unsafe.getObject(t, j2) : null;
                    obj3 = c3Var.c;
                    if (object2 != null) {
                        obj3 = j4.c(object2, obj3);
                    }
                    unsafe.putObject(t, j2, obj3);
                    unsafe.putInt(t, j4, i5);
                    return i10;
                }
                return i2;
            default:
                return i2;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:256:0x015e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:258:0x016f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:259:0x0193 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:260:0x016f */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x02db, code lost:
        if (r32.b != 0) goto L_0x02f6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x02de, code lost:
        r4 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x02df, code lost:
        r13.g(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x02e2, code lost:
        if (r1 >= r22) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x02e4, code lost:
        r4 = o0.h.a.b.b.p.d.t(r20, r1, r32);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x02ea, code lost:
        if (r23 != r32.a) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x02ec, code lost:
        r1 = o0.h.a.b.b.p.d.M(r20, r4, r32);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x02f4, code lost:
        if (r32.b == 0) goto L_0x02de;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x02f6, code lost:
        r4 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:282:?, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:283:?, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:285:?, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:286:?, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01aa, code lost:
        if (r4 == 0) goto L_0x01cd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x01ad, code lost:
        r13.add(o0.h.a.b.e.e.g3.j(r20, r1, r4));
        r1 = r1 + r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01b5, code lost:
        if (r1 >= r22) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x01b7, code lost:
        r4 = o0.h.a.b.b.p.d.t(r20, r1, r32);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01bd, code lost:
        if (r23 != r32.a) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01bf, code lost:
        r1 = o0.h.a.b.b.p.d.t(r20, r4, r32);
        r4 = r32.a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x01c5, code lost:
        if (r4 < 0) goto L_0x01d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01c9, code lost:
        if (r4 > (r20.length - r1)) goto L_0x01d3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01cb, code lost:
        if (r4 != 0) goto L_0x01ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x01cd, code lost:
        r13.add(o0.h.a.b.e.e.g3.g);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x01d7, code lost:
        throw o0.h.a.b.e.e.n4.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01dc, code lost:
        throw o0.h.a.b.e.e.n4.b();
     */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x0226  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x026a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int k(T r19, byte[] r20, int r21, int r22, int r23, int r24, int r25, int r26, long r27, int r29, long r30, o0.h.a.b.e.e.c3 r32) {
        /*
        // Method dump skipped, instructions count: 1166
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.e.e.t5.k(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, o0.h.a.b.e.e.c3):int");
    }

    public final <K, V> int l(T t, byte[] bArr, int i2, int i3, int i4, long j2, c3 c3Var) {
        Unsafe unsafe = q;
        Object obj = this.b[(i4 / 3) << 1];
        Object object = unsafe.getObject(t, j2);
        if (this.o.c(object)) {
            Object g2 = this.o.g(obj);
            this.o.d(g2, object);
            unsafe.putObject(t, j2, g2);
            object = g2;
        }
        this.o.f(obj);
        this.o.b(object);
        int t2 = d.t(bArr, i2, c3Var);
        int i5 = c3Var.a;
        if (i5 < 0 || i5 > i3 - t2) {
            throw n4.a();
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v20, types: [int] */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x041e, code lost:
        if (r0 == r10) goto L_0x0477;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x0475, code lost:
        if (r0 == r15) goto L_0x0477;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x0477, code lost:
        r10 = r0;
     */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int m(T r30, byte[] r31, int r32, int r33, int r34, o0.h.a.b.e.e.c3 r35) {
        /*
        // Method dump skipped, instructions count: 1512
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.e.e.t5.m(java.lang.Object, byte[], int, int, int, o0.h.a.b.e.e.c3):int");
    }

    public final f6 o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        f6 f6Var = (f6) objArr[i3];
        if (f6Var != null) {
            return f6Var;
        }
        f6<T> a2 = c6.c.a((Class) objArr[i3 + 1]);
        this.b[i3] = a2;
        return a2;
    }

    public final <K, V> void t(l7 l7Var, int i2, Object obj, int i3) {
        if (obj != null) {
            this.o.f(this.b[(i3 / 3) << 1]);
            Map<?, ?> e2 = this.o.e(obj);
            p3 p3Var = (p3) l7Var;
            Objects.requireNonNull(p3Var);
            Iterator<Map.Entry<?, ?>> it = e2.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry<?, ?> next = it.next();
                p3Var.a.f(i2, 2);
                next.getKey();
                next.getValue();
                throw null;
            }
        }
    }

    public final void u(T t, T t2, int i2) {
        long j2 = (long) (this.a[i2 + 1] & 1048575);
        if (v(t2, i2)) {
            Object r = z6.r(t, j2);
            Object r2 = z6.r(t2, j2);
            if (r != null && r2 != null) {
                z6.f(t, j2, j4.c(r, r2));
                B(t, i2);
            } else if (r2 != null) {
                z6.f(t, j2, r2);
                B(t, i2);
            }
        }
    }

    public final boolean v(T t, int i2) {
        int[] iArr = this.a;
        int i3 = iArr[i2 + 2];
        long j2 = (long) (i3 & 1048575);
        if (j2 == 1048575) {
            int i4 = iArr[i2 + 1];
            long j3 = (long) (i4 & 1048575);
            switch ((i4 & 267386880) >>> 20) {
                case 0:
                    return z6.q(t, j3) != 0.0d;
                case 1:
                    return z6.n(t, j3) != 0.0f;
                case 2:
                    return z6.i(t, j3) != 0;
                case 3:
                    return z6.i(t, j3) != 0;
                case 4:
                    return z6.b(t, j3) != 0;
                case 5:
                    return z6.i(t, j3) != 0;
                case 6:
                    return z6.b(t, j3) != 0;
                case 7:
                    return z6.m(t, j3);
                case 8:
                    Object r = z6.r(t, j3);
                    if (r instanceof String) {
                        return !((String) r).isEmpty();
                    }
                    if (r instanceof g3) {
                        return !g3.g.equals(r);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    return z6.r(t, j3) != null;
                case 10:
                    return !g3.g.equals(z6.r(t, j3));
                case 11:
                    return z6.b(t, j3) != 0;
                case 12:
                    return z6.b(t, j3) != 0;
                case 13:
                    return z6.b(t, j3) != 0;
                case 14:
                    return z6.i(t, j3) != 0;
                case 15:
                    return z6.b(t, j3) != 0;
                case 16:
                    return z6.i(t, j3) != 0;
                case 17:
                    return z6.r(t, j3) != null;
                default:
                    throw new IllegalArgumentException();
            }
        } else {
            return (z6.b(t, j2) & (1 << (i3 >>> 20))) != 0;
        }
    }

    public final boolean w(T t, int i2, int i3) {
        return z6.b(t, (long) (this.a[i3 + 2] & 1048575)) == i2;
    }

    public final boolean x(T t, int i2, int i3, int i4, int i5) {
        return i3 == 1048575 ? v(t, i2) : (i4 & i5) != 0;
    }

    public final int z(int i2, int i3) {
        int length = (this.a.length / 3) - 1;
        while (i3 <= length) {
            int i4 = (length + i3) >>> 1;
            int i5 = i4 * 3;
            int i6 = this.a[i5];
            if (i2 == i6) {
                return i5;
            }
            if (i2 < i6) {
                length = i4 - 1;
            } else {
                i3 = i4 + 1;
            }
        }
        return -1;
    }
}
