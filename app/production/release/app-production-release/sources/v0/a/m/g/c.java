package v0.a.m.g;

import java.util.concurrent.ThreadFactory;
import v0.a.g;

public final class c extends g {
    public static final e b = new e("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));
    public final ThreadFactory a = b;

    @Override // v0.a.g
    public g.b a() {
        return new d(this.a);
    }
}
