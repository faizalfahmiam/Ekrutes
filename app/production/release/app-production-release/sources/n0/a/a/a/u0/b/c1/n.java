package n0.a.a.a.u0.b.c1;

import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.l;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.f.d;

public abstract class n extends m implements l {
    public final k h;
    public final m0 i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n(k kVar, h hVar, d dVar, m0 m0Var) {
        super(hVar, dVar);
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
            this.h = kVar;
            this.i = m0Var;
        } else {
            Z(3);
            throw null;
        }
    }

    public static /* synthetic */ void Z(int i2) {
        String str = (i2 == 4 || i2 == 5 || i2 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i2 == 4 || i2 == 5 || i2 == 6) ? 2 : 3)];
        switch (i2) {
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
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i2 == 4) {
            objArr[1] = "getOriginal";
        } else if (i2 == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i2 != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (!(i2 == 4 || i2 == 5 || i2 == 6)) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i2 == 4 || i2 == 5 || i2 == 6) {
            throw new IllegalStateException(format);
        }
        throw new IllegalArgumentException(format);
    }

    @Override // n0.a.a.a.u0.b.l, n0.a.a.a.u0.b.k
    public k c() {
        k kVar = this.h;
        if (kVar != null) {
            return kVar;
        }
        Z(5);
        throw null;
    }

    /* renamed from: g0 */
    public n0.a.a.a.u0.b.n a() {
        return this;
    }

    @Override // n0.a.a.a.u0.b.n
    public m0 v() {
        m0 m0Var = this.i;
        if (m0Var != null) {
            return m0Var;
        }
        Z(6);
        throw null;
    }
}
