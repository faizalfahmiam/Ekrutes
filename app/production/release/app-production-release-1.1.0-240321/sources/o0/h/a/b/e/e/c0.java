package o0.h.a.b.e.e;

import android.os.Bundle;
import o0.h.a.b.e.e.h;

public final class c0 extends h.a {
    public final /* synthetic */ Long j;
    public final /* synthetic */ String k;
    public final /* synthetic */ String l;
    public final /* synthetic */ Bundle m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ h p;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c0(h hVar, Long l2, String str, String str2, Bundle bundle, boolean z, boolean z2) {
        super(true);
        this.p = hVar;
        this.j = l2;
        this.k = str;
        this.l = str2;
        this.m = bundle;
        this.n = z;
        this.o = z2;
    }

    @Override // o0.h.a.b.e.e.h.a
    public final void a() {
        Long l2 = this.j;
        this.p.h.logEvent(this.k, this.l, this.m, this.n, this.o, l2 == null ? this.f : l2.longValue());
    }
}
