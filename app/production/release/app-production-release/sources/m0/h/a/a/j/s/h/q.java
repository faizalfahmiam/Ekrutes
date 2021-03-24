package m0.h.a.a.j.s.h;

import java.util.concurrent.Executor;
import m0.h.a.a.j.s.i.c;
import m0.h.a.a.j.t.b;
import w0.a.a;

public final class q implements Object<p> {
    public final a<Executor> a;
    public final a<c> b;
    public final a<r> c;
    public final a<b> d;

    public q(a<Executor> aVar, a<c> aVar2, a<r> aVar3, a<b> aVar4) {
        this.a = aVar;
        this.b = aVar2;
        this.c = aVar3;
        this.d = aVar4;
    }

    public Object get() {
        return new p(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }
}
