package o0.h.a.b.e.e;

import android.app.Activity;
import android.os.Bundle;
import o0.h.a.b.c.b;
import o0.h.a.b.e.e.h;

public final class e0 extends h.a {
    public final /* synthetic */ Activity j;
    public final /* synthetic */ Bundle k;
    public final /* synthetic */ h.b l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e0(h.b bVar, Activity activity, Bundle bundle) {
        super(true);
        this.l = bVar;
        this.j = activity;
        this.k = bundle;
    }

    @Override // o0.h.a.b.e.e.h.a
    public final void a() {
        h.this.h.onActivityCreated(new b(this.j), this.k, this.g);
    }
}
