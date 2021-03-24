package p0.a.a.a.u0.b.c1;

import com.karumi.dexter.BuildConfig;
import java.util.Objects;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.b.p0;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.l.j;
import p0.a.a.a.u0.m.j1;

public abstract class c extends g {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(j jVar, k kVar, d dVar, j1 j1Var, boolean z, int i, m0 m0Var, p0 p0Var) {
        super(jVar, kVar, h.a.a, dVar, j1Var, z, i, m0Var, p0Var);
        if (jVar == null) {
            Z(0);
            throw null;
        } else if (kVar == null) {
            Z(1);
            throw null;
        } else if (dVar == null) {
            Z(2);
            throw null;
        } else if (p0Var != null) {
            Objects.requireNonNull(h.c);
        } else {
            Z(5);
            throw null;
        }
    }

    public static /* synthetic */ void Z(int i) {
        Object[] objArr = new Object[3];
        if (i == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i == 2) {
            objArr[0] = "name";
        } else if (i == 3) {
            objArr[0] = "variance";
        } else if (i == 4) {
            objArr[0] = "source";
        } else if (i != 5) {
            objArr[0] = "storageManager";
        } else {
            objArr[0] = "supertypeLoopChecker";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // p0.a.a.a.u0.b.c1.m
    public String toString() {
        Object[] objArr = new Object[3];
        boolean z = this.k;
        String str = BuildConfig.FLAVOR;
        objArr[0] = z ? "reified " : str;
        if (l0() != j1.INVARIANT) {
            str = l0() + " ";
        }
        objArr[1] = str;
        objArr[2] = d();
        return String.format("%s%s%s", objArr);
    }
}
