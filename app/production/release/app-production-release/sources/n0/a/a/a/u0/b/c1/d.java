package n0.a.a.a.u0.b.c1;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import n0.a.a.a.u0.b.a;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.i0;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.m;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.b.w0;
import n0.a.a.a.u0.b.y0;
import n0.a.a.a.u0.b.z0;
import n0.a.a.a.u0.j.w.o.g;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.d1;
import n0.a.a.a.u0.m.j1;

public abstract class d extends m implements i0 {
    public static final n0.a.a.a.u0.f.d h = n0.a.a.a.u0.f.d.t("<this>");

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(h hVar) {
        super(hVar, h);
        if (hVar != null) {
        } else {
            Z(0);
            throw null;
        }
    }

    public static /* synthetic */ void Z(int i) {
        String str;
        int i2;
        switch (i) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "substitutor";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i) {
            case 2:
                objArr[1] = "getTypeParameters";
                break;
            case 3:
                objArr[1] = "getType";
                break;
            case 4:
                objArr[1] = "getValueParameters";
                break;
            case 5:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 6:
                objArr[1] = "getVisibility";
                break;
            case 7:
                objArr[1] = "getOriginal";
                break;
            case 8:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i) {
            case 1:
                objArr[2] = "substitute";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                throw new IllegalStateException(format);
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // n0.a.a.a.u0.b.a
    public List<r0> A() {
        List<r0> emptyList = Collections.emptyList();
        if (emptyList != null) {
            return emptyList;
        }
        Z(2);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.a
    public i0 I() {
        return null;
    }

    @Override // n0.a.a.a.u0.b.a
    public i0 S() {
        return null;
    }

    @Override // n0.a.a.a.u0.b.a
    public boolean Y() {
        return false;
    }

    @Override // n0.a.a.a.u0.b.a, n0.a.a.a.u0.b.k, n0.a.a.a.u0.b.c1.m
    public a a() {
        return this;
    }

    @Override // n0.a.a.a.u0.b.a, n0.a.a.a.u0.b.k, n0.a.a.a.u0.b.c1.m
    /* renamed from: a  reason: collision with other method in class */
    public k m4a() {
        return this;
    }

    @Override // n0.a.a.a.u0.b.v0
    public d0 b() {
        d0 b = getValue().b();
        if (b != null) {
            return b;
        }
        Z(3);
        throw null;
    }

    /* Return type fixed from 'n0.a.a.a.u0.b.i0' to match base method */
    @Override // n0.a.a.a.u0.b.i0, n0.a.a.a.u0.b.o0
    public a e(d1 d1Var) {
        j1 j1Var;
        d0 d0Var;
        if (d1Var == null) {
            Z(1);
            throw null;
        } else if (d1Var.h()) {
            return this;
        } else {
            if (c() instanceof e) {
                d0Var = b();
                j1Var = j1.OUT_VARIANCE;
            } else {
                d0Var = b();
                j1Var = j1.INVARIANT;
            }
            d0 k = d1Var.k(d0Var, j1Var);
            if (k == null) {
                return null;
            }
            return k == b() ? this : new i0(c(), new g(k), r());
        }
    }

    @Override // n0.a.a.a.u0.b.a
    public Collection<? extends a> g() {
        Set emptySet = Collections.emptySet();
        if (emptySet != null) {
            return emptySet;
        }
        Z(5);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.o
    public z0 h() {
        z0 z0Var = y0.f;
        if (z0Var != null) {
            return z0Var;
        }
        Z(6);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.a
    public d0 i() {
        return b();
    }

    @Override // n0.a.a.a.u0.b.k
    public <R, D> R i0(m<R, D> mVar, D d) {
        return mVar.k(this, d);
    }

    @Override // n0.a.a.a.u0.b.a
    public List<w0> j() {
        List<w0> emptyList = Collections.emptyList();
        if (emptyList != null) {
            return emptyList;
        }
        Z(4);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.n
    public m0 v() {
        return m0.a;
    }
}
