package defpackage;

import n0.z.b.l;
import n0.z.c.j;

/* renamed from: o0  reason: default package */
/* compiled from: kotlin-style lambda group */
public final class o0 extends j implements l {
    public static final o0 h = new o0(0);
    public static final o0 i = new o0(1);
    public final /* synthetic */ int g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o0(int i2) {
        super(1);
        this.g = i2;
    }

    @Override // n0.z.b.l
    public final Object i(Object obj) {
        int i2 = this.g;
        if (i2 == 0) {
            Throwable th = (Throwable) obj;
            return null;
        } else if (i2 == 1) {
            Throwable th2 = (Throwable) obj;
            return null;
        } else {
            throw null;
        }
    }
}
