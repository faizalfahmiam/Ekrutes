package m0.h.a.b.e.e;

import android.app.Activity;
import m0.h.a.b.c.b;
import m0.h.a.b.e.e.h;

public final class n extends h.a {
    public final /* synthetic */ Activity j;
    public final /* synthetic */ String k;
    public final /* synthetic */ String l;
    public final /* synthetic */ h m;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n(h hVar, Activity activity, String str, String str2) {
        super(true);
        this.m = hVar;
        this.j = activity;
        this.k = str;
        this.l = str2;
    }

    @Override // m0.h.a.b.e.e.h.a
    public final void a() {
        this.m.h.setCurrentScreen(new b(this.j), this.k, this.l, this.f);
    }
}
