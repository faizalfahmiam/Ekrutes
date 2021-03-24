package o0.h.b;

import android.content.Context;
import o0.h.b.k.c;
import o0.h.b.n.a;

public final /* synthetic */ class b implements a {
    public final c a;
    public final Context b;

    public b(c cVar, Context context) {
        this.a = cVar;
        this.b = context;
    }

    @Override // o0.h.b.n.a
    public Object get() {
        c cVar = this.a;
        Context context = this.b;
        Object obj = c.i;
        return new o0.h.b.p.a(context, cVar.c(), (c) cVar.d.a(c.class));
    }
}
