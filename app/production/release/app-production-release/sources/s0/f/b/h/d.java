package s0.f.b.h;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import s0.f.b.h.c;
import s0.f.b.h.l.c;
import s0.f.b.h.l.f;
import s0.f.b.h.l.k;
import s0.f.b.h.l.m;

public class d {
    public boolean A = false;
    public int B = 0;
    public int C = 0;
    public c D;
    public c E;
    public c F;
    public c G;
    public c H;
    public c I;
    public c J;
    public c K;
    public c[] L;
    public ArrayList<c> M;
    public boolean[] N;
    public a[] O;
    public d P;
    public int Q;
    public int R;
    public float S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public float Z;
    public boolean a = false;
    public float a0;
    public c b;
    public Object b0;
    public c c;
    public int c0;
    public k d = null;
    public String d0;
    public m e = null;
    public int e0;
    public boolean[] f = {true, true};
    public int f0;
    public boolean g = true;
    public float[] g0;
    public boolean h = false;
    public d[] h0;
    public boolean i = false;
    public d[] i0;
    public int j = -1;
    public int j0;
    public int k = -1;
    public int k0;
    public int l = 0;
    public int m = 0;
    public int[] n = new int[2];
    public int o = 0;
    public int p = 0;
    public float q = 1.0f;
    public int r = 0;
    public int s = 0;
    public float t = 1.0f;
    public int u = -1;
    public float v = 1.0f;
    public int[] w = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    public float x = 0.0f;
    public boolean y = false;
    public boolean z;

    public enum a {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public d() {
        c cVar = new c(this, c.a.LEFT);
        this.D = cVar;
        c cVar2 = new c(this, c.a.TOP);
        this.E = cVar2;
        c cVar3 = new c(this, c.a.RIGHT);
        this.F = cVar3;
        c cVar4 = new c(this, c.a.BOTTOM);
        this.G = cVar4;
        c cVar5 = new c(this, c.a.BASELINE);
        this.H = cVar5;
        this.I = new c(this, c.a.CENTER_X);
        this.J = new c(this, c.a.CENTER_Y);
        c cVar6 = new c(this, c.a.CENTER);
        this.K = cVar6;
        this.L = new c[]{cVar, cVar3, cVar2, cVar4, cVar5, cVar6};
        ArrayList<c> arrayList = new ArrayList<>();
        this.M = arrayList;
        this.N = new boolean[2];
        a aVar = a.FIXED;
        this.O = new a[]{aVar, aVar};
        this.P = null;
        this.Q = 0;
        this.R = 0;
        this.S = 0.0f;
        this.T = -1;
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.Z = 0.5f;
        this.a0 = 0.5f;
        this.c0 = 0;
        this.d0 = null;
        this.e0 = 0;
        this.f0 = 0;
        this.g0 = new float[]{-1.0f, -1.0f};
        this.h0 = new d[]{null, null};
        this.i0 = new d[]{null, null};
        this.j0 = -1;
        this.k0 = -1;
        arrayList.add(this.D);
        this.M.add(this.E);
        this.M.add(this.F);
        this.M.add(this.G);
        this.M.add(this.I);
        this.M.add(this.J);
        this.M.add(this.K);
        this.M.add(this.H);
    }

    public boolean A() {
        return this.i || (this.E.c && this.G.c);
    }

    public void B() {
        this.D.h();
        this.E.h();
        this.F.h();
        this.G.h();
        this.H.h();
        this.I.h();
        this.J.h();
        this.K.h();
        this.P = null;
        this.x = 0.0f;
        this.Q = 0;
        this.R = 0;
        this.S = 0.0f;
        this.T = -1;
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        this.Z = 0.5f;
        this.a0 = 0.5f;
        a[] aVarArr = this.O;
        a aVar = a.FIXED;
        aVarArr[0] = aVar;
        aVarArr[1] = aVar;
        this.b0 = null;
        this.c0 = 0;
        this.e0 = 0;
        this.f0 = 0;
        float[] fArr = this.g0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.j = -1;
        this.k = -1;
        int[] iArr = this.w;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.l = 0;
        this.m = 0;
        this.q = 1.0f;
        this.t = 1.0f;
        this.p = Integer.MAX_VALUE;
        this.s = Integer.MAX_VALUE;
        this.o = 0;
        this.r = 0;
        this.u = -1;
        this.v = 1.0f;
        boolean[] zArr = this.f;
        zArr[0] = true;
        zArr[1] = true;
        this.A = false;
        boolean[] zArr2 = this.N;
        zArr2[0] = false;
        zArr2[1] = false;
        this.g = true;
    }

    public void C() {
        this.h = false;
        this.i = false;
        int size = this.M.size();
        for (int i2 = 0; i2 < size; i2++) {
            c cVar = this.M.get(i2);
            cVar.c = false;
            cVar.b = 0;
        }
    }

    public void D(s0.f.b.c cVar) {
        this.D.i();
        this.E.i();
        this.F.i();
        this.G.i();
        this.H.i();
        this.K.i();
        this.I.i();
        this.J.i();
    }

    public void E(int i2) {
        this.W = i2;
        this.y = i2 > 0;
    }

    public void F(int i2, int i3) {
        c cVar = this.D;
        cVar.b = i2;
        cVar.c = true;
        c cVar2 = this.F;
        cVar2.b = i3;
        cVar2.c = true;
        this.U = i2;
        this.Q = i3 - i2;
        this.h = true;
    }

    public void G(int i2, int i3) {
        c cVar = this.E;
        cVar.b = i2;
        cVar.c = true;
        c cVar2 = this.G;
        cVar2.b = i3;
        cVar2.c = true;
        this.V = i2;
        this.R = i3 - i2;
        if (this.y) {
            this.H.j(i2 + this.W);
        }
        this.i = true;
    }

    public void H(int i2) {
        this.R = i2;
        int i3 = this.Y;
        if (i2 < i3) {
            this.R = i3;
        }
    }

    public void I(a aVar) {
        this.O[0] = aVar;
    }

    public void J(int i2) {
        if (i2 < 0) {
            i2 = 0;
        }
        this.Y = i2;
    }

    public void K(int i2) {
        if (i2 < 0) {
            i2 = 0;
        }
        this.X = i2;
    }

    public void L(a aVar) {
        this.O[1] = aVar;
    }

    public void M(int i2) {
        this.Q = i2;
        int i3 = this.X;
        if (i2 < i3) {
            this.Q = i3;
        }
    }

    public void N(boolean z2, boolean z3) {
        int i2;
        int i3;
        a aVar = a.FIXED;
        k kVar = this.d;
        boolean z4 = z2 & kVar.g;
        m mVar = this.e;
        boolean z5 = z3 & mVar.g;
        int i4 = kVar.h.g;
        int i5 = mVar.h.g;
        int i6 = kVar.i.g;
        int i7 = mVar.i.g;
        int i8 = i7 - i5;
        if (i6 - i4 < 0 || i8 < 0 || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE || i7 == Integer.MIN_VALUE || i7 == Integer.MAX_VALUE) {
            i6 = 0;
            i7 = 0;
            i4 = 0;
            i5 = 0;
        }
        int i9 = i6 - i4;
        int i10 = i7 - i5;
        if (z4) {
            this.U = i4;
        }
        if (z5) {
            this.V = i5;
        }
        if (this.c0 == 8) {
            this.Q = 0;
            this.R = 0;
            return;
        }
        if (z4) {
            if (this.O[0] == aVar && i9 < (i3 = this.Q)) {
                i9 = i3;
            }
            this.Q = i9;
            int i11 = this.X;
            if (i9 < i11) {
                this.Q = i11;
            }
        }
        if (z5) {
            if (this.O[1] == aVar && i10 < (i2 = this.R)) {
                i10 = i2;
            }
            this.R = i10;
            int i12 = this.Y;
            if (i10 < i12) {
                this.R = i12;
            }
        }
    }

    public void O(s0.f.b.d dVar, boolean z2) {
        int i2;
        int i3;
        m mVar;
        k kVar;
        int o2 = dVar.o(this.D);
        int o3 = dVar.o(this.E);
        int o4 = dVar.o(this.F);
        int o5 = dVar.o(this.G);
        if (z2 && (kVar = this.d) != null) {
            f fVar = kVar.h;
            if (fVar.j) {
                f fVar2 = kVar.i;
                if (fVar2.j) {
                    o2 = fVar.g;
                    o4 = fVar2.g;
                }
            }
        }
        if (z2 && (mVar = this.e) != null) {
            f fVar3 = mVar.h;
            if (fVar3.j) {
                f fVar4 = mVar.i;
                if (fVar4.j) {
                    o3 = fVar3.g;
                    o5 = fVar4.g;
                }
            }
        }
        int i4 = o5 - o3;
        if (o4 - o2 < 0 || i4 < 0 || o2 == Integer.MIN_VALUE || o2 == Integer.MAX_VALUE || o3 == Integer.MIN_VALUE || o3 == Integer.MAX_VALUE || o4 == Integer.MIN_VALUE || o4 == Integer.MAX_VALUE || o5 == Integer.MIN_VALUE || o5 == Integer.MAX_VALUE) {
            o5 = 0;
            o2 = 0;
            o3 = 0;
            o4 = 0;
        }
        int i5 = o4 - o2;
        int i6 = o5 - o3;
        this.U = o2;
        this.V = o3;
        if (this.c0 == 8) {
            this.Q = 0;
            this.R = 0;
            return;
        }
        a[] aVarArr = this.O;
        a aVar = aVarArr[0];
        a aVar2 = a.FIXED;
        if (aVar == aVar2 && i5 < (i3 = this.Q)) {
            i5 = i3;
        }
        if (aVarArr[1] == aVar2 && i6 < (i2 = this.R)) {
            i6 = i2;
        }
        this.Q = i5;
        this.R = i6;
        int i7 = this.Y;
        if (i6 < i7) {
            this.R = i7;
        }
        int i8 = this.X;
        if (i5 < i8) {
            this.Q = i8;
        }
    }

    public void b(e eVar, s0.f.b.d dVar, HashSet<d> hashSet, int i2, boolean z2) {
        if (z2) {
            if (hashSet.contains(this)) {
                i.a(eVar, dVar, this);
                hashSet.remove(this);
                d(dVar, eVar.Y(64));
            } else {
                return;
            }
        }
        if (i2 == 0) {
            HashSet<c> hashSet2 = this.D.a;
            if (hashSet2 != null) {
                Iterator<c> it = hashSet2.iterator();
                while (it.hasNext()) {
                    it.next().d.b(eVar, dVar, hashSet, i2, true);
                }
            }
            HashSet<c> hashSet3 = this.F.a;
            if (hashSet3 != null) {
                Iterator<c> it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    it2.next().d.b(eVar, dVar, hashSet, i2, true);
                }
                return;
            }
            return;
        }
        HashSet<c> hashSet4 = this.E.a;
        if (hashSet4 != null) {
            Iterator<c> it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                it3.next().d.b(eVar, dVar, hashSet, i2, true);
            }
        }
        HashSet<c> hashSet5 = this.G.a;
        if (hashSet5 != null) {
            Iterator<c> it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                it4.next().d.b(eVar, dVar, hashSet, i2, true);
            }
        }
        HashSet<c> hashSet6 = this.H.a;
        if (hashSet6 != null) {
            Iterator<c> it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                it5.next().d.b(eVar, dVar, hashSet, i2, true);
            }
        }
    }

    public boolean c() {
        return (this instanceof j) || (this instanceof f);
    }

    /* JADX WARNING: Removed duplicated region for block: B:196:0x02e3  */
    /* JADX WARNING: Removed duplicated region for block: B:230:0x0378  */
    /* JADX WARNING: Removed duplicated region for block: B:234:0x0382  */
    /* JADX WARNING: Removed duplicated region for block: B:237:0x0387  */
    /* JADX WARNING: Removed duplicated region for block: B:244:0x039a  */
    /* JADX WARNING: Removed duplicated region for block: B:249:0x03a3  */
    /* JADX WARNING: Removed duplicated region for block: B:250:0x03a6  */
    /* JADX WARNING: Removed duplicated region for block: B:263:0x03d8  */
    /* JADX WARNING: Removed duplicated region for block: B:288:0x04b6  */
    /* JADX WARNING: Removed duplicated region for block: B:305:0x051a  */
    /* JADX WARNING: Removed duplicated region for block: B:309:0x052e  */
    /* JADX WARNING: Removed duplicated region for block: B:310:0x0530  */
    /* JADX WARNING: Removed duplicated region for block: B:312:0x0533  */
    /* JADX WARNING: Removed duplicated region for block: B:347:0x05bc  */
    /* JADX WARNING: Removed duplicated region for block: B:348:0x05bf  */
    /* JADX WARNING: Removed duplicated region for block: B:352:0x0605  */
    /* JADX WARNING: Removed duplicated region for block: B:357:0x062b  */
    /* JADX WARNING: Removed duplicated region for block: B:360:0x0635  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d(s0.f.b.d r54, boolean r55) {
        /*
        // Method dump skipped, instructions count: 1742
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.f.b.h.d.d(s0.f.b.d, boolean):void");
    }

    public boolean e() {
        return this.c0 != 8;
    }

    /* JADX WARNING: Removed duplicated region for block: B:154:0x0259  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x025d  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x030b A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:195:0x0318  */
    /* JADX WARNING: Removed duplicated region for block: B:203:0x0361  */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x037c  */
    /* JADX WARNING: Removed duplicated region for block: B:211:0x0387  */
    /* JADX WARNING: Removed duplicated region for block: B:222:0x03ac A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:230:0x03c0  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:262:0x0412  */
    /* JADX WARNING: Removed duplicated region for block: B:268:0x0424  */
    /* JADX WARNING: Removed duplicated region for block: B:270:0x0427 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:283:0x044a A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:290:0x0463  */
    /* JADX WARNING: Removed duplicated region for block: B:292:0x0472 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:318:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:322:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x016f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(s0.f.b.d r31, boolean r32, boolean r33, boolean r34, boolean r35, s0.f.b.g r36, s0.f.b.g r37, s0.f.b.h.d.a r38, boolean r39, s0.f.b.h.c r40, s0.f.b.h.c r41, int r42, int r43, int r44, int r45, float r46, boolean r47, boolean r48, boolean r49, boolean r50, boolean r51, int r52, int r53, int r54, int r55, float r56, boolean r57) {
        /*
        // Method dump skipped, instructions count: 1199
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.f.b.h.d.f(s0.f.b.d, boolean, boolean, boolean, boolean, s0.f.b.g, s0.f.b.g, s0.f.b.h.d$a, boolean, s0.f.b.h.c, s0.f.b.h.c, int, int, int, int, float, boolean, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    public void g(s0.f.b.d dVar) {
        dVar.l(this.D);
        dVar.l(this.E);
        dVar.l(this.F);
        dVar.l(this.G);
        if (this.W > 0) {
            dVar.l(this.H);
        }
    }

    public void h() {
        if (this.d == null) {
            this.d = new k(this);
        }
        if (this.e == null) {
            this.e = new m(this);
        }
    }

    public c i(c.a aVar) {
        switch (aVar.ordinal()) {
            case 0:
                return null;
            case 1:
                return this.D;
            case 2:
                return this.E;
            case 3:
                return this.F;
            case 4:
                return this.G;
            case 5:
                return this.H;
            case 6:
                return this.K;
            case 7:
                return this.I;
            case 8:
                return this.J;
            default:
                throw new AssertionError(aVar.name());
        }
    }

    public int j() {
        return t() + this.R;
    }

    public a k(int i2) {
        if (i2 == 0) {
            return m();
        }
        if (i2 == 1) {
            return q();
        }
        return null;
    }

    public int l() {
        if (this.c0 == 8) {
            return 0;
        }
        return this.R;
    }

    public a m() {
        return this.O[0];
    }

    public d n(int i2) {
        c cVar;
        c cVar2;
        if (i2 == 0) {
            c cVar3 = this.F;
            c cVar4 = cVar3.f;
            if (cVar4 == null || cVar4.f != cVar3) {
                return null;
            }
            return cVar4.d;
        } else if (i2 == 1 && (cVar2 = (cVar = this.G).f) != null && cVar2.f == cVar) {
            return cVar2.d;
        } else {
            return null;
        }
    }

    public d o(int i2) {
        c cVar;
        c cVar2;
        if (i2 == 0) {
            c cVar3 = this.D;
            c cVar4 = cVar3.f;
            if (cVar4 == null || cVar4.f != cVar3) {
                return null;
            }
            return cVar4.d;
        } else if (i2 == 1 && (cVar2 = (cVar = this.E).f) != null && cVar2.f == cVar) {
            return cVar2.d;
        } else {
            return null;
        }
    }

    public int p() {
        return s() + this.Q;
    }

    public a q() {
        return this.O[1];
    }

    public int r() {
        if (this.c0 == 8) {
            return 0;
        }
        return this.Q;
    }

    public int s() {
        d dVar = this.P;
        return (dVar == null || !(dVar instanceof e)) ? this.U : ((e) dVar).f64r0 + this.U;
    }

    public int t() {
        d dVar = this.P;
        return (dVar == null || !(dVar instanceof e)) ? this.V : ((e) dVar).f65s0 + this.V;
    }

    public String toString() {
        String str = BuildConfig.FLAVOR;
        StringBuilder s2 = m0.b.a.a.a.s(str);
        if (this.d0 != null) {
            str = m0.b.a.a.a.l(m0.b.a.a.a.s("id: "), this.d0, " ");
        }
        s2.append(str);
        s2.append("(");
        s2.append(this.U);
        s2.append(", ");
        s2.append(this.V);
        s2.append(") - (");
        s2.append(this.Q);
        s2.append(" x ");
        return m0.b.a.a.a.k(s2, this.R, ")");
    }

    public boolean u(int i2) {
        if (i2 == 0) {
            return (this.D.f != null ? 1 : 0) + (this.F.f != null ? 1 : 0) < 2;
        }
        return ((this.E.f != null ? 1 : 0) + (this.G.f != null ? 1 : 0)) + (this.H.f != null ? 1 : 0) < 2;
    }

    public final boolean v(int i2) {
        int i3 = i2 * 2;
        c[] cVarArr = this.L;
        if (!(cVarArr[i3].f == null || cVarArr[i3].f.f == cVarArr[i3])) {
            int i4 = i3 + 1;
            return cVarArr[i4].f != null && cVarArr[i4].f.f == cVarArr[i4];
        }
    }

    public boolean w() {
        c cVar = this.D;
        c cVar2 = cVar.f;
        if (cVar2 != null && cVar2.f == cVar) {
            return true;
        }
        c cVar3 = this.F;
        c cVar4 = cVar3.f;
        return cVar4 != null && cVar4.f == cVar3;
    }

    public boolean x() {
        c cVar = this.E;
        c cVar2 = cVar.f;
        if (cVar2 != null && cVar2.f == cVar) {
            return true;
        }
        c cVar3 = this.G;
        c cVar4 = cVar3.f;
        return cVar4 != null && cVar4.f == cVar3;
    }

    public boolean y() {
        return this.g && this.c0 != 8;
    }

    public boolean z() {
        return this.h || (this.D.c && this.F.c);
    }
}
