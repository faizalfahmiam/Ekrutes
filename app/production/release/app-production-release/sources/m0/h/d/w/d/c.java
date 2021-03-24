package m0.h.d.w.d;

import m0.h.d.j;
import m0.h.d.p;
import m0.h.d.s.b;

public final class c {
    public final b a;
    public final p b;
    public final p c;
    public final p d;
    public final p e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;

    public c(b bVar, p pVar, p pVar2, p pVar3, p pVar4) {
        boolean z = false;
        boolean z2 = pVar == null || pVar2 == null;
        z = (pVar3 == null || pVar4 == null) ? true : z;
        if (!z2 || !z) {
            if (z2) {
                pVar = new p(0.0f, pVar3.b);
                pVar2 = new p(0.0f, pVar4.b);
            } else if (z) {
                int i2 = bVar.f;
                pVar3 = new p((float) (i2 - 1), pVar.b);
                pVar4 = new p((float) (i2 - 1), pVar2.b);
            }
            this.a = bVar;
            this.b = pVar;
            this.c = pVar2;
            this.d = pVar3;
            this.e = pVar4;
            this.f = (int) Math.min(pVar.a, pVar2.a);
            this.g = (int) Math.max(pVar3.a, pVar4.a);
            this.h = (int) Math.min(pVar.b, pVar3.b);
            this.i = (int) Math.max(pVar2.b, pVar4.b);
            return;
        }
        throw j.h;
    }

    public c(c cVar) {
        this.a = cVar.a;
        this.b = cVar.b;
        this.c = cVar.c;
        this.d = cVar.d;
        this.e = cVar.e;
        this.f = cVar.f;
        this.g = cVar.g;
        this.h = cVar.h;
        this.i = cVar.i;
    }
}
