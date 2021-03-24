package s0.b.c;

import android.view.View;
import s0.h.j.l;
import s0.h.j.q;
import s0.h.j.s;

public class n implements Runnable {
    public final /* synthetic */ k f;

    public class a extends s {
        public a() {
        }

        @Override // s0.h.j.r
        public void b(View view) {
            n.this.f.t.setAlpha(1.0f);
            n.this.f.w.d(null);
            n.this.f.w = null;
        }

        @Override // s0.h.j.r, s0.h.j.s
        public void c(View view) {
            n.this.f.t.setVisibility(0);
        }
    }

    public n(k kVar) {
        this.f = kVar;
    }

    public void run() {
        k kVar = this.f;
        kVar.u.showAtLocation(kVar.t, 55, 0, 0);
        this.f.J();
        if (this.f.W()) {
            this.f.t.setAlpha(0.0f);
            k kVar2 = this.f;
            q a2 = l.a(kVar2.t);
            a2.a(1.0f);
            kVar2.w = a2;
            q qVar = this.f.w;
            a aVar = new a();
            View view = qVar.a.get();
            if (view != null) {
                qVar.e(view, aVar);
                return;
            }
            return;
        }
        this.f.t.setAlpha(1.0f);
        this.f.t.setVisibility(0);
    }
}
