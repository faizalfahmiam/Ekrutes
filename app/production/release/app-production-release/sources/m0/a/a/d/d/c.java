package m0.a.a.d.d;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.LinearLayout;
import com.csdev.ekrutes.industriui.detailwawancara.DetailWawancaraActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import m0.a.a.e.i.f;
import n0.z.c.i;

public final class c extends BottomSheetBehavior.d {
    public final /* synthetic */ DetailWawancaraActivity a;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public c(DetailWawancaraActivity detailWawancaraActivity) {
        this.a = detailWawancaraActivity;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
    public void a(View view, float f) {
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
    @SuppressLint({"SwitchIntDef"})
    public void b(View view, int i) {
        if (i == 4) {
            BottomSheetBehavior<?> bottomSheetBehavior = this.a.y;
            if (bottomSheetBehavior != null) {
                f.b(bottomSheetBehavior);
                LinearLayout linearLayout = (LinearLayout) this.a.y(2131362247);
                i.b(linearLayout, "ll_transparant");
                linearLayout.setVisibility(8);
                return;
            }
            i.g("bottomSheetRescheduleBehavior");
            throw null;
        }
    }
}
