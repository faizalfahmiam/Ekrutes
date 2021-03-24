package n0.a.a.a.u0.b.c1;

import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.j.s.g;
import n0.a.a.a.u0.l.h;
import n0.a.a.a.u0.m.d0;

public abstract class q0 extends p0 {
    public final boolean k;
    public h<g<?>> l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public q0(k kVar, n0.a.a.a.u0.b.a1.h hVar, d dVar, d0 d0Var, boolean z, m0 m0Var) {
        super(kVar, hVar, dVar, null, m0Var);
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
            this.k = z;
        } else {
            Z(3);
            throw null;
        }
    }

    public static /* synthetic */ void Z(int i) {
        Object[] objArr = new Object[3];
        if (i == 1) {
            objArr[0] = "annotations";
        } else if (i == 2) {
            objArr[0] = "name";
        } else if (i == 3) {
            objArr[0] = "source";
        } else if (i != 4) {
            objArr[0] = "containingDeclaration";
        } else {
            objArr[0] = "compileTimeInitializer";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl";
        if (i != 4) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "setCompileTimeInitializer";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // n0.a.a.a.u0.b.x0
    public g<?> G0() {
        h<g<?>> hVar = this.l;
        if (hVar != null) {
            return (g) hVar.invoke();
        }
        return null;
    }

    public void J0(h<g<?>> hVar) {
        if (hVar != null) {
            this.l = hVar;
        } else {
            Z(4);
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.b.x0
    public boolean O() {
        return this.k;
    }
}
