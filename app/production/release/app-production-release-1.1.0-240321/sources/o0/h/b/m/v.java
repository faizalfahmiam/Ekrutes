package o0.h.b.m;

import android.util.Pair;
import o0.h.a.b.h.a;
import o0.h.a.b.h.h;

public final /* synthetic */ class v implements a {
    public final w a;
    public final Pair b;

    public v(w wVar, Pair pair) {
        this.a = wVar;
        this.b = pair;
    }

    @Override // o0.h.a.b.h.a
    public final Object a(h hVar) {
        w wVar = this.a;
        Pair pair = this.b;
        synchronized (wVar) {
            wVar.b.remove(pair);
        }
        return hVar;
    }
}
