package o0.a.a.d.r;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.karumi.dexter.R;
import o0.a.a.e.i.f;
import p0.z.c.i;

public final class c extends BottomSheetBehavior.d {
    public final /* synthetic */ b a;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public c(b bVar) {
        this.a = bVar;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
    public void a(View view, float f) {
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
    @SuppressLint({"SwitchIntDef"})
    public void b(View view, int i) {
        if (i == 4) {
            LinearLayout linearLayout = (LinearLayout) this.a.v0(R.id.ll_transparant);
            i.b(linearLayout, "ll_transparant");
            linearLayout.setVisibility(8);
            f.b(b.w0(this.a));
        }
    }
}
