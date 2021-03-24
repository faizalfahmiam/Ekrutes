package s0.f.b.h;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import s0.d.a;
import s0.f.b.d;
import s0.f.b.h.d;
import s0.f.b.h.l.b;

public class e extends k {
    public WeakReference<c> A0 = null;
    public WeakReference<c> B0 = null;
    public WeakReference<c> C0 = null;
    public WeakReference<c> D0 = null;
    public b.a E0 = new b.a();

    /* renamed from: m0  reason: collision with root package name */
    public b f61m0 = new b(this);

    /* renamed from: n0  reason: collision with root package name */
    public s0.f.b.h.l.e f62n0 = new s0.f.b.h.l.e(this);
    public b.AbstractC0210b o0 = null;
    public boolean p0 = false;

    /* renamed from: q0  reason: collision with root package name */
    public d f63q0 = new d();

    /* renamed from: r0  reason: collision with root package name */
    public int f64r0;

    /* renamed from: s0  reason: collision with root package name */
    public int f65s0;

    /* renamed from: t0  reason: collision with root package name */
    public int f66t0 = 0;

    /* renamed from: u0  reason: collision with root package name */
    public int f67u0 = 0;

    /* renamed from: v0  reason: collision with root package name */
    public b[] f68v0 = new b[4];

    /* renamed from: w0  reason: collision with root package name */
    public b[] f69w0 = new b[4];

    /* renamed from: x0  reason: collision with root package name */
    public int f70x0 = 257;

    /* renamed from: y0  reason: collision with root package name */
    public boolean f71y0 = false;

    /* renamed from: z0  reason: collision with root package name */
    public boolean f72z0 = false;

    public static boolean X(d dVar, b.AbstractC0210b bVar, b.a aVar, int i) {
        int i2;
        int i3;
        d.a aVar2 = d.a.WRAP_CONTENT;
        d.a aVar3 = d.a.FIXED;
        if (bVar == null) {
            return false;
        }
        aVar.a = dVar.m();
        aVar.b = dVar.q();
        aVar.c = dVar.r();
        aVar.d = dVar.l();
        aVar.i = false;
        aVar.j = i;
        d.a aVar4 = aVar.a;
        d.a aVar5 = d.a.MATCH_CONSTRAINT;
        boolean z = aVar4 == aVar5;
        boolean z2 = aVar.b == aVar5;
        boolean z3 = z && dVar.S > 0.0f;
        boolean z4 = z2 && dVar.S > 0.0f;
        if (z && dVar.u(0) && dVar.l == 0 && !z3) {
            aVar.a = aVar2;
            if (z2 && dVar.m == 0) {
                aVar.a = aVar3;
            }
            z = false;
        }
        if (z2 && dVar.u(1) && dVar.m == 0 && !z4) {
            aVar.b = aVar2;
            if (z && dVar.l == 0) {
                aVar.b = aVar3;
            }
            z2 = false;
        }
        if (dVar.z()) {
            aVar.a = aVar3;
            z = false;
        }
        if (dVar.A()) {
            aVar.b = aVar3;
            z2 = false;
        }
        if (z3) {
            if (dVar.n[0] == 4) {
                aVar.a = aVar3;
            } else if (!z2) {
                if (aVar.b == aVar3) {
                    i3 = aVar.d;
                } else {
                    aVar.a = aVar2;
                    ((ConstraintLayout.b) bVar).b(dVar, aVar);
                    i3 = aVar.f;
                }
                aVar.a = aVar3;
                int i4 = dVar.T;
                aVar.c = (int) ((i4 == 0 || i4 == -1) ? dVar.S * ((float) i3) : dVar.S / ((float) i3));
            }
        }
        if (z4) {
            if (dVar.n[1] == 4) {
                aVar.b = aVar3;
            } else if (!z) {
                if (aVar.a == aVar3) {
                    i2 = aVar.c;
                } else {
                    aVar.b = aVar2;
                    ((ConstraintLayout.b) bVar).b(dVar, aVar);
                    i2 = aVar.e;
                }
                aVar.b = aVar3;
                int i5 = dVar.T;
                aVar.d = (int) ((i5 == 0 || i5 == -1) ? ((float) i2) / dVar.S : ((float) i2) * dVar.S);
            }
        }
        ((ConstraintLayout.b) bVar).b(dVar, aVar);
        dVar.M(aVar.e);
        dVar.H(aVar.f);
        dVar.y = aVar.h;
        dVar.E(aVar.g);
        aVar.j = 0;
        return aVar.i;
    }

    @Override // s0.f.b.h.d, s0.f.b.h.k
    public void B() {
        this.f63q0.u();
        this.f64r0 = 0;
        this.f65s0 = 0;
        super.B();
    }

    @Override // s0.f.b.h.d
    public void N(boolean z, boolean z2) {
        super.N(z, z2);
        int size = this.l0.size();
        for (int i = 0; i < size; i++) {
            this.l0.get(i).N(z, z2);
        }
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARNING: Code restructure failed: missing block: B:339:0x05dd, code lost:
        r0 = false;
     */
    /* JADX WARNING: Removed duplicated region for block: B:324:0x05a8  */
    /* JADX WARNING: Removed duplicated region for block: B:353:0x0603  */
    /* JADX WARNING: Removed duplicated region for block: B:358:0x0619  */
    /* JADX WARNING: Removed duplicated region for block: B:367:0x064b  */
    /* JADX WARNING: Removed duplicated region for block: B:377:0x0670  */
    /* JADX WARNING: Removed duplicated region for block: B:383:0x0684  */
    /* JADX WARNING: Removed duplicated region for block: B:389:0x06a1  */
    /* JADX WARNING: Removed duplicated region for block: B:438:0x07ae  */
    /* JADX WARNING: Removed duplicated region for block: B:441:0x07d4  */
    /* JADX WARNING: Removed duplicated region for block: B:445:0x07ec  */
    /* JADX WARNING: Removed duplicated region for block: B:465:0x0863  */
    /* JADX WARNING: Removed duplicated region for block: B:468:0x087e  */
    /* JADX WARNING: Removed duplicated region for block: B:469:0x088a  */
    /* JADX WARNING: Removed duplicated region for block: B:471:0x088d  */
    /* JADX WARNING: Removed duplicated region for block: B:487:0x08d0  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // s0.f.b.h.k
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void P() {
        /*
        // Method dump skipped, instructions count: 2272
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.f.b.h.e.P():void");
    }

    public void Q(d dVar, int i) {
        if (i == 0) {
            int i2 = this.f66t0 + 1;
            b[] bVarArr = this.f69w0;
            if (i2 >= bVarArr.length) {
                this.f69w0 = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
            }
            b[] bVarArr2 = this.f69w0;
            int i3 = this.f66t0;
            bVarArr2[i3] = new b(dVar, 0, this.p0);
            this.f66t0 = i3 + 1;
        } else if (i == 1) {
            int i4 = this.f67u0 + 1;
            b[] bVarArr3 = this.f68v0;
            if (i4 >= bVarArr3.length) {
                this.f68v0 = (b[]) Arrays.copyOf(bVarArr3, bVarArr3.length * 2);
            }
            b[] bVarArr4 = this.f68v0;
            int i5 = this.f67u0;
            bVarArr4[i5] = new b(dVar, 1, this.p0);
            this.f67u0 = i5 + 1;
        }
    }

    public boolean R(s0.f.b.d dVar) {
        d.a aVar = d.a.FIXED;
        d.a aVar2 = d.a.WRAP_CONTENT;
        boolean Y = Y(64);
        d(dVar, Y);
        int size = this.l0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            d dVar2 = this.l0.get(i);
            boolean[] zArr = dVar2.N;
            zArr[0] = false;
            zArr[1] = false;
            if (dVar2 instanceof a) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                d dVar3 = this.l0.get(i2);
                if (dVar3 instanceof a) {
                    a aVar3 = (a) dVar3;
                    for (int i3 = 0; i3 < aVar3.f76m0; i3++) {
                        d dVar4 = aVar3.l0[i3];
                        int i4 = aVar3.f59n0;
                        if (i4 == 0 || i4 == 1) {
                            dVar4.N[0] = true;
                        } else if (i4 == 2 || i4 == 3) {
                            dVar4.N[1] = true;
                        }
                    }
                }
            }
        }
        for (int i5 = 0; i5 < size; i5++) {
            d dVar5 = this.l0.get(i5);
            if (dVar5.c()) {
                dVar5.d(dVar, Y);
            }
        }
        if (s0.f.b.d.p) {
            HashSet<d> hashSet = new HashSet<>();
            for (int i6 = 0; i6 < size; i6++) {
                d dVar6 = this.l0.get(i6);
                if (!dVar6.c()) {
                    hashSet.add(dVar6);
                }
            }
            b(this, dVar, hashSet, m() == aVar2 ? 0 : 1, false);
            Iterator<d> it = hashSet.iterator();
            while (it.hasNext()) {
                d next = it.next();
                i.a(this, dVar, next);
                next.d(dVar, Y);
            }
        } else {
            for (int i7 = 0; i7 < size; i7++) {
                d dVar7 = this.l0.get(i7);
                if (dVar7 instanceof e) {
                    d.a[] aVarArr = dVar7.O;
                    d.a aVar4 = aVarArr[0];
                    d.a aVar5 = aVarArr[1];
                    if (aVar4 == aVar2) {
                        aVarArr[0] = aVar;
                    }
                    if (aVar5 == aVar2) {
                        aVarArr[1] = aVar;
                    }
                    dVar7.d(dVar, Y);
                    if (aVar4 == aVar2) {
                        dVar7.I(aVar4);
                    }
                    if (aVar5 == aVar2) {
                        dVar7.L(aVar5);
                    }
                } else {
                    i.a(this, dVar, dVar7);
                    if (!dVar7.c()) {
                        dVar7.d(dVar, Y);
                    }
                }
            }
        }
        if (this.f66t0 > 0) {
            a.a(this, dVar, null, 0);
        }
        if (this.f67u0 > 0) {
            a.a(this, dVar, null, 1);
        }
        return true;
    }

    public void S(c cVar) {
        WeakReference<c> weakReference = this.D0;
        if (weakReference == null || weakReference.get() == null || cVar.c() > this.D0.get().c()) {
            this.D0 = new WeakReference<>(cVar);
        }
    }

    public void T(c cVar) {
        WeakReference<c> weakReference = this.C0;
        if (weakReference == null || weakReference.get() == null || cVar.c() > this.C0.get().c()) {
            this.C0 = new WeakReference<>(cVar);
        }
    }

    public void U(c cVar) {
        WeakReference<c> weakReference = this.A0;
        if (weakReference == null || weakReference.get() == null || cVar.c() > this.A0.get().c()) {
            this.A0 = new WeakReference<>(cVar);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00ff  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x012c A[EDGE_INSN: B:76:0x012c->B:61:0x012c ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean V(boolean r14, int r15) {
        /*
        // Method dump skipped, instructions count: 311
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.f.b.h.e.V(boolean, int):boolean");
    }

    public void W() {
        this.f62n0.b = true;
    }

    public boolean Y(int i) {
        return (this.f70x0 & i) == i;
    }

    public void Z(int i) {
        this.f70x0 = i;
        s0.f.b.d.p = Y(512);
    }
}
