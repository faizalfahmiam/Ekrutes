package s0.b.h;

import android.annotation.SuppressLint;
import android.view.View;
import s0.b.g.i.p;
import s0.b.h.v;

public class u extends f0 {
    public final /* synthetic */ v.d o;
    public final /* synthetic */ v p;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public u(v vVar, View view, v.d dVar) {
        super(view);
        this.p = vVar;
        this.o = dVar;
    }

    @Override // s0.b.h.f0
    public p b() {
        return this.o;
    }

    @Override // s0.b.h.f0
    @SuppressLint({"SyntheticAccessor"})
    public boolean c() {
        if (this.p.getInternalPopup().c()) {
            return true;
        }
        this.p.b();
        return true;
    }
}
