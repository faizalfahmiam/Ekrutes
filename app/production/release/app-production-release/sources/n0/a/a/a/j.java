package n0.a.a.a;

import n0.a.a.a.v0.b;
import n0.z.c.i;

public final class j {
    public static b<String, Object> a;

    /* JADX DEBUG: Type inference failed for r0v0. Raw type applied. Possible types: n0.a.a.a.v0.b<java.lang.Object, java.lang.Object>, java.lang.Object, n0.a.a.a.v0.b<java.lang.String, java.lang.Object> */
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
