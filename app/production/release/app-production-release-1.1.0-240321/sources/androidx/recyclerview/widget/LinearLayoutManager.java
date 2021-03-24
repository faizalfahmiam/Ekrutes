package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import u0.t.b.m;
import u0.t.b.o;
import u0.t.b.t;

public class LinearLayoutManager extends RecyclerView.o implements RecyclerView.z.b {
    public int A;
    public d B;
    public final a C;
    public final b D;
    public int E;
    public int[] F;
    public int r;
    public c s;
    public t t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public int z;

    public static class a {
        public t a;
        public int b;
        public int c;
        public boolean d;
        public boolean e;

        public a() {
            d();
        }

        public void a() {
            this.c = this.d ? this.a.g() : this.a.k();
        }

        public void b(View view, int i) {
            if (this.d) {
                this.c = this.a.m() + this.a.b(view);
            } else {
                this.c = this.a.e(view);
            }
            this.b = i;
        }

        public void c(View view, int i) {
            int i2;
            int m = this.a.m();
            if (m >= 0) {
                b(view, i);
                return;
            }
            this.b = i;
            if (this.d) {
                int g = (this.a.g() - m) - this.a.b(view);
                this.c = this.a.g() - g;
                if (g > 0) {
                    int c2 = this.c - this.a.c(view);
                    int k = this.a.k();
                    int min = c2 - (Math.min(this.a.e(view) - k, 0) + k);
                    if (min < 0) {
                        i2 = Math.min(g, -min) + this.c;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                int e2 = this.a.e(view);
                int k2 = e2 - this.a.k();
                this.c = e2;
                if (k2 > 0) {
                    int g2 = (this.a.g() - Math.min(0, (this.a.g() - m) - this.a.b(view))) - (this.a.c(view) + e2);
                    if (g2 < 0) {
                        i2 = this.c - Math.min(k2, -g2);
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.c = i2;
        }

        public void d() {
            this.b = -1;
            this.c = RecyclerView.UNDEFINED_DURATION;
            this.d = false;
            this.e = false;
        }

        public String toString() {
            StringBuilder s = o0.b.a.a.a.s("AnchorInfo{mPosition=");
            s.append(this.b);
            s.append(", mCoordinate=");
            s.append(this.c);
            s.append(", mLayoutFromEnd=");
            s.append(this.d);
            s.append(", mValid=");
            s.append(this.e);
            s.append('}');
            return s.toString();
        }
    }

    public static class b {
        public int a;
        public boolean b;
        public boolean c;
        public boolean d;
    }

    public static class c {
        public boolean a = true;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h = 0;
        public int i = 0;
        public int j;
        public List<RecyclerView.d0> k = null;
        public boolean l;

        public void a(View view) {
            int i2;
            int a2;
            int size = this.k.size();
            View view2 = null;
            int i3 = Integer.MAX_VALUE;
            for (int i4 = 0; i4 < size; i4++) {
                View view3 = this.k.get(i4).a;
                RecyclerView.p pVar = (RecyclerView.p) view3.getLayoutParams();
                if (view3 != view && !pVar.c() && (a2 = (pVar.a() - this.d) * this.e) >= 0 && a2 < i3) {
                    view2 = view3;
                    if (a2 == 0) {
                        break;
                    }
                    i3 = a2;
                }
            }
            if (view2 == null) {
                i2 = -1;
            } else {
                i2 = ((RecyclerView.p) view2.getLayoutParams()).a();
            }
            this.d = i2;
        }

        public boolean b(RecyclerView.a0 a0Var) {
            int i2 = this.d;
            return i2 >= 0 && i2 < a0Var.b();
        }

        public View c(RecyclerView.v vVar) {
            List<RecyclerView.d0> list = this.k;
            if (list != null) {
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    View view = this.k.get(i2).a;
                    RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
                    if (!pVar.c() && this.d == pVar.a()) {
                        a(view);
                        return view;
                    }
                }
                return null;
            }
            View view2 = vVar.k(this.d, false, RecyclerView.FOREVER_NS).a;
            this.d += this.e;
            return view2;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();
        public int f;
        public int g;
        public boolean h;

        public static class a implements Parcelable.Creator<d> {
            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            /* Return type fixed from 'java.lang.Object[]' to match base method */
            @Override // android.os.Parcelable.Creator
            public d[] newArray(int i) {
                return new d[i];
            }
        }

        public d() {
        }

        public d(Parcel parcel) {
            this.f = parcel.readInt();
            this.g = parcel.readInt();
            this.h = parcel.readInt() != 1 ? false : true;
        }

        public d(d dVar) {
            this.f = dVar.f;
            this.g = dVar.g;
            this.h = dVar.h;
        }

        public boolean a() {
            return this.f >= 0;
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f);
            parcel.writeInt(this.g);
            parcel.writeInt(this.h ? 1 : 0);
        }
    }

    public LinearLayoutManager(int i, boolean z2) {
        this.r = 1;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = true;
        this.z = -1;
        this.A = RecyclerView.UNDEFINED_DURATION;
        this.B = null;
        this.C = new a();
        this.D = new b();
        this.E = 2;
        this.F = new int[2];
        C1(i);
        d(null);
        if (z2 != this.v) {
            this.v = z2;
            K0();
        }
    }

    public LinearLayoutManager(Context context) {
        this(1, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable A0() {
        d dVar = this.B;
        if (dVar != null) {
            return new d(dVar);
        }
        d dVar2 = new d();
        if (y() > 0) {
            f1();
            boolean z2 = this.u ^ this.w;
            dVar2.h = z2;
            if (z2) {
                View s1 = s1();
                dVar2.g = this.t.g() - this.t.b(s1);
                dVar2.f = Q(s1);
            } else {
                View t1 = t1();
                dVar2.f = Q(t1);
                dVar2.g = this.t.e(t1) - this.t.k();
            }
        } else {
            dVar2.f = -1;
        }
        return dVar2;
    }

    public final void A1() {
        this.w = (this.r == 1 || !u1()) ? this.v : !this.v;
    }

    public int B1(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (y() == 0 || i == 0) {
            return 0;
        }
        f1();
        this.s.a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        E1(i2, abs, true, a0Var);
        c cVar = this.s;
        int g1 = g1(vVar, cVar, a0Var, false) + cVar.g;
        if (g1 < 0) {
            return 0;
        }
        if (abs > g1) {
            i = i2 * g1;
        }
        this.t.p(-i);
        this.s.j = i;
        return i;
    }

    public void C1(int i) {
        if (i == 0 || i == 1) {
            d(null);
            if (i != this.r || this.t == null) {
                t a2 = t.a(this, i);
                this.t = a2;
                this.C.a = a2;
                this.r = i;
                K0();
                return;
            }
            return;
        }
        throw new IllegalArgumentException(o0.b.a.a.a.c("invalid orientation:", i));
    }

    public void D1(boolean z2) {
        d(null);
        if (this.x != z2) {
            this.x = z2;
            K0();
        }
    }

    public final void E1(int i, int i2, boolean z2, RecyclerView.a0 a0Var) {
        int i3;
        this.s.l = z1();
        this.s.f = i;
        int[] iArr = this.F;
        boolean z3 = false;
        iArr[0] = 0;
        int i4 = 1;
        iArr[1] = 0;
        Z0(a0Var, iArr);
        int max = Math.max(0, this.F[0]);
        int max2 = Math.max(0, this.F[1]);
        if (i == 1) {
            z3 = true;
        }
        c cVar = this.s;
        int i5 = z3 ? max2 : max;
        cVar.h = i5;
        if (!z3) {
            max = max2;
        }
        cVar.i = max;
        if (z3) {
            cVar.h = this.t.h() + i5;
            View s1 = s1();
            c cVar2 = this.s;
            if (this.w) {
                i4 = -1;
            }
            cVar2.e = i4;
            int Q = Q(s1);
            c cVar3 = this.s;
            cVar2.d = Q + cVar3.e;
            cVar3.b = this.t.b(s1);
            i3 = this.t.b(s1) - this.t.g();
        } else {
            View t1 = t1();
            c cVar4 = this.s;
            cVar4.h = this.t.k() + cVar4.h;
            c cVar5 = this.s;
            if (!this.w) {
                i4 = -1;
            }
            cVar5.e = i4;
            int Q2 = Q(t1);
            c cVar6 = this.s;
            cVar5.d = Q2 + cVar6.e;
            cVar6.b = this.t.e(t1);
            i3 = (-this.t.e(t1)) + this.t.k();
        }
        c cVar7 = this.s;
        cVar7.c = i2;
        if (z2) {
            cVar7.c = i2 - i3;
        }
        cVar7.g = i3;
    }

    public final void F1(int i, int i2) {
        this.s.c = this.t.g() - i2;
        c cVar = this.s;
        cVar.e = this.w ? -1 : 1;
        cVar.d = i;
        cVar.f = 1;
        cVar.b = i2;
        cVar.g = RecyclerView.UNDEFINED_DURATION;
    }

    public final void G1(int i, int i2) {
        this.s.c = i2 - this.t.k();
        c cVar = this.s;
        cVar.d = i;
        cVar.e = this.w ? 1 : -1;
        cVar.f = -1;
        cVar.b = i2;
        cVar.g = RecyclerView.UNDEFINED_DURATION;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int L0(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.r == 1) {
            return 0;
        }
        return B1(i, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void M0(int i) {
        this.z = i;
        this.A = RecyclerView.UNDEFINED_DURATION;
        d dVar = this.B;
        if (dVar != null) {
            dVar.f = -1;
        }
        K0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int N0(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.r == 0) {
            return 0;
        }
        return B1(i, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean U0() {
        boolean z2;
        if (!(this.o == 1073741824 || this.n == 1073741824)) {
            int y2 = y();
            int i = 0;
            while (true) {
                if (i >= y2) {
                    z2 = false;
                    break;
                }
                ViewGroup.LayoutParams layoutParams = x(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    z2 = true;
                    break;
                }
                i++;
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean V() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void W0(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i) {
        o oVar = new o(recyclerView.getContext());
        oVar.a = i;
        X0(oVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean Y0() {
        return this.B == null && this.u == this.x;
    }

    public void Z0(RecyclerView.a0 a0Var, int[] iArr) {
        int i;
        int l = a0Var.a != -1 ? this.t.l() : 0;
        if (this.s.f == -1) {
            i = 0;
        } else {
            i = l;
            l = 0;
        }
        iArr[0] = l;
        iArr[1] = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public PointF a(int i) {
        if (y() == 0) {
            return null;
        }
        boolean z2 = false;
        int i2 = 1;
        if (i < Q(x(0))) {
            z2 = true;
        }
        if (z2 != this.w) {
            i2 = -1;
        }
        return this.r == 0 ? new PointF((float) i2, 0.0f) : new PointF(0.0f, (float) i2);
    }

    public void a1(RecyclerView.a0 a0Var, c cVar, RecyclerView.o.c cVar2) {
        int i = cVar.d;
        if (i >= 0 && i < a0Var.b()) {
            ((m.b) cVar2).a(i, Math.max(0, cVar.g));
        }
    }

    public final int b1(RecyclerView.a0 a0Var) {
        if (y() == 0) {
            return 0;
        }
        f1();
        return u0.h.b.c.j(a0Var, this.t, j1(!this.y, true), i1(!this.y, true), this, this.y);
    }

    public final int c1(RecyclerView.a0 a0Var) {
        if (y() == 0) {
            return 0;
        }
        f1();
        return u0.h.b.c.k(a0Var, this.t, j1(!this.y, true), i1(!this.y, true), this, this.y, this.w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void d(String str) {
        RecyclerView recyclerView;
        if (this.B == null && (recyclerView = this.b) != null) {
            recyclerView.assertNotInLayoutOrScroll(str);
        }
    }

    public final int d1(RecyclerView.a0 a0Var) {
        if (y() == 0) {
            return 0;
        }
        f1();
        return u0.h.b.c.l(a0Var, this.t, j1(!this.y, true), i1(!this.y, true), this, this.y);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean e() {
        return this.r == 0;
    }

    public int e1(int i) {
        if (i == 1) {
            return (this.r != 1 && u1()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.r != 1 && u1()) ? -1 : 1;
        }
        if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i == 130 && this.r == 1) {
                        return 1;
                    }
                    return RecyclerView.UNDEFINED_DURATION;
                } else if (this.r == 0) {
                    return 1;
                } else {
                    return RecyclerView.UNDEFINED_DURATION;
                }
            } else if (this.r == 1) {
                return -1;
            } else {
                return RecyclerView.UNDEFINED_DURATION;
            }
        } else if (this.r == 0) {
            return -1;
        } else {
            return RecyclerView.UNDEFINED_DURATION;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean f() {
        return this.r == 1;
    }

    public void f1() {
        if (this.s == null) {
            this.s = new c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void g0(RecyclerView recyclerView, RecyclerView.v vVar) {
        f0();
    }

    public int g1(RecyclerView.v vVar, c cVar, RecyclerView.a0 a0Var, boolean z2) {
        int i = cVar.c;
        int i2 = cVar.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                cVar.g = i2 + i;
            }
            x1(vVar, cVar);
        }
        int i3 = cVar.c + cVar.h;
        b bVar = this.D;
        while (true) {
            if ((!cVar.l && i3 <= 0) || !cVar.b(a0Var)) {
                break;
            }
            bVar.a = 0;
            bVar.b = false;
            bVar.c = false;
            bVar.d = false;
            v1(vVar, a0Var, cVar, bVar);
            if (!bVar.b) {
                int i4 = cVar.b;
                int i5 = bVar.a;
                cVar.b = (cVar.f * i5) + i4;
                if (!bVar.c || cVar.k != null || !a0Var.g) {
                    cVar.c -= i5;
                    i3 -= i5;
                }
                int i6 = cVar.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    cVar.g = i7;
                    int i8 = cVar.c;
                    if (i8 < 0) {
                        cVar.g = i7 + i8;
                    }
                    x1(vVar, cVar);
                }
                if (z2 && bVar.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - cVar.c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View h0(View view, int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int e12;
        View view2;
        A1();
        if (y() == 0 || (e12 = e1(i)) == Integer.MIN_VALUE) {
            return null;
        }
        f1();
        E1(e12, (int) (((float) this.t.l()) * 0.33333334f), false, a0Var);
        c cVar = this.s;
        cVar.g = RecyclerView.UNDEFINED_DURATION;
        cVar.a = false;
        g1(vVar, cVar, a0Var, true);
        if (e12 == -1) {
            if (this.w) {
                view2 = n1(y() - 1, -1);
            } else {
                view2 = n1(0, y());
            }
        } else if (this.w) {
            view2 = n1(0, y());
        } else {
            view2 = n1(y() - 1, -1);
        }
        View t1 = e12 == -1 ? t1() : s1();
        if (!t1.hasFocusable()) {
            return view2;
        }
        if (view2 == null) {
            return null;
        }
        return t1;
    }

    public final View h1(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return p1(vVar, a0Var, 0, y(), a0Var.b());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void i(int i, int i2, RecyclerView.a0 a0Var, RecyclerView.o.c cVar) {
        if (this.r != 0) {
            i = i2;
        }
        if (y() != 0 && i != 0) {
            f1();
            E1(i > 0 ? 1 : -1, Math.abs(i), true, a0Var);
            a1(a0Var, this.s, cVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void i0(AccessibilityEvent accessibilityEvent) {
        RecyclerView.v vVar = this.b.mRecycler;
        j0(accessibilityEvent);
        if (y() > 0) {
            accessibilityEvent.setFromIndex(k1());
            accessibilityEvent.setToIndex(m1());
        }
    }

    public View i1(boolean z2, boolean z3) {
        int y2;
        int i;
        if (this.w) {
            y2 = 0;
            i = y();
        } else {
            y2 = y() - 1;
            i = -1;
        }
        return o1(y2, i, z2, z3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void j(int i, RecyclerView.o.c cVar) {
        boolean z2;
        int i2;
        d dVar = this.B;
        int i3 = -1;
        if (dVar == null || !dVar.a()) {
            A1();
            z2 = this.w;
            i2 = this.z;
            if (i2 == -1) {
                i2 = z2 ? i - 1 : 0;
            }
        } else {
            d dVar2 = this.B;
            z2 = dVar2.h;
            i2 = dVar2.f;
        }
        if (!z2) {
            i3 = 1;
        }
        for (int i4 = 0; i4 < this.E && i2 >= 0 && i2 < i; i4++) {
            ((m.b) cVar).a(i2, 0);
            i2 += i3;
        }
    }

    public View j1(boolean z2, boolean z3) {
        int i;
        int y2;
        if (this.w) {
            i = y() - 1;
            y2 = -1;
        } else {
            i = 0;
            y2 = y();
        }
        return o1(i, y2, z2, z3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int k(RecyclerView.a0 a0Var) {
        return b1(a0Var);
    }

    public int k1() {
        View o1 = o1(0, y(), false, true);
        if (o1 == null) {
            return -1;
        }
        return Q(o1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int l(RecyclerView.a0 a0Var) {
        return c1(a0Var);
    }

    public final View l1(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return p1(vVar, a0Var, y() - 1, -1, a0Var.b());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int m(RecyclerView.a0 a0Var) {
        return d1(a0Var);
    }

    public int m1() {
        View o1 = o1(y() - 1, -1, false, true);
        if (o1 == null) {
            return -1;
        }
        return Q(o1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int n(RecyclerView.a0 a0Var) {
        return b1(a0Var);
    }

    public View n1(int i, int i2) {
        int i3;
        int i4;
        f1();
        if ((i2 > i ? 1 : i2 < i ? (char) 65535 : 0) == 0) {
            return x(i);
        }
        if (this.t.e(x(i)) < this.t.k()) {
            i4 = 16644;
            i3 = 16388;
        } else {
            i4 = 4161;
            i3 = 4097;
        }
        return (this.r == 0 ? this.e : this.f).a(i, i2, i4, i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int o(RecyclerView.a0 a0Var) {
        return c1(a0Var);
    }

    public View o1(int i, int i2, boolean z2, boolean z3) {
        f1();
        int i3 = 320;
        int i4 = z2 ? 24579 : 320;
        if (!z3) {
            i3 = 0;
        }
        return (this.r == 0 ? this.e : this.f).a(i, i2, i4, i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int p(RecyclerView.a0 a0Var) {
        return d1(a0Var);
    }

    public View p1(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i, int i2, int i3) {
        f1();
        int k = this.t.k();
        int g = this.t.g();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View x2 = x(i);
            int Q = Q(x2);
            if (Q >= 0 && Q < i3) {
                if (((RecyclerView.p) x2.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = x2;
                    }
                } else if (this.t.e(x2) < g && this.t.b(x2) >= k) {
                    return x2;
                } else {
                    if (view == null) {
                        view = x2;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    public final int q1(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z2) {
        int g;
        int g2 = this.t.g() - i;
        if (g2 <= 0) {
            return 0;
        }
        int i2 = -B1(-g2, vVar, a0Var);
        int i3 = i + i2;
        if (!z2 || (g = this.t.g() - i3) <= 0) {
            return i2;
        }
        this.t.p(g);
        return g + i2;
    }

    public final int r1(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z2) {
        int k;
        int k2 = i - this.t.k();
        if (k2 <= 0) {
            return 0;
        }
        int i2 = -B1(k2, vVar, a0Var);
        int i3 = i + i2;
        if (!z2 || (k = i3 - this.t.k()) <= 0) {
            return i2;
        }
        this.t.p(-k);
        return i2 - k;
    }

    public final View s1() {
        return x(this.w ? 0 : y() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View t(int i) {
        int y2 = y();
        if (y2 == 0) {
            return null;
        }
        int Q = i - Q(x(0));
        if (Q >= 0 && Q < y2) {
            View x2 = x(Q);
            if (Q(x2) == i) {
                return x2;
            }
        }
        return super.t(i);
    }

    public final View t1() {
        return x(this.w ? y() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p u() {
        return new RecyclerView.p(-2, -2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:126:0x0222  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0175  */
    @Override // androidx.recyclerview.widget.RecyclerView.o
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void u0(androidx.recyclerview.widget.RecyclerView.v r17, androidx.recyclerview.widget.RecyclerView.a0 r18) {
        /*
        // Method dump skipped, instructions count: 1072
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.LinearLayoutManager.u0(androidx.recyclerview.widget.RecyclerView$v, androidx.recyclerview.widget.RecyclerView$a0):void");
    }

    public boolean u1() {
        return J() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void v0(RecyclerView.a0 a0Var) {
        this.B = null;
        this.z = -1;
        this.A = RecyclerView.UNDEFINED_DURATION;
        this.C.d();
    }

    public void v1(RecyclerView.v vVar, RecyclerView.a0 a0Var, c cVar, b bVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        View c2 = cVar.c(vVar);
        if (c2 == null) {
            bVar.b = true;
            return;
        }
        RecyclerView.p pVar = (RecyclerView.p) c2.getLayoutParams();
        if (cVar.k == null) {
            if (this.w == (cVar.f == -1)) {
                c(c2, -1, false);
            } else {
                c(c2, 0, false);
            }
        } else {
            if (this.w == (cVar.f == -1)) {
                c(c2, -1, true);
            } else {
                c(c2, 0, true);
            }
        }
        RecyclerView.p pVar2 = (RecyclerView.p) c2.getLayoutParams();
        Rect itemDecorInsetsForChild = this.b.getItemDecorInsetsForChild(c2);
        int z2 = RecyclerView.o.z(this.p, this.n, O() + N() + ((ViewGroup.MarginLayoutParams) pVar2).leftMargin + ((ViewGroup.MarginLayoutParams) pVar2).rightMargin + itemDecorInsetsForChild.left + itemDecorInsetsForChild.right + 0, ((ViewGroup.MarginLayoutParams) pVar2).width, e());
        int z3 = RecyclerView.o.z(this.q, this.o, M() + P() + ((ViewGroup.MarginLayoutParams) pVar2).topMargin + ((ViewGroup.MarginLayoutParams) pVar2).bottomMargin + itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom + 0, ((ViewGroup.MarginLayoutParams) pVar2).height, f());
        if (T0(c2, z2, z3, pVar2)) {
            c2.measure(z2, z3);
        }
        bVar.a = this.t.c(c2);
        if (this.r == 1) {
            if (u1()) {
                i5 = this.p - O();
                i4 = i5 - this.t.d(c2);
            } else {
                i4 = N();
                i5 = this.t.d(c2) + i4;
            }
            int i6 = cVar.f;
            int i7 = cVar.b;
            if (i6 == -1) {
                i = i7;
                i2 = i5;
                i3 = i7 - bVar.a;
            } else {
                i3 = i7;
                i2 = i5;
                i = bVar.a + i7;
            }
        } else {
            int P = P();
            int d2 = this.t.d(c2) + P;
            int i8 = cVar.f;
            int i9 = cVar.b;
            if (i8 == -1) {
                i2 = i9;
                i3 = P;
                i = d2;
                i4 = i9 - bVar.a;
            } else {
                i3 = P;
                i2 = bVar.a + i9;
                i = d2;
                i4 = i9;
            }
        }
        Z(c2, i4, i3, i2, i);
        if (pVar.c() || pVar.b()) {
            bVar.c = true;
        }
        bVar.d = c2.hasFocusable();
    }

    public void w1(RecyclerView.v vVar, RecyclerView.a0 a0Var, a aVar, int i) {
    }

    public final void x1(RecyclerView.v vVar, c cVar) {
        if (cVar.a && !cVar.l) {
            int i = cVar.g;
            int i2 = cVar.i;
            if (cVar.f == -1) {
                int y2 = y();
                if (i >= 0) {
                    int f = (this.t.f() - i) + i2;
                    if (this.w) {
                        for (int i3 = 0; i3 < y2; i3++) {
                            View x2 = x(i3);
                            if (this.t.e(x2) < f || this.t.o(x2) < f) {
                                y1(vVar, 0, i3);
                                return;
                            }
                        }
                        return;
                    }
                    int i4 = y2 - 1;
                    for (int i5 = i4; i5 >= 0; i5--) {
                        View x3 = x(i5);
                        if (this.t.e(x3) < f || this.t.o(x3) < f) {
                            y1(vVar, i4, i5);
                            return;
                        }
                    }
                }
            } else if (i >= 0) {
                int i6 = i - i2;
                int y3 = y();
                if (this.w) {
                    int i7 = y3 - 1;
                    for (int i8 = i7; i8 >= 0; i8--) {
                        View x4 = x(i8);
                        if (this.t.b(x4) > i6 || this.t.n(x4) > i6) {
                            y1(vVar, i7, i8);
                            return;
                        }
                    }
                    return;
                }
                for (int i9 = 0; i9 < y3; i9++) {
                    View x5 = x(i9);
                    if (this.t.b(x5) > i6 || this.t.n(x5) > i6) {
                        y1(vVar, 0, i9);
                        return;
                    }
                }
            }
        }
    }

    public final void y1(RecyclerView.v vVar, int i, int i2) {
        if (i != i2) {
            if (i2 > i) {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    H0(i3, vVar);
                }
                return;
            }
            while (i > i2) {
                H0(i, vVar);
                i--;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void z0(Parcelable parcelable) {
        if (parcelable instanceof d) {
            this.B = (d) parcelable;
            K0();
        }
    }

    public boolean z1() {
        return this.t.i() == 0 && this.t.f() == 0;
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.r = 1;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = true;
        this.z = -1;
        this.A = RecyclerView.UNDEFINED_DURATION;
        this.B = null;
        this.C = new a();
        this.D = new b();
        this.E = 2;
        this.F = new int[2];
        RecyclerView.o.d R = RecyclerView.o.R(context, attributeSet, i, i2);
        C1(R.a);
        boolean z2 = R.c;
        d(null);
        if (z2 != this.v) {
            this.v = z2;
            K0();
        }
        D1(R.d);
    }
}
