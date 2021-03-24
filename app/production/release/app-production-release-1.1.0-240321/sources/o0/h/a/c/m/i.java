package o0.h.a.c.m;

import android.view.View;
import com.karumi.dexter.R;
import u0.h.j.a;
import u0.h.j.v.b;

public class i extends a {
    public final /* synthetic */ g d;

    public i(g gVar) {
        this.d = gVar;
    }

    @Override // u0.h.j.a
    public void d(View view, b bVar) {
        g gVar;
        int i;
        this.a.onInitializeAccessibilityNodeInfo(view, bVar.a);
        if (this.d.i0.getVisibility() == 0) {
            gVar = this.d;
            i = R.string.mtrl_picker_toggle_to_year_selection;
        } else {
            gVar = this.d;
            i = R.string.mtrl_picker_toggle_to_day_selection;
        }
        bVar.k(gVar.w(i));
    }
}
