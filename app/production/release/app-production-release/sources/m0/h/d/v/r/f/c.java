package m0.h.d.v.r.f;

import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import m0.h.d.n;
import m0.h.d.p;
import m0.h.d.v.r.a;
import m0.h.d.v.r.b;
import m0.h.d.v.r.f.d.d;
import m0.h.d.v.r.f.d.e;
import m0.h.d.v.r.f.d.g;
import m0.h.d.v.r.f.d.j;
import m0.h.d.v.r.f.d.k;
import m0.h.d.v.r.f.d.s;

public final class c extends a {
    public static final int[] k = {7, 5, 4, 3, 1};
    public static final int[] l = {4, 20, 52, R.styleable.AppCompatTheme_textAppearancePopupMenuHeader, 204};
    public static final int[] m = {0, 348, 1388, 2948, 3988};
    public static final int[][] n = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};
    public static final int[][] o = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, R.styleable.AppCompatTheme_windowFixedHeightMajor, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, R.styleable.AppCompatTheme_windowActionModeOverlay, 140, 209, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{185, 133, 188, 142, 4, 12, 36, R.styleable.AppCompatTheme_textColorAlertDialogListItem}, new int[]{R.styleable.AppCompatTheme_tooltipFrameBackground, 128, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, R.styleable.AppCompatTheme_windowMinWidthMinor, 158, 52, 156}, new int[]{46, 138, 203, 187, 139, 206, 196, 166}, new int[]{76, 17, 51, 153, 37, R.styleable.AppCompatTheme_toolbarStyle, R.styleable.AppCompatTheme_windowMinWidthMajor, 155}, new int[]{43, 129, 176, R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu, R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, R.styleable.AppCompatTheme_windowFixedHeightMinor, 146}, new int[]{16, 48, 144, 10, 30, 90, 59, 177}, new int[]{R.styleable.AppCompatTheme_textColorSearchUrl, R.styleable.AppCompatTheme_windowActionBarOverlay, 137, 200, 178, R.styleable.AppCompatTheme_tooltipForegroundColor, 125, 164}, new int[]{70, 210, 208, 202, 184, 130, 179, R.styleable.AppCompatTheme_windowActionBar}, new int[]{134, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, 154, 40}, new int[]{R.styleable.AppCompatTheme_windowFixedWidthMajor, 149, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{R.styleable.AppCompatTheme_textAppearanceListItemSmall, 98, 83, 38, R.styleable.AppCompatTheme_viewInflaterClass, 131, 182, R.styleable.AppCompatTheme_windowNoTitle}, new int[]{161, 61, 183, 127, 170, 88, 53, 159}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, 194, 160, 58, 174, 100, 89}};
    public static final int[][] p = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};
    public final List<a> g = new ArrayList(11);
    public final List<b> h = new ArrayList();
    public final int[] i = new int[2];
    public boolean j;

    public static n o(List<a> list) {
        j jVar;
        int size = (list.size() << 1) - 1;
        if (list.get(list.size() - 1).b == null) {
            size--;
        }
        m0.h.d.s.a aVar = new m0.h.d.s.a(size * 12);
        int i2 = list.get(0).b.a;
        int i3 = 0;
        for (int i4 = 11; i4 >= 0; i4--) {
            if (((1 << i4) & i2) != 0) {
                aVar.k(i3);
            }
            i3++;
        }
        for (int i5 = 1; i5 < list.size(); i5++) {
            a aVar2 = list.get(i5);
            int i6 = aVar2.a.a;
            for (int i7 = 11; i7 >= 0; i7--) {
                if (((1 << i7) & i6) != 0) {
                    aVar.k(i3);
                }
                i3++;
            }
            b bVar = aVar2.b;
            if (bVar != null) {
                int i8 = bVar.a;
                for (int i9 = 11; i9 >= 0; i9--) {
                    if (((1 << i9) & i8) != 0) {
                        aVar.k(i3);
                    }
                    i3++;
                }
            }
        }
        if (aVar.b(1)) {
            jVar = new g(aVar);
        } else if (!aVar.b(2)) {
            jVar = new k(aVar);
        } else {
            int d = s.d(aVar, 1, 4);
            if (d == 4) {
                jVar = new m0.h.d.v.r.f.d.a(aVar);
            } else if (d != 5) {
                int d2 = s.d(aVar, 1, 5);
                if (d2 == 12) {
                    jVar = new m0.h.d.v.r.f.d.c(aVar);
                } else if (d2 != 13) {
                    switch (s.d(aVar, 1, 7)) {
                        case 56:
                            jVar = new e(aVar, "310", "11");
                            break;
                        case 57:
                            jVar = new e(aVar, "320", "11");
                            break;
                        case 58:
                            jVar = new e(aVar, "310", "13");
                            break;
                        case 59:
                            jVar = new e(aVar, "320", "13");
                            break;
                        case 60:
                            jVar = new e(aVar, "310", "15");
                            break;
                        case 61:
                            jVar = new e(aVar, "320", "15");
                            break;
                        case R.styleable.AppCompatTheme_dividerHorizontal:
                            jVar = new e(aVar, "310", "17");
                            break;
                        case R.styleable.AppCompatTheme_dividerVertical:
                            jVar = new e(aVar, "320", "17");
                            break;
                        default:
                            throw new IllegalStateException("unknown decoder: ".concat(String.valueOf(aVar)));
                    }
                } else {
                    jVar = new d(aVar);
                }
            } else {
                jVar = new m0.h.d.v.r.f.d.b(aVar);
            }
        }
        String a = jVar.a();
        p[] pVarArr = list.get(0).c.c;
        p[] pVarArr2 = list.get(list.size() - 1).c.c;
        return new n(a, null, new p[]{pVarArr[0], pVarArr[1], pVarArr2[0], pVarArr2[1]}, m0.h.d.a.RSS_EXPANDED);
    }

    public static void s(int[] iArr) {
        int length = iArr.length;
        for (int i2 = 0; i2 < length / 2; i2++) {
            int i3 = iArr[i2];
            int i4 = (length - i2) - 1;
            iArr[i2] = iArr[i4];
            iArr[i4] = i3;
        }
    }

    @Override // m0.h.d.v.k, m0.h.d.l
    public void b() {
        this.g.clear();
        this.h.clear();
    }

    @Override // m0.h.d.v.k
    public n c(int i2, m0.h.d.s.a aVar, Map<m0.h.d.e, ?> map) {
        this.g.clear();
        this.j = false;
        try {
            return o(q(i2, aVar));
        } catch (m0.h.d.j unused) {
            this.g.clear();
            this.j = true;
            return o(q(i2, aVar));
        }
    }

    public final boolean l() {
        a aVar = this.g.get(0);
        b bVar = aVar.a;
        b bVar2 = aVar.b;
        if (bVar2 == null) {
            return false;
        }
        int i2 = bVar2.b;
        int i3 = 2;
        for (int i4 = 1; i4 < this.g.size(); i4++) {
            a aVar2 = this.g.get(i4);
            i2 += aVar2.a.b;
            i3++;
            b bVar3 = aVar2.b;
            if (bVar3 != null) {
                i2 += bVar3.b;
                i3++;
            }
        }
        if (((i3 - 4) * 211) + (i2 % 211) == bVar.a) {
            return true;
        }
        return false;
    }

    public final List<a> m(List<b> list, int i2) {
        boolean z;
        while (i2 < this.h.size()) {
            b bVar = this.h.get(i2);
            this.g.clear();
            for (b bVar2 : list) {
                this.g.addAll(bVar2.a);
            }
            this.g.addAll(bVar.a);
            List<a> list2 = this.g;
            int[][] iArr = p;
            int length = iArr.length;
            boolean z2 = false;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                int[] iArr2 = iArr[i3];
                if (list2.size() <= iArr2.length) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= list2.size()) {
                            z = true;
                            break;
                        } else if (list2.get(i4).c.a != iArr2[i4]) {
                            z = false;
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (z) {
                        z2 = true;
                        break;
                    }
                }
                i3++;
            }
            if (!z2) {
                i2++;
            } else if (l()) {
                return this.g;
            } else {
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(bVar);
                try {
                    return m(arrayList, i2 + 1);
                } catch (m0.h.d.j unused) {
                    continue;
                }
            }
        }
        throw m0.h.d.j.h;
    }

    public final List<a> n(boolean z) {
        List<a> list = null;
        if (this.h.size() > 25) {
            this.h.clear();
            return null;
        }
        this.g.clear();
        if (z) {
            Collections.reverse(this.h);
        }
        try {
            list = m(new ArrayList(), 0);
        } catch (m0.h.d.j unused) {
        }
        if (z) {
            Collections.reverse(this.h);
        }
        return list;
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x0149  */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x014b  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x0157  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x017b  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x019d  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0123  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x013b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public m0.h.d.v.r.b p(m0.h.d.s.a r19, m0.h.d.v.r.c r20, boolean r21, boolean r22) {
        /*
        // Method dump skipped, instructions count: 466
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.d.v.r.f.c.p(m0.h.d.s.a, m0.h.d.v.r.c, boolean, boolean):m0.h.d.v.r.b");
    }

    public List<a> q(int i2, m0.h.d.s.a aVar) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7 = false;
        while (!z7) {
            try {
                List<a> list = this.g;
                list.add(r(aVar, list, i2));
            } catch (m0.h.d.j e) {
                if (!this.g.isEmpty()) {
                    z7 = true;
                } else {
                    throw e;
                }
            }
        }
        if (l()) {
            return this.g;
        }
        boolean z8 = !this.h.isEmpty();
        int i3 = 0;
        boolean z9 = false;
        while (true) {
            if (i3 >= this.h.size()) {
                z = false;
                break;
            }
            b bVar = this.h.get(i3);
            if (bVar.b > i2) {
                z = bVar.a.equals(this.g);
                break;
            }
            z9 = bVar.a.equals(this.g);
            i3++;
        }
        if (!z && !z9) {
            List<a> list2 = this.g;
            Iterator<T> it = this.h.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z2 = false;
                    break;
                }
                T next = it.next();
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z5 = true;
                        continue;
                        break;
                    }
                    T next2 = it2.next();
                    Iterator<a> it3 = next.a.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (next2.equals(it3.next())) {
                                z6 = true;
                                continue;
                                break;
                            }
                        } else {
                            z6 = false;
                            continue;
                            break;
                        }
                    }
                    if (!z6) {
                        z5 = false;
                        continue;
                        break;
                    }
                }
                if (z5) {
                    z2 = true;
                    break;
                }
            }
            if (!z2) {
                this.h.add(i3, new b(this.g, i2, false));
                List<a> list3 = this.g;
                Iterator<b> it4 = this.h.iterator();
                while (it4.hasNext()) {
                    b next3 = it4.next();
                    if (next3.a.size() != list3.size()) {
                        Iterator<a> it5 = next3.a.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                z3 = true;
                                break;
                            }
                            a next4 = it5.next();
                            Iterator<a> it6 = list3.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    if (next4.equals(it6.next())) {
                                        z4 = true;
                                        continue;
                                        break;
                                    }
                                } else {
                                    z4 = false;
                                    continue;
                                    break;
                                }
                            }
                            if (!z4) {
                                z3 = false;
                                break;
                            }
                        }
                        if (z3) {
                            it4.remove();
                        }
                    }
                }
            }
        }
        if (z8) {
            List<a> n2 = n(false);
            if (n2 != null) {
                return n2;
            }
            List<a> n3 = n(true);
            if (n3 != null) {
                return n3;
            }
        }
        throw m0.h.d.j.h;
    }

    public a r(m0.h.d.s.a aVar, List<a> list, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        m0.h.d.v.r.c cVar;
        int i8 = 2;
        int i9 = 0;
        boolean z = list.size() % 2 == 0;
        if (this.j) {
            z = !z;
        }
        int i10 = -1;
        boolean z2 = true;
        while (true) {
            int[] iArr = this.a;
            iArr[i9] = i9;
            iArr[1] = i9;
            iArr[i8] = i9;
            iArr[3] = i9;
            int i11 = aVar.g;
            if (i10 >= 0) {
                i3 = i10;
            } else if (list.isEmpty()) {
                i3 = 0;
            } else {
                i3 = list.get(list.size() - 1).c.b[1];
            }
            boolean z3 = list.size() % i8 != 0;
            if (this.j) {
                z3 = !z3;
            }
            boolean z4 = false;
            while (i3 < i11) {
                z4 = !aVar.b(i3);
                if (!z4) {
                    break;
                }
                i3++;
            }
            boolean z5 = z4;
            int i12 = 0;
            int i13 = i3;
            while (i3 < i11) {
                if (aVar.b(i3) != z5) {
                    iArr[i12] = iArr[i12] + 1;
                } else {
                    if (i12 == 3) {
                        if (z3) {
                            s(iArr);
                        }
                        if (a.j(iArr)) {
                            int[] iArr2 = this.i;
                            iArr2[0] = i13;
                            iArr2[1] = i3;
                            if (z) {
                                int i14 = iArr2[0] - 1;
                                while (i14 >= 0 && !aVar.b(i14)) {
                                    i14--;
                                }
                                int i15 = i14 + 1;
                                int[] iArr3 = this.i;
                                i7 = 0;
                                i6 = iArr3[0] - i15;
                                i5 = i15;
                                i4 = iArr3[1];
                            } else {
                                i7 = 0;
                                int i16 = iArr2[0];
                                int d = aVar.d(iArr2[1] + 1);
                                i6 = d - this.i[1];
                                i4 = d;
                                i5 = i16;
                            }
                            int[] iArr4 = this.a;
                            System.arraycopy(iArr4, i7, iArr4, 1, iArr4.length - 1);
                            iArr4[i7] = i6;
                            b bVar = null;
                            try {
                                int k2 = a.k(iArr4, n);
                                int[] iArr5 = new int[2];
                                iArr5[i7] = i5;
                                iArr5[1] = i4;
                                cVar = new m0.h.d.v.r.c(k2, iArr5, i5, i4, i2);
                            } catch (m0.h.d.j unused) {
                                cVar = null;
                            }
                            if (cVar == null) {
                                int i17 = this.i[0];
                                i10 = aVar.b(i17) ? aVar.c(aVar.d(i17)) : aVar.d(aVar.c(i17));
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                b p2 = p(aVar, cVar, z, true);
                                if (!list.isEmpty()) {
                                    if (list.get(list.size() - 1).b == null) {
                                        throw m0.h.d.j.h;
                                    }
                                }
                                try {
                                    bVar = p(aVar, cVar, z, false);
                                } catch (m0.h.d.j unused2) {
                                }
                                return new a(p2, bVar, cVar, true);
                            }
                            i8 = 2;
                            i9 = 0;
                        } else {
                            if (z3) {
                                s(iArr);
                            }
                            i13 = iArr[0] + iArr[1] + i13;
                            iArr[0] = iArr[2];
                            iArr[1] = iArr[3];
                            iArr[2] = 0;
                            iArr[3] = 0;
                            i12--;
                        }
                    } else {
                        i12++;
                    }
                    iArr[i12] = 1;
                    z5 = !z5;
                }
                i3++;
            }
            throw m0.h.d.j.h;
        }
    }
}
