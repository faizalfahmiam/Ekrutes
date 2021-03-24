package n0.a.a.a.u0.m;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.p0;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.j.g;
import n0.a.a.a.u0.l.j;

public class n extends b implements v0 {
    public final e c;
    public final List<r0> d;
    public final Collection<d0> e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n(e eVar, List<? extends r0> list, Collection<d0> collection, j jVar) {
        super(jVar);
        if (list == null) {
            n(1);
            throw null;
        } else if (collection == null) {
            n(2);
            throw null;
        } else if (jVar != null) {
            this.c = eVar;
            this.d = Collections.unmodifiableList(new ArrayList(list));
            this.e = Collections.unmodifiableCollection(collection);
        } else {
            n(3);
            throw null;
        }
    }

    public static /* synthetic */ void n(int i) {
        String str = (i == 4 || i == 5 || i == 6 || i == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i == 4 || i == 5 || i == 6 || i == 7) ? 2 : 3)];
        switch (i) {
            case 1:
                objArr[0] = "parameters";
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i == 4) {
            objArr[1] = "getParameters";
        } else if (i == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (!(i == 4 || i == 5 || i == 6 || i == 7)) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i == 4 || i == 5 || i == 6 || i == 7) {
            throw new IllegalStateException(format);
        }
        throw new IllegalArgumentException(format);
    }

    @Override // n0.a.a.a.u0.m.v0
    public boolean b() {
        return true;
    }

    @Override // n0.a.a.a.u0.m.v0
    public List<r0> f() {
        List<r0> list = this.d;
        if (list != null) {
            return list;
        }
        n(4);
        throw null;
    }

    @Override // n0.a.a.a.u0.m.h
    public Collection<d0> h() {
        Collection<d0> collection = this.e;
        if (collection != null) {
            return collection;
        }
        n(6);
        throw null;
    }

    @Override // n0.a.a.a.u0.m.h
    public p0 k() {
        return p0.a.a;
    }

    @Override // n0.a.a.a.u0.m.b
    public e o() {
        e eVar = this.c;
        if (eVar != null) {
            return eVar;
        }
        n(5);
        throw null;
    }

    public String toString() {
        return g.g(this.c).b();
    }
}
