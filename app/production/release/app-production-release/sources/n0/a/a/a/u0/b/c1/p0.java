package n0.a.a.a.u0.b.c1;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import n0.a.a.a.u0.b.a;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.i0;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.b.w0;
import n0.a.a.a.u0.b.x0;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.m.d0;

public abstract class p0 extends n implements x0 {
    public d0 j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public p0(k kVar, h hVar, d dVar, d0 d0Var, m0 m0Var) {
        super(kVar, hVar, dVar, m0Var);
        if (kVar == null) {
            Z(0);
            throw null;
        } else if (hVar == null) {
            Z(1);
            throw null;
        } else if (dVar == null) {
            Z(2);
            throw null;
        } else if (m0Var != null) {
            this.j = d0Var;
        } else {
            Z(3);
            throw null;
        }
    }

    public static /* synthetic */ void Z(int i) {
        String str;
        int i2;
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case 4:
                objArr[1] = "getType";
                break;
            case 5:
                objArr[1] = "getOriginal";
                break;
            case 6:
                objArr[1] = "getValueParameters";
                break;
            case 7:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
        }
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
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
        Z(8);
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

    @Override // n0.a.a.a.u0.b.v0
    public d0 b() {
        d0 d0Var = this.j;
        if (d0Var != null) {
            return d0Var;
        }
        Z(4);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.a
    public Collection<? extends a> g() {
        Set emptySet = Collections.emptySet();
        if (emptySet != null) {
            return emptySet;
        }
        Z(7);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.a
    public d0 i() {
        d0 b = b();
        if (b != null) {
            return b;
        }
        Z(9);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.a
    public List<w0> j() {
        List<w0> emptyList = Collections.emptyList();
        if (emptyList != null) {
            return emptyList;
        }
        Z(6);
        throw null;
    }

    /* renamed from: v0 */
    public x0 g0() {
        return this;
    }
}
