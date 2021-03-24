package p0.a.a.a;

import p0.a.a.a.w;
import p0.z.b.a;
import p0.z.c.j;

public final class x extends j implements a<w.a<? extends R>> {
    public final /* synthetic */ w g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public x(w wVar) {
        super(0);
        this.g = wVar;
    }

    @Override // p0.z.b.a
    public Object invoke() {
        return new w.a(this.g);
    }
}
