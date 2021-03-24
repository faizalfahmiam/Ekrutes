package p0.a.a.a;

import p0.a.a.a.v0.b;
import p0.z.c.i;

public final class j {
    public static b<String, Object> a;

    /* JADX DEBUG: Type inference failed for r0v0. Raw type applied. Possible types: p0.a.a.a.v0.b<java.lang.Object, java.lang.Object>, java.lang.Object, p0.a.a.a.v0.b<java.lang.String, java.lang.Object> */
    static {
        b bVar = b.c;
        if (bVar != null) {
            i.b(bVar, "HashPMap.empty<String, Any>()");
            a = bVar;
            return;
        }
        throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/pcollections/HashPMap", "empty"));
    }
}
