package a1;

import b1.h;
import b1.j;
import p0.z.c.i;

public final class f0 extends e0 {
    public final /* synthetic */ j b;
    public final /* synthetic */ y c;

    public f0(j jVar, y yVar) {
        this.b = jVar;
        this.c = yVar;
    }

    @Override // a1.e0
    public long a() {
        return (long) this.b.m();
    }

    @Override // a1.e0
    public y b() {
        return this.c;
    }

    @Override // a1.e0
    public void c(h hVar) {
        if (hVar != null) {
            hVar.E(this.b);
        } else {
            i.f("sink");
            throw null;
        }
    }
}
