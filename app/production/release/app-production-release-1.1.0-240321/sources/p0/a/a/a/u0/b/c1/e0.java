package p0.a.a.a.u0.b.c1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p0.a.a.a.u0.b.a;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.b.b;
import p0.a.a.a.u0.b.f0;
import p0.a.a.a.u0.b.i0;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.b.r0;
import p0.a.a.a.u0.b.s;
import p0.a.a.a.u0.b.v;
import p0.a.a.a.u0.b.z0;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.m.d1;

public abstract class e0 extends n implements p0.a.a.a.u0.b.e0 {
    public boolean j;
    public final boolean k;
    public final v l;
    public final f0 m;
    public final boolean n;
    public final b.a o;
    public z0 p;
    public s q;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e0(v vVar, z0 z0Var, f0 f0Var, h hVar, d dVar, boolean z, boolean z2, boolean z3, b.a aVar, m0 m0Var) {
        super(f0Var.c(), hVar, dVar, m0Var);
        if (vVar == null) {
            Z(0);
            throw null;
        } else if (z0Var == null) {
            Z(1);
            throw null;
        } else if (hVar == null) {
            Z(3);
            throw null;
        } else if (m0Var != null) {
            this.q = null;
            this.l = vVar;
            this.p = z0Var;
            this.m = f0Var;
            this.j = z;
            this.k = z2;
            this.n = z3;
            this.o = aVar;
        } else {
            Z(5);
            throw null;
        }
    }

    public static /* synthetic */ void Z(int i) {
        String str;
        int i2;
        switch (i) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 7:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                i2 = 2;
                break;
            case 7:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "visibility";
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case 3:
                objArr[0] = "annotations";
                break;
            case 4:
                objArr[0] = "name";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 7:
                objArr[0] = "substitutor";
                break;
            case 14:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i) {
            case 6:
                objArr[1] = "getKind";
                break;
            case 7:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getModality";
                break;
            case 10:
                objArr[1] = "getVisibility";
                break;
            case 11:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 12:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 13:
                objArr[1] = "getOverriddenDescriptors";
                break;
        }
        switch (i) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            case 7:
                objArr[2] = "substitute";
                break;
            case 14:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                throw new IllegalStateException(format);
            case 7:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // p0.a.a.a.u0.b.a
    public List<r0> A() {
        List<r0> emptyList = Collections.emptyList();
        if (emptyList != null) {
            return emptyList;
        }
        Z(8);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.e0
    public boolean B0() {
        return this.j;
    }

    @Override // p0.a.a.a.u0.b.s
    public boolean C0() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.s
    public s E() {
        return this.q;
    }

    @Override // p0.a.a.a.u0.b.u
    public boolean H() {
        return this.k;
    }

    @Override // p0.a.a.a.u0.b.a
    public i0 I() {
        return y0().I();
    }

    @Override // p0.a.a.a.u0.b.u
    public boolean I0() {
        return false;
    }

    public Collection<p0.a.a.a.u0.b.e0> J0(boolean z) {
        ArrayList arrayList = new ArrayList(0);
        for (f0 f0Var : y0().g()) {
            Object q2 = z ? f0Var.q() : f0Var.L0();
            if (q2 != null) {
                arrayList.add(q2);
            }
        }
        return arrayList;
    }

    @Override // p0.a.a.a.u0.b.a
    public <V> V N(a.AbstractC0137a<V> aVar) {
        return null;
    }

    @Override // p0.a.a.a.u0.b.s
    public boolean N0() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.b
    public b O0(k kVar, v vVar, z0 z0Var, b.a aVar, boolean z) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    @Override // p0.a.a.a.u0.b.a
    public i0 S() {
        return y0().S();
    }

    @Override // p0.a.a.a.u0.b.a
    public boolean Y() {
        return false;
    }

    /* Return type fixed from 'p0.a.a.a.u0.b.s' to match base method */
    @Override // p0.a.a.a.u0.b.s, p0.a.a.a.u0.b.o0
    public a e(d1 d1Var) {
        if (d1Var == null) {
            Z(7);
            throw null;
        }
        throw new UnsupportedOperationException();
    }

    @Override // p0.a.a.a.u0.b.u, p0.a.a.a.u0.b.o
    public z0 h() {
        z0 z0Var = this.p;
        if (z0Var != null) {
            return z0Var;
        }
        Z(10);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.u
    public boolean j0() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.u
    public v m() {
        v vVar = this.l;
        if (vVar != null) {
            return vVar;
        }
        Z(9);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.b
    public b.a o() {
        b.a aVar = this.o;
        if (aVar != null) {
            return aVar;
        }
        Z(6);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.s
    public boolean p0() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.s
    public boolean q0() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.b
    public void r0(Collection<? extends b> collection) {
    }

    @Override // p0.a.a.a.u0.b.s
    public boolean s0() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.s
    public boolean t0() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.s
    public boolean u() {
        return this.n;
    }

    /* renamed from: v0 */
    public abstract p0.a.a.a.u0.b.e0 g0();

    @Override // p0.a.a.a.u0.b.e0
    public f0 y0() {
        f0 f0Var = this.m;
        if (f0Var != null) {
            return f0Var;
        }
        Z(12);
        throw null;
    }
}
