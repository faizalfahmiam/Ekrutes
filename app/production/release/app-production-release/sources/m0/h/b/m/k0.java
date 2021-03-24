package m0.h.b.m;

import java.util.concurrent.ScheduledFuture;
import m0.h.a.b.h.c;
import m0.h.a.b.h.h;

public final /* synthetic */ class k0 implements c {
    public final ScheduledFuture a;

    public k0(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // m0.h.a.b.h.c
    public final void a(h hVar) {
        this.a.cancel(false);
    }
}
