package m0.h.a.a.j.s;

import java.util.concurrent.Executor;
import m0.h.a.a.j.q.e;
import m0.h.a.a.j.s.h.r;
import m0.h.a.a.j.s.i.c;
import m0.h.a.a.j.t.b;
import w0.a.a;

public final class d implements Object<c> {
    public final a<Executor> a;
    public final a<e> b;
    public final a<r> c;
    public final a<c> d;
    public final a<b> e;

    public d(a<Executor> aVar, a<e> aVar2, a<r> aVar3, a<c> aVar4, a<b> aVar5) {
        this.a = aVar;
        this.b = aVar2;
        this.c = aVar3;
        this.d = aVar4;
        this.e = aVar5;
    }

    public Object get() {
        return new c(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e.get());
    }
}
