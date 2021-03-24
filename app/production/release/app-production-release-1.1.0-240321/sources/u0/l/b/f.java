package u0.l.b;

import android.view.View;
import androidx.fragment.app.Fragment;
import u0.h.f.a;

public final class f implements a.AbstractC0228a {
    public final /* synthetic */ Fragment a;

    public f(Fragment fragment) {
        this.a = fragment;
    }

    @Override // u0.h.f.a.AbstractC0228a
    public void a() {
        if (this.a.f() != null) {
            View f = this.a.f();
            this.a.k0(null);
            f.clearAnimation();
        }
        this.a.l0(null);
    }
}
