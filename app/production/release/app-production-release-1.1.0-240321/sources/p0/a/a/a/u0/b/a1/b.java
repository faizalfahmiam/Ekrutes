package p0.a.a.a.u0.b.a1;

public class b implements a {
    public final h f;

    public b(h hVar) {
        if (hVar != null) {
            this.f = hVar;
        } else {
            Z(0);
            throw null;
        }
    }

    public static /* synthetic */ void Z(int i) {
        String str = i != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i != 1 ? 3 : 2)];
        if (i != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i != 1) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i != 1) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // p0.a.a.a.u0.b.a1.a
    public h r() {
        h hVar = this.f;
        if (hVar != null) {
            return hVar;
        }
        Z(1);
        throw null;
    }
}
