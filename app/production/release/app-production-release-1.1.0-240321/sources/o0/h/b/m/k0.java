package o0.h.b.m;

import java.util.concurrent.ScheduledFuture;
import o0.h.a.b.h.c;
import o0.h.a.b.h.h;

public final /* synthetic */ class k0 implements c {
    public final ScheduledFuture a;

    public k0(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // o0.h.a.b.h.c
    public final void a(h hVar) {
        this.a.cancel(false);
    }
}
