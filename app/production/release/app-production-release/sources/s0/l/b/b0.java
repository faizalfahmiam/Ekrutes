package s0.l.b;

import androidx.fragment.app.Fragment;
import s0.h.f.a;
import s0.l.b.f0;
import s0.l.b.q;

public final class b0 implements Runnable {
    public final /* synthetic */ f0.a f;
    public final /* synthetic */ Fragment g;
    public final /* synthetic */ a h;

    public b0(f0.a aVar, Fragment fragment, a aVar2) {
        this.f = aVar;
        this.g = fragment;
        this.h = aVar2;
    }

    public void run() {
        ((q.b) this.f).a(this.g, this.h);
    }
}
