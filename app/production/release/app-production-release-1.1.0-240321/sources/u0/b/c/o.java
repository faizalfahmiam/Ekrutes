package u0.b.c;

import android.view.View;
import java.util.concurrent.atomic.AtomicInteger;
import u0.h.j.l;
import u0.h.j.s;

public class o extends s {
    public final /* synthetic */ k a;

    public o(k kVar) {
        this.a = kVar;
    }

    @Override // u0.h.j.r
    public void b(View view) {
        this.a.t.setAlpha(1.0f);
        this.a.w.d(null);
        this.a.w = null;
    }

    @Override // u0.h.j.s, u0.h.j.r
    public void c(View view) {
        this.a.t.setVisibility(0);
        this.a.t.sendAccessibilityEvent(32);
        if (this.a.t.getParent() instanceof View) {
            AtomicInteger atomicInteger = l.a;
            ((View) this.a.t.getParent()).requestApplyInsets();
        }
    }
}
