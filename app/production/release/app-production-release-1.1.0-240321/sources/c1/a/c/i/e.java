package c1.a.c.i;

import p0.z.c.i;

public final class e extends Exception {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(String str) {
        super(str);
        if (str != null) {
        } else {
            i.f("msg");
            throw null;
        }
    }
}
