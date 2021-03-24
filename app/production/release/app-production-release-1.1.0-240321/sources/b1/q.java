package b1;

import java.util.List;
import java.util.RandomAccess;
import p0.v.b;
import p0.z.c.f;

public final class q extends b<j> implements RandomAccess {
    public static final a h = new a(null);
    public final j[] f;
    public final int[] g;

    public static final class a {
        public a(f fVar) {
        }

        public final void a(long j, f fVar, int i, List<? extends j> list, int i2, int i3, List<Integer> list2) {
            int i4;
            int i5;
            int i6;
            int i7;
            f fVar2;
            int i8 = i;
            if (i2 < i3) {
                for (int i9 = i2; i9 < i3; i9++) {
                    if (!(((j) list.get(i9)).m() >= i8)) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                }
                j jVar = (j) list.get(i2);
                j jVar2 = (j) list.get(i3 - 1);
                if (i8 == jVar.m()) {
                    int i10 = i2 + 1;
                    i4 = i10;
                    i5 = list2.get(i2).intValue();
                    jVar = (j) list.get(i10);
                } else {
                    i4 = i2;
                    i5 = -1;
                }
                if (jVar.t(i8) != jVar2.t(i8)) {
                    int i11 = 1;
                    for (int i12 = i4 + 1; i12 < i3; i12++) {
                        if (((j) list.get(i12 - 1)).t(i8) != ((j) list.get(i12)).t(i8)) {
                            i11++;
                        }
                    }
                    long b = b(fVar) + j + ((long) 2) + ((long) (i11 * 2));
                    fVar.o0(i11);
                    fVar.o0(i5);
                    for (int i13 = i4; i13 < i3; i13++) {
                        byte t = ((j) list.get(i13)).t(i8);
                        if (i13 == i4 || t != ((j) list.get(i13 - 1)).t(i8)) {
                            fVar.o0(t & 255);
                        }
                    }
                    f fVar3 = new f();
                    while (i4 < i3) {
                        byte t2 = ((j) list.get(i4)).t(i8);
                        int i14 = i4 + 1;
                        int i15 = i14;
                        while (true) {
                            if (i15 >= i3) {
                                i6 = i3;
                                break;
                            } else if (t2 != ((j) list.get(i15)).t(i8)) {
                                i6 = i15;
                                break;
                            } else {
                                i15++;
                            }
                        }
                        if (i14 == i6 && i8 + 1 == ((j) list.get(i4)).m()) {
                            fVar.o0(list2.get(i4).intValue());
                            i7 = i6;
                            fVar2 = fVar3;
                        } else {
                            fVar.o0(((int) (b(fVar3) + b)) * -1);
                            i7 = i6;
                            fVar2 = fVar3;
                            a(b, fVar3, i8 + 1, list, i4, i6, list2);
                        }
                        fVar3 = fVar2;
                        i4 = i7;
                    }
                    fVar.n(fVar3);
                    return;
                }
                int min = Math.min(jVar.m(), jVar2.m());
                int i16 = i8;
                int i17 = 0;
                while (i16 < min && jVar.t(i16) == jVar2.t(i16)) {
                    i17++;
                    i16++;
                }
                long b2 = b(fVar) + j + ((long) 2) + ((long) i17) + 1;
                fVar.o0(-i17);
                fVar.o0(i5);
                int i18 = i8 + i17;
                while (i8 < i18) {
                    fVar.o0(jVar.t(i8) & 255);
                    i8++;
                }
                if (i4 + 1 == i3) {
                    if (i18 == ((j) list.get(i4)).m()) {
                        fVar.o0(list2.get(i4).intValue());
                        return;
                    }
                    throw new IllegalStateException("Check failed.".toString());
                }
                f fVar4 = new f();
                fVar.o0(((int) (b(fVar4) + b2)) * -1);
                a(b2, fVar4, i18, list, i4, i3, list2);
                fVar.n(fVar4);
                return;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        public final long b(f fVar) {
            return fVar.g / ((long) 4);
        }
    }

    public q(j[] jVarArr, int[] iArr, f fVar) {
        this.f = jVarArr;
        this.g = iArr;
    }

    @Override // p0.v.a
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof j) {
            return super.contains((j) obj);
        }
        return false;
    }

    @Override // p0.v.a
    public int f() {
        return this.f.length;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.List, p0.v.b
    public j get(int i) {
        return this.f[i];
    }

    @Override // p0.v.b
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof j) {
            return super.indexOf((j) obj);
        }
        return -1;
    }

    @Override // p0.v.b
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof j) {
            return super.lastIndexOf((j) obj);
        }
        return -1;
    }
}
