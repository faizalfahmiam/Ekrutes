package y0;

import n0.z.c.i;
import z0.h;
import z0.j;

public final class f0 extends e0 {
    public final /* synthetic */ j b;
    public final /* synthetic */ y c;

    public f0(j jVar, y yVar) {
        this.b = jVar;
        this.c = yVar;
    }

    @Override // y0.e0
    public long a() {
        return (long) this.b.m();
    }

    @Override // y0.e0
    public y b() {
        return this.c;
    }

    @Override // y0.e0
    public void c(h hVar) {
        if (hVar != null) {
            hVar.E(this.b);
        } else {
            i.f("sink");
            throw null;
        }
    }
}
