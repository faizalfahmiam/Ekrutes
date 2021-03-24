package p0.a.a.a.u0.b.c1;

import java.util.Objects;
import o0.b.a.a.a;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.j.w.o.c;
import p0.a.a.a.u0.j.w.o.d;

public class t extends d {
    public final e i;
    public final c j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public t(e eVar) {
        super(h.a.a);
        if (eVar != null) {
            Objects.requireNonNull(h.c);
            this.i = eVar;
            this.j = new c(eVar, null);
            return;
        }
        Z(0);
        throw null;
    }

    public static /* synthetic */ void Z(int i2) {
        String str = (i2 == 1 || i2 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i2 == 1 || i2 == 2) ? 2 : 3)];
        if (i2 == 1 || i2 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else if (i2 != 3) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "newOwner";
        }
        if (i2 == 1) {
            objArr[1] = "getValue";
        } else if (i2 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        if (!(i2 == 1 || i2 == 2)) {
            if (i2 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "copy";
            }
        }
        String format = String.format(str, objArr);
        if (i2 == 1 || i2 == 2) {
            throw new IllegalStateException(format);
        }
        throw new IllegalArgumentException(format);
    }

    @Override // p0.a.a.a.u0.b.v0, p0.a.a.a.u0.b.k, p0.a.a.a.u0.b.l
    public k c() {
        e eVar = this.i;
        if (eVar != null) {
            return eVar;
        }
        Z(2);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.i0
    public d getValue() {
        c cVar = this.j;
        if (cVar != null) {
            return cVar;
        }
        Z(1);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.c1.m
    public String toString() {
        StringBuilder s = a.s("class ");
        s.append(this.i.d());
        s.append("::this");
        return s.toString();
    }
}
