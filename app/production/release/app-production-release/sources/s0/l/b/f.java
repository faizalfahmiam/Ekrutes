package s0.l.b;

import android.view.View;
import androidx.fragment.app.Fragment;
import s0.h.f.a;

public final class f implements a.AbstractC0214a {
    public final /* synthetic */ Fragment a;

    public f(Fragment fragment) {
        this.a = fragment;
    }

    @Override // s0.h.f.a.AbstractC0214a
    public void a() {
        if (this.a.f() != null) {
            View f = this.a.f();
            this.a.k0(null);
            f.clearAnimation();
        }
        this.a.l0(null);
    }
}
