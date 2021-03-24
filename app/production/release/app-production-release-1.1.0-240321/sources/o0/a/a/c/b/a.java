package o0.a.a.c.b;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.LinearLayout;
import com.csdev.ekrutes.generalui.onboarding.OnBoardingActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.karumi.dexter.R;
import o0.a.a.e.i.f;
import p0.z.c.i;

public final class a extends BottomSheetBehavior.d {
    public final /* synthetic */ OnBoardingActivity a;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public a(OnBoardingActivity onBoardingActivity) {
        this.a = onBoardingActivity;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
    public void a(View view, float f) {
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
    @SuppressLint({"SwitchIntDef"})
    public void b(View view, int i) {
        if (i == 4) {
            f.b(this.a.B());
            LinearLayout linearLayout = (LinearLayout) this.a.y(R.id.ll_transparant);
            i.b(linearLayout, "ll_transparant");
            linearLayout.setVisibility(8);
        }
    }
}
