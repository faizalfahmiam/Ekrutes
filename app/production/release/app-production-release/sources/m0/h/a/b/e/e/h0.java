package m0.h.a.b.e.e;

import android.app.Activity;
import m0.h.a.b.c.b;
import m0.h.a.b.e.e.h;

public final class h0 extends h.a {
    public final /* synthetic */ Activity j;
    public final /* synthetic */ ec k;
    public final /* synthetic */ h.b l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h0(h.b bVar, Activity activity, ec ecVar) {
        super(true);
        this.l = bVar;
        this.j = activity;
        this.k = ecVar;
    }

    @Override // m0.h.a.b.e.e.h.a
    public final void a() {
        h.this.h.onActivitySaveInstanceState(new b(this.j), this.k, this.g);
    }
}
