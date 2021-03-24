package n0.a.a.a.u0.b.a1;

import java.util.Map;
import m0.k.a.a;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.i.c;
import n0.a.a.a.u0.j.s.g;
import n0.a.a.a.u0.m.d0;

public class d implements c {
    public final d0 a;
    public final Map<n0.a.a.a.u0.f.d, g<?>> b;
    public final m0 c;

    public d(d0 d0Var, Map<n0.a.a.a.u0.f.d, g<?>> map, m0 m0Var) {
        if (d0Var == null) {
            c(0);
            throw null;
        } else if (map == null) {
            c(1);
            throw null;
        } else if (m0Var != null) {
            this.a = d0Var;
            this.b = map;
            this.c = m0Var;
        } else {
            c(2);
            throw null;
        }
    }

    public static /* synthetic */ void c(int i) {
        String str = (i == 3 || i == 4 || i == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i == 3 || i == 4 || i == 5) ? 2 : 3)];
        if (i == 1) {
            objArr[0] = "valueArguments";
        } else if (i == 2) {
            objArr[0] = "source";
        } else if (i == 3 || i == 4 || i == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i == 3) {
            objArr[1] = "getType";
        } else if (i == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (!(i == 3 || i == 4 || i == 5)) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i == 3 || i == 4 || i == 5) {
            throw new IllegalStateException(format);
        }
        throw new IllegalArgumentException(format);
    }

    @Override // n0.a.a.a.u0.b.a1.c
    public Map<n0.a.a.a.u0.f.d, g<?>> a() {
        Map<n0.a.a.a.u0.f.d, g<?>> map = this.b;
        if (map != null) {
            return map;
        }
        c(4);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.a1.c
    public d0 b() {
        d0 d0Var = this.a;
        if (d0Var != null) {
            return d0Var;
        }
        c(3);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.a1.c
    public b f() {
        return a.G0(this);
    }

    public String toString() {
        return c.a.r(this, null);
    }

    @Override // n0.a.a.a.u0.b.a1.c
    public m0 v() {
        m0 m0Var = this.c;
        if (m0Var != null) {
            return m0Var;
        }
        c(5);
        throw null;
    }
}
