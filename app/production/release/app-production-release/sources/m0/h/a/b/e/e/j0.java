package m0.h.a.b.e.e;

import android.app.Activity;
import m0.h.a.b.c.b;
import m0.h.a.b.e.e.h;

public final class j0 extends h.a {
    public final /* synthetic */ Activity j;
    public final /* synthetic */ h.b k;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j0(h.b bVar, Activity activity) {
        super(true);
        this.k = bVar;
        this.j = activity;
    }

    @Override // m0.h.a.b.e.e.h.a
    public final void a() {
        h.this.h.onActivityDestroyed(new b(this.j), this.g);
    }
}
