package n0.a.a.a.u0.b.c1;

import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.f.d;

public abstract class j extends b {
    public final k j;
    public final m0 k;
    public final boolean l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(n0.a.a.a.u0.l.j jVar, k kVar, d dVar, m0 m0Var, boolean z) {
        super(jVar, dVar);
        if (jVar == null) {
            g0(0);
            throw null;
        } else if (kVar == null) {
            g0(1);
            throw null;
        } else if (dVar == null) {
            g0(2);
            throw null;
        } else if (m0Var != null) {
            this.j = kVar;
            this.k = m0Var;
            this.l = z;
        } else {
            g0(3);
            throw null;
        }
    }

    public static /* synthetic */ void g0(int i) {
        String str = (i == 4 || i == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i == 4 || i == 5) ? 2 : 3)];
        if (i == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i == 2) {
            objArr[0] = "name";
        } else if (i == 3) {
            objArr[0] = "source";
        } else if (i == 4 || i == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (!(i == 4 || i == 5)) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i == 4 || i == 5) {
            throw new IllegalStateException(format);
        }
        throw new IllegalArgumentException(format);
    }

    @Override // n0.a.a.a.u0.b.u
    public boolean H() {
        return this.l;
    }

    @Override // n0.a.a.a.u0.b.l, n0.a.a.a.u0.b.e, n0.a.a.a.u0.b.k
    public k c() {
        k kVar = this.j;
        if (kVar != null) {
            return kVar;
        }
        g0(4);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.n
    public m0 v() {
        m0 m0Var = this.k;
        if (m0Var != null) {
            return m0Var;
        }
        g0(5);
        throw null;
    }
}
