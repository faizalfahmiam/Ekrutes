package m0.h.a.b.e.e;

import android.util.Log;
import android.util.Pair;
import m0.h.a.b.e.e.h;
import m0.h.a.b.f.b.d6;

public final class a0 extends h.a {
    public final /* synthetic */ d6 j;
    public final /* synthetic */ h k;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a0(h hVar, d6 d6Var) {
        super(true);
        this.k = hVar;
        this.j = d6Var;
    }

    @Override // m0.h.a.b.e.e.h.a
    public final void a() {
        for (int i = 0; i < this.k.e.size(); i++) {
            if (this.j.equals(this.k.e.get(i).first)) {
                Log.w(this.k.a, "OnEventListener already registered.");
                return;
            }
        }
        h.c cVar = new h.c(this.j);
        this.k.e.add(new Pair<>(this.j, cVar));
        this.k.h.registerOnMeasurementEventListener(cVar);
    }
}
