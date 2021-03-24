package s0.f.b;

import java.util.Arrays;
import java.util.Objects;
import s0.f.b.b;
import s0.f.b.g;
import s0.f.b.h.c;

public class d {
    public static boolean p = false;
    public static int q = 1000;
    public static long r;
    public boolean a;
    public int b;
    public a c;
    public int d;
    public int e;
    public b[] f;
    public boolean g;
    public boolean[] h;
    public int i;
    public int j;
    public int k;
    public final c l;
    public g[] m;
    public int n;
    public a o;

    public interface a {
        void a(g gVar);

        g b(d dVar, boolean[] zArr);

        void clear();

        boolean isEmpty();
    }

    public d() {
        this.a = false;
        this.b = 0;
        this.d = 32;
        this.e = 32;
        this.f = null;
        this.g = false;
        this.h = new boolean[32];
        this.i = 1;
        this.j = 0;
        this.k = 32;
        this.m = new g[q];
        this.n = 0;
        this.f = new b[32];
        t();
        c cVar = new c();
        this.l = cVar;
        this.c = new f(cVar);
        this.o = new b(cVar);
    }

    public final g a(g.a aVar, String str) {
        g a2 = this.l.c.a();
        if (a2 == null) {
            a2 = new g(aVar);
        } else {
            a2.c();
        }
        a2.i = aVar;
        int i2 = this.n;
        int i3 = q;
        if (i2 >= i3) {
            int i4 = i3 * 2;
            q = i4;
            this.m = (g[]) Arrays.copyOf(this.m, i4);
        }
        g[] gVarArr = this.m;
        int i5 = this.n;
        this.n = i5 + 1;
        gVarArr[i5] = a2;
        return a2;
    }

    public void b(g gVar, g gVar2, int i2, float f2, g gVar3, g gVar4, int i3, int i4) {
        float f3;
        int i5;
        b m2 = m();
        if (gVar2 == gVar3) {
            m2.d.g(gVar, 1.0f);
            m2.d.g(gVar4, 1.0f);
            m2.d.g(gVar2, -2.0f);
        } else {
            if (f2 == 0.5f) {
                m2.d.g(gVar, 1.0f);
                m2.d.g(gVar2, -1.0f);
                m2.d.g(gVar3, -1.0f);
                m2.d.g(gVar4, 1.0f);
                if (i2 > 0 || i3 > 0) {
                    i5 = (-i2) + i3;
                }
            } else if (f2 <= 0.0f) {
                m2.d.g(gVar, -1.0f);
                m2.d.g(gVar2, 1.0f);
                f3 = (float) i2;
                m2.b = f3;
            } else if (f2 >= 1.0f) {
                m2.d.g(gVar4, -1.0f);
                m2.d.g(gVar3, 1.0f);
                i5 = -i3;
            } else {
                float f4 = 1.0f - f2;
                m2.d.g(gVar, f4 * 1.0f);
                m2.d.g(gVar2, f4 * -1.0f);
                m2.d.g(gVar3, -1.0f * f2);
                m2.d.g(gVar4, 1.0f * f2);
                if (i2 > 0 || i3 > 0) {
                    m2.b = (((float) i3) * f2) + (((float) (-i2)) * f4);
                }
            }
            f3 = (float) i5;
            m2.b = f3;
        }
        if (i4 != 8) {
            m2.c(this, i4);
        }
        c(m2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:104:0x01af A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01b0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(s0.f.b.b r17) {
        /*
        // Method dump skipped, instructions count: 441
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.f.b.d.c(s0.f.b.b):void");
    }

    public b d(g gVar, g gVar2, int i2, int i3) {
        if (i3 == 8 && gVar2.f && gVar.c == -1) {
            gVar.d(this, gVar2.e + ((float) i2));
            return null;
        }
        b m2 = m();
        boolean z = false;
        if (i2 != 0) {
            if (i2 < 0) {
                i2 *= -1;
                z = true;
            }
            m2.b = (float) i2;
        }
        if (!z) {
            m2.d.g(gVar, -1.0f);
            m2.d.g(gVar2, 1.0f);
        } else {
            m2.d.g(gVar, 1.0f);
            m2.d.g(gVar2, -1.0f);
        }
        if (i3 != 8) {
            m2.c(this, i3);
        }
        c(m2);
        return m2;
    }

    public void e(g gVar, int i2) {
        b bVar;
        b.a aVar;
        float f2;
        int i3 = gVar.c;
        if (i3 == -1) {
            gVar.d(this, (float) i2);
            for (int i4 = 0; i4 < this.b + 1; i4++) {
                g gVar2 = this.l.d[i4];
            }
            return;
        }
        if (i3 != -1) {
            b bVar2 = this.f[i3];
            if (!bVar2.e) {
                if (bVar2.d.e() == 0) {
                    bVar2.e = true;
                } else {
                    bVar = m();
                    if (i2 < 0) {
                        bVar.b = (float) (i2 * -1);
                        aVar = bVar.d;
                        f2 = 1.0f;
                    } else {
                        bVar.b = (float) i2;
                        aVar = bVar.d;
                        f2 = -1.0f;
                    }
                    aVar.g(gVar, f2);
                }
            }
            bVar2.b = (float) i2;
            return;
        }
        bVar = m();
        bVar.a = gVar;
        float f3 = (float) i2;
        gVar.e = f3;
        bVar.b = f3;
        bVar.e = true;
        c(bVar);
    }

    public void f(g gVar, g gVar2, int i2, int i3) {
        b m2 = m();
        g n2 = n();
        n2.d = 0;
        m2.e(gVar, gVar2, n2, i2);
        if (i3 != 8) {
            m2.d.g(k(i3, null), (float) ((int) (m2.d.c(n2) * -1.0f)));
        }
        c(m2);
    }

    public void g(g gVar, g gVar2, int i2, int i3) {
        b m2 = m();
        g n2 = n();
        n2.d = 0;
        m2.f(gVar, gVar2, n2, i2);
        if (i3 != 8) {
            m2.d.g(k(i3, null), (float) ((int) (m2.d.c(n2) * -1.0f)));
        }
        c(m2);
    }

    public void h(g gVar, g gVar2, g gVar3, g gVar4, float f2, int i2) {
        b m2 = m();
        m2.d(gVar, gVar2, gVar3, gVar4, f2);
        if (i2 != 8) {
            m2.c(this, i2);
        }
        c(m2);
    }

    public final void i(b bVar) {
        int i2;
        if (bVar.e) {
            bVar.a.d(this, bVar.b);
        } else {
            b[] bVarArr = this.f;
            int i3 = this.j;
            bVarArr[i3] = bVar;
            g gVar = bVar.a;
            gVar.c = i3;
            this.j = i3 + 1;
            gVar.e(this, bVar);
        }
        if (this.a) {
            int i4 = 0;
            while (i4 < this.j) {
                if (this.f[i4] == null) {
                    System.out.println("WTF");
                }
                b[] bVarArr2 = this.f;
                if (bVarArr2[i4] != null && bVarArr2[i4].e) {
                    b bVar2 = bVarArr2[i4];
                    bVar2.a.d(this, bVar2.b);
                    this.l.b.b(bVar2);
                    this.f[i4] = null;
                    int i5 = i4 + 1;
                    int i6 = i5;
                    while (true) {
                        i2 = this.j;
                        if (i5 >= i2) {
                            break;
                        }
                        b[] bVarArr3 = this.f;
                        int i7 = i5 - 1;
                        bVarArr3[i7] = bVarArr3[i5];
                        if (bVarArr3[i7].a.c == i5) {
                            bVarArr3[i7].a.c = i7;
                        }
                        i6 = i5;
                        i5++;
                    }
                    if (i6 < i2) {
                        this.f[i6] = null;
                    }
                    this.j = i2 - 1;
                    i4--;
                }
                i4++;
            }
            this.a = false;
        }
    }

    public final void j() {
        for (int i2 = 0; i2 < this.j; i2++) {
            b bVar = this.f[i2];
            bVar.a.e = bVar.b;
        }
    }

    public g k(int i2, String str) {
        if (this.i + 1 >= this.e) {
            p();
        }
        g a2 = a(g.a.ERROR, str);
        int i3 = this.b + 1;
        this.b = i3;
        this.i++;
        a2.b = i3;
        a2.d = i2;
        this.l.d[i3] = a2;
        this.c.a(a2);
        return a2;
    }

    public g l(Object obj) {
        g gVar = null;
        if (obj == null) {
            return null;
        }
        if (this.i + 1 >= this.e) {
            p();
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            gVar = cVar.i;
            if (gVar == null) {
                cVar.i();
                gVar = cVar.i;
            }
            int i2 = gVar.b;
            if (i2 == -1 || i2 > this.b || this.l.d[i2] == null) {
                if (i2 != -1) {
                    gVar.c();
                }
                int i3 = this.b + 1;
                this.b = i3;
                this.i++;
                gVar.b = i3;
                gVar.i = g.a.UNRESTRICTED;
                this.l.d[i3] = gVar;
            }
        }
        return gVar;
    }

    public b m() {
        b a2 = this.l.b.a();
        if (a2 == null) {
            a2 = new b(this.l);
            r++;
        } else {
            a2.a = null;
            a2.d.clear();
            a2.b = 0.0f;
            a2.e = false;
        }
        g.n++;
        return a2;
    }

    public g n() {
        if (this.i + 1 >= this.e) {
            p();
        }
        g a2 = a(g.a.SLACK, null);
        int i2 = this.b + 1;
        this.b = i2;
        this.i++;
        a2.b = i2;
        this.l.d[i2] = a2;
        return a2;
    }

    public int o(Object obj) {
        g gVar = ((c) obj).i;
        if (gVar != null) {
            return (int) (gVar.e + 0.5f);
        }
        return 0;
    }

    public final void p() {
        int i2 = this.d * 2;
        this.d = i2;
        this.f = (b[]) Arrays.copyOf(this.f, i2);
        c cVar = this.l;
        cVar.d = (g[]) Arrays.copyOf(cVar.d, this.d);
        int i3 = this.d;
        this.h = new boolean[i3];
        this.e = i3;
        this.k = i3;
    }

    public void q() {
        if (this.c.isEmpty()) {
            j();
            return;
        }
        if (this.g) {
            boolean z = false;
            int i2 = 0;
            while (true) {
                if (i2 >= this.j) {
                    z = true;
                    break;
                } else if (!this.f[i2].e) {
                    break;
                } else {
                    i2++;
                }
            }
            if (z) {
                j();
                return;
            }
        }
        r(this.c);
    }

    public void r(a aVar) {
        float f2;
        int i2;
        boolean z;
        g.a aVar2 = g.a.UNRESTRICTED;
        int i3 = 0;
        while (true) {
            f2 = 0.0f;
            i2 = 1;
            if (i3 >= this.j) {
                z = false;
                break;
            }
            b[] bVarArr = this.f;
            if (bVarArr[i3].a.i != aVar2 && bVarArr[i3].b < 0.0f) {
                z = true;
                break;
            }
            i3++;
        }
        if (z) {
            boolean z2 = false;
            int i4 = 0;
            while (!z2) {
                i4 += i2;
                float f3 = Float.MAX_VALUE;
                int i5 = 0;
                int i6 = -1;
                int i7 = -1;
                int i8 = 0;
                while (i5 < this.j) {
                    b bVar = this.f[i5];
                    if (bVar.a.i != aVar2 && !bVar.e && bVar.b < f2) {
                        int e2 = bVar.d.e();
                        int i9 = 0;
                        while (i9 < e2) {
                            g i10 = bVar.d.i(i9);
                            float c2 = bVar.d.c(i10);
                            if (c2 > f2) {
                                for (int i11 = 0; i11 < 9; i11++) {
                                    float f4 = i10.g[i11] / c2;
                                    if ((f4 < f3 && i11 == i8) || i11 > i8) {
                                        i7 = i10.b;
                                        i8 = i11;
                                        f3 = f4;
                                        i6 = i5;
                                    }
                                }
                            }
                            i9++;
                            f2 = 0.0f;
                        }
                    }
                    i5++;
                    f2 = 0.0f;
                }
                if (i6 != -1) {
                    b bVar2 = this.f[i6];
                    bVar2.a.c = -1;
                    bVar2.j(this.l.d[i7]);
                    g gVar = bVar2.a;
                    gVar.c = i6;
                    gVar.e(this, bVar2);
                } else {
                    z2 = true;
                }
                if (i4 > this.i / 2) {
                    z2 = true;
                }
                f2 = 0.0f;
                i2 = 1;
            }
        }
        s(aVar);
        j();
    }

    public final int s(a aVar) {
        for (int i2 = 0; i2 < this.i; i2++) {
            this.h[i2] = false;
        }
        boolean z = false;
        int i3 = 0;
        while (!z) {
            i3++;
            if (i3 >= this.i * 2) {
                return i3;
            }
            g gVar = ((b) aVar).a;
            if (gVar != null) {
                this.h[gVar.b] = true;
            }
            g b2 = aVar.b(this, this.h);
            if (b2 != null) {
                boolean[] zArr = this.h;
                int i4 = b2.b;
                if (zArr[i4]) {
                    return i3;
                }
                zArr[i4] = true;
            }
            if (b2 != null) {
                float f2 = Float.MAX_VALUE;
                int i5 = -1;
                for (int i6 = 0; i6 < this.j; i6++) {
                    b bVar = this.f[i6];
                    if (bVar.a.i != g.a.UNRESTRICTED && !bVar.e && bVar.d.d(b2)) {
                        float c2 = bVar.d.c(b2);
                        if (c2 < 0.0f) {
                            float f3 = (-bVar.b) / c2;
                            if (f3 < f2) {
                                i5 = i6;
                                f2 = f3;
                            }
                        }
                    }
                }
                if (i5 > -1) {
                    b bVar2 = this.f[i5];
                    bVar2.a.c = -1;
                    bVar2.j(b2);
                    g gVar2 = bVar2.a;
                    gVar2.c = i5;
                    gVar2.e(this, bVar2);
                }
            } else {
                z = true;
            }
        }
        return i3;
    }

    public final void t() {
        for (int i2 = 0; i2 < this.j; i2++) {
            b bVar = this.f[i2];
            if (bVar != null) {
                this.l.b.b(bVar);
            }
            this.f[i2] = null;
        }
    }

    public void u() {
        c cVar;
        int i2 = 0;
        while (true) {
            cVar = this.l;
            g[] gVarArr = cVar.d;
            if (i2 >= gVarArr.length) {
                break;
            }
            g gVar = gVarArr[i2];
            if (gVar != null) {
                gVar.c();
            }
            i2++;
        }
        e<g> eVar = cVar.c;
        g[] gVarArr2 = this.m;
        int i3 = this.n;
        Objects.requireNonNull(eVar);
        if (i3 > gVarArr2.length) {
            i3 = gVarArr2.length;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            g gVar2 = gVarArr2[i4];
            int i5 = eVar.b;
            Object[] objArr = eVar.a;
            if (i5 < objArr.length) {
                objArr[i5] = gVar2;
                eVar.b = i5 + 1;
            }
        }
        this.n = 0;
        Arrays.fill(this.l.d, (Object) null);
        this.b = 0;
        this.c.clear();
        this.i = 1;
        for (int i6 = 0; i6 < this.j; i6++) {
            b[] bVarArr = this.f;
            if (bVarArr[i6] != null) {
                Objects.requireNonNull(bVarArr[i6]);
            }
        }
        t();
        this.j = 0;
        this.o = new b(this.l);
    }
}
