package p0.a.a.a.u0.b;

import p0.z.c.i;

public final class t extends IllegalStateException {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public t(String str) {
        super(str);
        if (str != null) {
        } else {
            i.f("message");
            throw null;
        }
    }
}
