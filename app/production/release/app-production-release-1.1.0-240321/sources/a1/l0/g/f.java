package a1.l0.g;

import p0.z.c.i;

public final class f {
    public static final boolean a(String str) {
        if (str != null) {
            return !i.a(str, "GET") && !i.a(str, "HEAD");
        }
        i.f("method");
        throw null;
    }
}
