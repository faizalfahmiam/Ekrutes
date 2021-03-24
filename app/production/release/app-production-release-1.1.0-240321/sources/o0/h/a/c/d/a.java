package o0.h.a.c.d;

import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import u0.h.j.j;
import u0.h.j.l;
import u0.h.j.u;

public class a implements j {
    public final /* synthetic */ AppBarLayout a;

    public a(AppBarLayout appBarLayout) {
        this.a = appBarLayout;
    }

    @Override // u0.h.j.j
    public u a(View view, u uVar) {
        AppBarLayout appBarLayout = this.a;
        Objects.requireNonNull(appBarLayout);
        AtomicInteger atomicInteger = l.a;
        u uVar2 = appBarLayout.getFitsSystemWindows() ? uVar : null;
        if (!Objects.equals(appBarLayout.l, uVar2)) {
            appBarLayout.l = uVar2;
            appBarLayout.f();
            appBarLayout.requestLayout();
        }
        return uVar;
    }
}
