package m0.h.a.c.d;

import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
import s0.h.j.v.d;

public class e implements d {
    public final /* synthetic */ AppBarLayout a;
    public final /* synthetic */ boolean b;

    public e(AppBarLayout.BaseBehavior baseBehavior, AppBarLayout appBarLayout, boolean z) {
        this.a = appBarLayout;
        this.b = z;
    }

    @Override // s0.h.j.v.d
    public boolean a(View view, d.a aVar) {
        this.a.setExpanded(this.b);
        return true;
    }
}
