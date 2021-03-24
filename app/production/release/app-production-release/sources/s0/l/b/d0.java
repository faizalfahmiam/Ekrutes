package s0.l.b;

import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import s0.e.a;

public final class d0 implements Runnable {
    public final /* synthetic */ Fragment f;
    public final /* synthetic */ Fragment g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ a i;
    public final /* synthetic */ View j;
    public final /* synthetic */ k0 k;
    public final /* synthetic */ Rect l;

    public d0(Fragment fragment, Fragment fragment2, boolean z, a aVar, View view, k0 k0Var, Rect rect) {
        this.f = fragment;
        this.g = fragment2;
        this.h = z;
        this.i = aVar;
        this.j = view;
        this.k = k0Var;
        this.l = rect;
    }

    public void run() {
        f0.c(this.f, this.g, this.h, this.i, false);
        View view = this.j;
        if (view != null) {
            this.k.j(view, this.l);
        }
    }
}
