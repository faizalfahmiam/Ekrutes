package p0.a.a.a.u0.b.c1;

import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.j.w.o.d;

public class i0 extends d {
    public final k i;
    public final d j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i0(k kVar, d dVar, h hVar) {
        super(hVar);
        if (kVar == null) {
            Z(0);
            throw null;
        } else if (hVar != null) {
            this.i = kVar;
            this.j = dVar;
        } else {
            Z(2);
            throw null;
        }
    }

    public static /* synthetic */ void Z(int i2) {
        String str = (i2 == 3 || i2 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i2 == 3 || i2 == 4) ? 2 : 3)];
        if (i2 == 1) {
            objArr[0] = "value";
        } else if (i2 == 2) {
            objArr[0] = "annotations";
        } else if (i2 == 3 || i2 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else if (i2 != 5) {
            objArr[0] = "containingDeclaration";
        } else {
            objArr[0] = "newOwner";
        }
        if (i2 == 3) {
            objArr[1] = "getValue";
        } else if (i2 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        if (!(i2 == 3 || i2 == 4)) {
            if (i2 != 5) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "copy";
            }
        }
        String format = String.format(str, objArr);
        if (i2 == 3 || i2 == 4) {
            throw new IllegalStateException(format);
        }
        throw new IllegalArgumentException(format);
    }

    @Override // p0.a.a.a.u0.b.v0, p0.a.a.a.u0.b.k, p0.a.a.a.u0.b.l
    public k c() {
        k kVar = this.i;
        if (kVar != null) {
            return kVar;
        }
        Z(4);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.i0
    public d getValue() {
        d dVar = this.j;
        if (dVar != null) {
            return dVar;
        }
        Z(3);
        throw null;
    }
}
