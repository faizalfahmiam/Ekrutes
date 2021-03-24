package u0.d;

import java.util.ArrayList;
import u0.f.b.h.c;
import u0.f.b.h.d;
import u0.f.b.h.f;
import u0.f.b.h.h;
import u0.f.b.h.l.n;

public final class a {
    /* JADX WARNING: Code restructure failed: missing block: B:176:0x02d1, code lost:
        if (r3[r17].f.d == r9) goto L_0x02d5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0149, code lost:
        if (r4[r2].f.d == r5) goto L_0x014d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x0218  */
    /* JADX WARNING: Removed duplicated region for block: B:184:0x02ee  */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x0353  */
    /* JADX WARNING: Removed duplicated region for block: B:213:0x037b  */
    /* JADX WARNING: Removed duplicated region for block: B:219:0x038b  */
    /* JADX WARNING: Removed duplicated region for block: B:250:0x0482 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:271:0x04eb A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:304:0x055c  */
    /* JADX WARNING: Removed duplicated region for block: B:305:0x0569  */
    /* JADX WARNING: Removed duplicated region for block: B:312:0x0582  */
    /* JADX WARNING: Removed duplicated region for block: B:315:0x058c  */
    /* JADX WARNING: Removed duplicated region for block: B:321:0x059f  */
    /* JADX WARNING: Removed duplicated region for block: B:324:0x05aa  */
    /* JADX WARNING: Removed duplicated region for block: B:326:0x05b6  */
    /* JADX WARNING: Removed duplicated region for block: B:327:0x05b9  */
    /* JADX WARNING: Removed duplicated region for block: B:331:0x05d7  */
    /* JADX WARNING: Removed duplicated region for block: B:338:0x05eb  */
    /* JADX WARNING: Removed duplicated region for block: B:344:0x05f8  */
    /* JADX WARNING: Removed duplicated region for block: B:367:0x0655  */
    /* JADX WARNING: Removed duplicated region for block: B:368:0x065d  */
    /* JADX WARNING: Removed duplicated region for block: B:371:0x066a  */
    /* JADX WARNING: Removed duplicated region for block: B:372:0x066d  */
    /* JADX WARNING: Removed duplicated region for block: B:387:0x06c9  */
    /* JADX WARNING: Removed duplicated region for block: B:403:0x0726  */
    /* JADX WARNING: Removed duplicated region for block: B:404:0x0729  */
    /* JADX WARNING: Removed duplicated region for block: B:407:0x072f  */
    /* JADX WARNING: Removed duplicated region for block: B:408:0x0732  */
    /* JADX WARNING: Removed duplicated region for block: B:411:0x0738  */
    /* JADX WARNING: Removed duplicated region for block: B:415:0x0747  */
    /* JADX WARNING: Removed duplicated region for block: B:417:0x074a  */
    /* JADX WARNING: Removed duplicated region for block: B:442:0x05d9 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0129  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0139  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x014f  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0152  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(u0.f.b.h.e r36, u0.f.b.d r37, java.util.ArrayList<u0.f.b.h.d> r38, int r39) {
        /*
        // Method dump skipped, instructions count: 1915
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.d.a.a(u0.f.b.h.e, u0.f.b.d, java.util.ArrayList, int):void");
    }

    public static n b(d dVar, int i, ArrayList<n> arrayList, n nVar) {
        c cVar;
        int i2;
        int i3 = i == 0 ? dVar.j0 : dVar.k0;
        int i4 = 0;
        if (i3 != -1 && (nVar == null || i3 != nVar.b)) {
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList.size()) {
                    break;
                }
                n nVar2 = arrayList.get(i5);
                if (nVar2.b == i3) {
                    if (nVar != null) {
                        nVar.d(i, nVar2);
                        arrayList.remove(nVar);
                    }
                    nVar = nVar2;
                } else {
                    i5++;
                }
            }
        } else if (i3 != -1) {
            return nVar;
        }
        if (nVar == null) {
            if (dVar instanceof h) {
                h hVar = (h) dVar;
                int i6 = 0;
                while (true) {
                    if (i6 >= hVar.m0) {
                        i2 = -1;
                        break;
                    }
                    d dVar2 = hVar.l0[i6];
                    if ((i == 0 && (i2 = dVar2.j0) != -1) || (i == 1 && (i2 = dVar2.k0) != -1)) {
                        break;
                    }
                    i6++;
                }
                if (i2 != -1) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= arrayList.size()) {
                            break;
                        }
                        n nVar3 = arrayList.get(i7);
                        if (nVar3.b == i2) {
                            nVar = nVar3;
                            break;
                        }
                        i7++;
                    }
                }
            }
            if (nVar == null) {
                nVar = new n(i);
            }
            arrayList.add(nVar);
        }
        if (nVar.a(dVar)) {
            if (dVar instanceof f) {
                f fVar = (f) dVar;
                c cVar2 = fVar.f59o0;
                if (fVar.f60p0 == 0) {
                    i4 = 1;
                }
                cVar2.b(i4, arrayList, nVar);
            }
            if (i == 0) {
                dVar.j0 = nVar.b;
                dVar.D.b(i, arrayList, nVar);
                cVar = dVar.F;
            } else {
                dVar.k0 = nVar.b;
                dVar.E.b(i, arrayList, nVar);
                dVar.H.b(i, arrayList, nVar);
                cVar = dVar.G;
            }
            cVar.b(i, arrayList, nVar);
            dVar.K.b(i, arrayList, nVar);
        }
        return nVar;
    }

    public static n c(ArrayList<n> arrayList, int i) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            n nVar = arrayList.get(i2);
            if (i == nVar.b) {
                return nVar;
            }
        }
        return null;
    }

    public static boolean d(d.a aVar, d.a aVar2, d.a aVar3, d.a aVar4) {
        d.a aVar5 = d.a.MATCH_PARENT;
        d.a aVar6 = d.a.WRAP_CONTENT;
        d.a aVar7 = d.a.FIXED;
        return (aVar3 == aVar7 || aVar3 == aVar6 || (aVar3 == aVar5 && aVar != aVar6)) || (aVar4 == aVar7 || aVar4 == aVar6 || (aVar4 == aVar5 && aVar2 != aVar6));
    }
}
