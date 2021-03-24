package m0.h.a.b.e.e;

import m0.h.a.b.c.b;
import m0.h.a.b.e.e.h;

public final class b0 extends h.a {
    public final /* synthetic */ String j;
    public final /* synthetic */ String k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ h n;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b0(h hVar, String str, String str2, Object obj, boolean z) {
        super(true);
        this.n = hVar;
        this.j = str;
        this.k = str2;
        this.l = obj;
        this.m = z;
    }

    @Override // m0.h.a.b.e.e.h.a
    public final void a() {
        this.n.h.setUserProperty(this.j, this.k, new b(this.l), this.m, this.f);
    }
}
