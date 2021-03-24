package o0.h.a.a.j.s;

import android.content.Context;
import o0.h.a.a.j.s.h.d;
import o0.h.a.a.j.s.h.f;
import o0.h.a.a.j.s.h.r;
import o0.h.a.a.j.s.i.c;
import y0.a.a;

public final class g implements Object<r> {
    public final a<Context> a;
    public final a<c> b;
    public final a<f> c;
    public final a<o0.h.a.a.j.u.a> d;

    public g(a<Context> aVar, a<c> aVar2, a<f> aVar3, a<o0.h.a.a.j.u.a> aVar4) {
        this.a = aVar;
        this.b = aVar2;
        this.c = aVar3;
        this.d = aVar4;
    }

    public Object get() {
        this.d.get();
        return new d(this.a.get(), this.b.get(), this.c.get());
    }
}
