package n0.a.a.a.u0.a;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.f.d;

public enum i {
    BOOLEAN("Boolean"),
    CHAR("Char"),
    BYTE("Byte"),
    SHORT("Short"),
    INT("Int"),
    FLOAT("Float"),
    LONG("Long"),
    DOUBLE("Double");
    
    public static final Set<i> r;
    public final d f;
    public final d g;
    public b h = null;
    public b i = null;

    /* access modifiers changed from: public */
    static {
        i iVar;
        i iVar2;
        i iVar3;
        i iVar4;
        i iVar5;
        i iVar6;
        i iVar7;
        r = Collections.unmodifiableSet(EnumSet.of(iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7));
    }

    /* access modifiers changed from: public */
    i(String str) {
        this.f = d.n(str);
        this.g = d.n(str + "Array");
    }

    public static /* synthetic */ void f(int i2) {
        Object[] objArr = new Object[2];
        objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType";
        if (i2 == 1 || i2 == 2) {
            objArr[1] = "getTypeFqName";
        } else if (i2 == 3) {
            objArr[1] = "getArrayTypeName";
        } else if (i2 == 4 || i2 == 5) {
            objArr[1] = "getArrayTypeFqName";
        } else {
            objArr[1] = "getTypeName";
        }
        throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", objArr));
    }

    public d j() {
        d dVar = this.g;
        if (dVar != null) {
            return dVar;
        }
        f(3);
        throw null;
    }

    public d l() {
        d dVar = this.f;
        if (dVar != null) {
            return dVar;
        }
        f(0);
        throw null;
    }
}
