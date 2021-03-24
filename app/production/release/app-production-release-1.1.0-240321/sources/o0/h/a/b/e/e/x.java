package o0.h.a.b.e.e;

import o0.h.a.b.c.b;
import o0.h.a.b.e.e.h;

public final class x extends h.a {
    public final /* synthetic */ String j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ h l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public x(h hVar, String str, Object obj) {
        super(false);
        this.l = hVar;
        this.j = str;
        this.k = obj;
    }

    @Override // o0.h.a.b.e.e.h.a
    public final void a() {
        this.l.h.logHealthData(5, this.j, new b(this.k), new b(null), new b(null));
    }
}
