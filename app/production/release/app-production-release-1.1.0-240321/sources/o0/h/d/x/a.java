package o0.h.d.x;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o0.h.d.c;
import o0.h.d.j;
import o0.h.d.l;
import o0.h.d.n;
import o0.h.d.o;
import o0.h.d.p;
import o0.h.d.q;
import o0.h.d.s.b;
import o0.h.d.s.i;
import o0.h.d.x.b.e;
import o0.h.d.x.c.d;
import o0.h.d.x.c.e;
import o0.h.d.x.c.f;

public class a implements l {
    public static final p[] b = new p[0];
    public final e a = new e();

    @Override // o0.h.d.l
    public final n a(c cVar, Map<o0.h.d.e, ?> map) {
        p[] pVarArr;
        o0.h.d.s.e eVar;
        q qVar;
        int i;
        o0.h.d.x.c.a aVar;
        float f;
        float f2;
        float f3;
        int i2;
        int i3;
        if (map == null || !map.containsKey(o0.h.d.e.PURE_BARCODE)) {
            o0.h.d.x.c.c cVar2 = new o0.h.d.x.c.c(cVar.a());
            if (map == null) {
                qVar = null;
            } else {
                qVar = (q) map.get(o0.h.d.e.NEED_RESULT_POINT_CALLBACK);
            }
            cVar2.b = qVar;
            o0.h.d.x.c.e eVar2 = new o0.h.d.x.c.e(cVar2.a, qVar);
            boolean z = map != null && map.containsKey(o0.h.d.e.TRY_HARDER);
            b bVar = eVar2.a;
            int i4 = bVar.g;
            int i5 = bVar.f;
            int i6 = (i4 * 3) / 388;
            if (i6 < 3 || z) {
                i6 = 3;
            }
            int[] iArr = new int[5];
            int i7 = i6 - 1;
            boolean z2 = false;
            while (true) {
                int i8 = 4;
                if (i7 >= i4 || z2) {
                    int size = eVar2.b.size();
                } else {
                    eVar2.b(iArr);
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < i5) {
                        if (eVar2.a.c(i9, i7)) {
                            if ((i10 & 1) == 1) {
                                i10++;
                            }
                            iArr[i10] = iArr[i10] + 1;
                        } else if ((i10 & 1) != 0) {
                            iArr[i10] = iArr[i10] + 1;
                        } else if (i10 != i8) {
                            i10++;
                            iArr[i10] = iArr[i10] + 1;
                        } else if (!o0.h.d.x.c.e.c(iArr) || !eVar2.e(iArr, i7, i9)) {
                            eVar2.g(iArr);
                            i10 = 3;
                        } else {
                            if (eVar2.c) {
                                z2 = eVar2.f();
                            } else {
                                if (eVar2.b.size() > 1) {
                                    Iterator<d> it = eVar2.b.iterator();
                                    d dVar = null;
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        d next = it.next();
                                        if (next.d >= 2) {
                                            if (dVar != null) {
                                                eVar2.c = true;
                                                i2 = 2;
                                                i3 = ((int) (Math.abs(dVar.a - next.a) - Math.abs(dVar.b - next.b))) / 2;
                                                break;
                                            }
                                            dVar = next;
                                        }
                                    }
                                }
                                i2 = 2;
                                i3 = 0;
                                if (i3 > iArr[i2]) {
                                    i7 += (i3 - iArr[i2]) - i2;
                                    i9 = i5 - 1;
                                }
                            }
                            eVar2.b(iArr);
                            i6 = 2;
                            i10 = 0;
                        }
                        i9++;
                        i8 = 4;
                    }
                    if (o0.h.d.x.c.e.c(iArr) && eVar2.e(iArr, i7, i5)) {
                        i6 = iArr[0];
                        if (eVar2.c) {
                            z2 = eVar2.f();
                        }
                    }
                    i7 += i6;
                }
            }
            int size2 = eVar2.b.size();
            if (size2 >= 3) {
                float f4 = 0.0f;
                if (size2 > 3) {
                    float f5 = 0.0f;
                    float f6 = 0.0f;
                    for (d dVar2 : eVar2.b) {
                        float f7 = dVar2.c;
                        f5 += f7;
                        f6 += f7 * f7;
                    }
                    float f8 = (float) size2;
                    float f9 = f5 / f8;
                    Collections.sort(eVar2.b, new e.c(f9, null));
                    float max = Math.max(0.2f * f9, (float) Math.sqrt((double) ((f6 / f8) - (f9 * f9))));
                    int i11 = 0;
                    while (i11 < eVar2.b.size() && eVar2.b.size() > 3) {
                        if (Math.abs(eVar2.b.get(i11).c - f9) > max) {
                            eVar2.b.remove(i11);
                            i11--;
                        }
                        i11++;
                    }
                }
                if (eVar2.b.size() > 3) {
                    for (d dVar3 : eVar2.b) {
                        f4 += dVar3.c;
                    }
                    Collections.sort(eVar2.b, new e.b(f4 / ((float) eVar2.b.size()), null));
                    List<d> list = eVar2.b;
                    i = 3;
                    list.subList(3, list.size()).clear();
                } else {
                    i = 3;
                }
                d[] dVarArr = new d[i];
                dVarArr[0] = eVar2.b.get(0);
                dVarArr[1] = eVar2.b.get(1);
                dVarArr[2] = eVar2.b.get(2);
                p.b(dVarArr);
                f fVar = new f(dVarArr);
                d dVar4 = fVar.b;
                d dVar5 = fVar.c;
                d dVar6 = fVar.a;
                float a2 = (cVar2.a(dVar4, dVar6) + cVar2.a(dVar4, dVar5)) / 2.0f;
                if (a2 >= 1.0f) {
                    int y = ((o0.h.a.c.a.y(o0.h.a.c.a.h(dVar4.a, dVar4.b, dVar6.a, dVar6.b) / a2) + o0.h.a.c.a.y(o0.h.a.c.a.h(dVar4.a, dVar4.b, dVar5.a, dVar5.b) / a2)) / 2) + 7;
                    int i12 = y & 3;
                    if (i12 == 0) {
                        y++;
                    } else if (i12 == 2) {
                        y--;
                    } else if (i12 == 3) {
                        throw j.h;
                    }
                    int[] iArr2 = o0.h.d.x.b.j.e;
                    if (y % 4 == 1) {
                        try {
                            o0.h.d.x.b.j d = o0.h.d.x.b.j.d((y - 17) / 4);
                            int c = d.c() - 7;
                            if (d.b.length > 0) {
                                float f10 = dVar5.a;
                                float f11 = dVar4.a;
                                float f12 = (f10 - f11) + dVar6.a;
                                float f13 = dVar5.b;
                                float f14 = dVar4.b;
                                float f15 = 1.0f - (3.0f / ((float) c));
                                int a3 = (int) o0.b.a.a.a.a(f12, f11, f15, f11);
                                int a4 = (int) o0.b.a.a.a.a((f13 - f14) + dVar6.b, f14, f15, f14);
                                int i13 = 4;
                                while (true) {
                                    if (i13 > 16) {
                                        break;
                                    }
                                    try {
                                        aVar = cVar2.b(a2, a3, a4, (float) i13);
                                        break;
                                    } catch (j unused) {
                                        i13 <<= 1;
                                    }
                                }
                            }
                            aVar = null;
                            float f16 = ((float) y) - 3.5f;
                            if (aVar != null) {
                                f2 = aVar.a;
                                f = aVar.b;
                                f3 = f16 - 3.0f;
                            } else {
                                f2 = (dVar5.a - dVar4.a) + dVar6.a;
                                f = (dVar5.b - dVar4.b) + dVar6.b;
                                f3 = f16;
                            }
                            b a5 = o0.h.d.s.f.a.a(cVar2.a, y, y, i.a(3.5f, 3.5f, f16, 3.5f, f3, f3, 3.5f, f16, dVar4.a, dVar4.b, dVar5.a, dVar5.b, f2, f, dVar6.a, dVar6.b));
                            p[] pVarArr2 = aVar == null ? new p[]{dVar6, dVar4, dVar5} : new p[]{dVar6, dVar4, dVar5, aVar};
                            eVar = this.a.a(a5, map);
                            pVarArr = pVarArr2;
                        } catch (IllegalArgumentException unused2) {
                            throw o0.h.d.f.a();
                        }
                    } else {
                        throw o0.h.d.f.a();
                    }
                } else {
                    throw j.h;
                }
            } else {
                throw j.h;
            }
        } else {
            b a6 = cVar.a();
            int[] j = a6.j();
            int[] d2 = a6.d();
            if (j == null || d2 == null) {
                throw j.h;
            }
            int i14 = a6.g;
            int i15 = a6.f;
            int i16 = j[0];
            int i17 = j[1];
            boolean z3 = true;
            int i18 = 0;
            while (i16 < i15 && i17 < i14) {
                if (z3 != a6.c(i16, i17)) {
                    i18++;
                    if (i18 == 5) {
                        break;
                    }
                    z3 = !z3;
                }
                i16++;
                i17++;
            }
            if (i16 == i15 || i17 == i14) {
                throw j.h;
            }
            float f17 = ((float) (i16 - j[0])) / 7.0f;
            int i19 = j[1];
            int i20 = d2[1];
            int i21 = j[0];
            int i22 = d2[0];
            if (i21 >= i22 || i19 >= i20) {
                throw j.h;
            }
            int i23 = i20 - i19;
            if (i23 == i22 - i21 || (i22 = i21 + i23) < a6.f) {
                int round = Math.round(((float) ((i22 - i21) + 1)) / f17);
                int round2 = Math.round(((float) (i23 + 1)) / f17);
                if (round <= 0 || round2 <= 0) {
                    throw j.h;
                } else if (round2 == round) {
                    int i24 = (int) (f17 / 2.0f);
                    int i25 = i19 + i24;
                    int i26 = i21 + i24;
                    int i27 = (((int) (((float) (round - 1)) * f17)) + i26) - i22;
                    if (i27 > 0) {
                        if (i27 <= i24) {
                            i26 -= i27;
                        } else {
                            throw j.h;
                        }
                    }
                    int i28 = (((int) (((float) (round2 - 1)) * f17)) + i25) - i20;
                    if (i28 > 0) {
                        if (i28 <= i24) {
                            i25 -= i28;
                        } else {
                            throw j.h;
                        }
                    }
                    b bVar2 = new b(round, round2);
                    for (int i29 = 0; i29 < round2; i29++) {
                        int i30 = ((int) (((float) i29) * f17)) + i25;
                        for (int i31 = 0; i31 < round; i31++) {
                            if (a6.c(((int) (((float) i31) * f17)) + i26, i30)) {
                                bVar2.k(i31, i29);
                            }
                        }
                    }
                    eVar = this.a.a(bVar2, map);
                    pVarArr = b;
                } else {
                    throw j.h;
                }
            } else {
                throw j.h;
            }
        }
        Object obj = eVar.f;
        if ((obj instanceof o0.h.d.x.b.i) && ((o0.h.d.x.b.i) obj).a && pVarArr.length >= 3) {
            p pVar = pVarArr[0];
            pVarArr[0] = pVarArr[2];
            pVarArr[2] = pVar;
        }
        n nVar = new n(eVar.c, eVar.a, pVarArr, o0.h.d.a.QR_CODE);
        List<byte[]> list2 = eVar.d;
        if (list2 != null) {
            nVar.b(o.BYTE_SEGMENTS, list2);
        }
        String str = eVar.e;
        if (str != null) {
            nVar.b(o.ERROR_CORRECTION_LEVEL, str);
        }
        if (eVar.g >= 0 && eVar.h >= 0) {
            nVar.b(o.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(eVar.h));
            nVar.b(o.STRUCTURED_APPEND_PARITY, Integer.valueOf(eVar.g));
        }
        return nVar;
    }

    @Override // o0.h.d.l
    public void b() {
    }
}
