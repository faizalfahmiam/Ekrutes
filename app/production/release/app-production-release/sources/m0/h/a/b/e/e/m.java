package m0.h.a.b.e.e;

import android.os.Bundle;
import m0.h.a.b.e.e.h;

public final class m extends h.a {
    public final /* synthetic */ String j;
    public final /* synthetic */ String k;
    public final /* synthetic */ Bundle l;
    public final /* synthetic */ h m;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m(h hVar, String str, String str2, Bundle bundle) {
        super(true);
        this.m = hVar;
        this.j = str;
        this.k = str2;
        this.l = bundle;
    }

    @Override // m0.h.a.b.e.e.h.a
    public final void a() {
        this.m.h.clearConditionalUserProperty(this.j, this.k, this.l);
    }
}
