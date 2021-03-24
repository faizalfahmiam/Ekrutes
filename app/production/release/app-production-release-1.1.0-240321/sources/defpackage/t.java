package defpackage;

import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity;
import com.karumi.dexter.R;
import o0.a.a.d.g.a;
import p0.q;
import p0.z.c.i;
import u0.h.b.c;
import u0.l.b.e;

/* renamed from: t  reason: default package */
/* compiled from: java-style lambda group */
public final class t implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public t(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        int i;
        LinearLayout linearLayout;
        int i2 = this.f;
        if (i2 == 0) {
            c.w((a) this.g).e(R.id.action_menuIndustriFragment_to_lamaranTalentFragment);
        } else if (i2 == 1) {
            c.w((a) this.g).e(R.id.action_menuIndustriFragment_to_bookmarkTalentFragment);
        } else if (i2 == 2) {
            c.w((a) this.g).e(R.id.action_menuIndustriFragment_to_profileTalentFragment);
        } else if (i2 == 3) {
            c.w((a) this.g).e(R.id.action_menuIndustriFragment_to_profileTalentFragment);
        } else if (i2 == 4) {
            c.w((a) this.g).e(R.id.action_menuIndustriFragment_to_wawancaraTalentFragment);
        } else if (i2 == 5) {
            e e = ((a) this.g).e();
            if (e != null) {
                MainIndustriActivity mainIndustriActivity = (MainIndustriActivity) e;
                ConstraintLayout constraintLayout = (ConstraintLayout) mainIndustriActivity.y(R.id.cl_menu_talent);
                i.b(constraintLayout, "cl_menu_talent");
                if (constraintLayout.getVisibility() == 0) {
                    TransitionManager.beginDelayedTransition((ConstraintLayout) mainIndustriActivity.y(R.id.cl_menu_talent), new AutoTransition());
                    TransitionManager.beginDelayedTransition((LinearLayout) mainIndustriActivity.y(R.id.ll_transparant), new AutoTransition());
                    linearLayout = (LinearLayout) mainIndustriActivity.y(R.id.ll_transparant);
                    i.b(linearLayout, "ll_transparant");
                    i = 8;
                } else {
                    TransitionManager.beginDelayedTransition((ConstraintLayout) mainIndustriActivity.y(R.id.cl_menu_talent), new AutoTransition());
                    TransitionManager.beginDelayedTransition((LinearLayout) mainIndustriActivity.y(R.id.ll_transparant), new AutoTransition());
                    linearLayout = (LinearLayout) mainIndustriActivity.y(R.id.ll_transparant);
                    i.b(linearLayout, "ll_transparant");
                    i = 0;
                }
                linearLayout.setVisibility(i);
                ConstraintLayout constraintLayout2 = (ConstraintLayout) mainIndustriActivity.y(R.id.cl_menu_talent);
                i.b(constraintLayout2, "cl_menu_talent");
                constraintLayout2.setVisibility(i);
                return;
            }
            throw new q("null cannot be cast to non-null type com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity");
        } else {
            throw null;
        }
    }
}
