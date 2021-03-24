package o0.a.a.c.b;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.csdev.ekrutes.generalui.onboarding.OnBoardingActivity;
import com.karumi.dexter.R;
import p0.z.c.i;

public final class e implements ViewPager.h {
    public final /* synthetic */ OnBoardingActivity a;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public e(OnBoardingActivity onBoardingActivity) {
        this.a = onBoardingActivity;
    }

    @Override // androidx.viewpager.widget.ViewPager.h
    public void a(int i, float f, int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.h
    public void b(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.h
    public void c(int i) {
        ConstraintLayout constraintLayout;
        if (i == 0) {
            ConstraintLayout constraintLayout2 = (ConstraintLayout) this.a.y(R.id.academy);
            i.b(constraintLayout2, "academy");
            constraintLayout2.setVisibility(8);
            ConstraintLayout constraintLayout3 = (ConstraintLayout) this.a.y(R.id.company);
            i.b(constraintLayout3, "company");
            constraintLayout3.setVisibility(0);
        } else if (i == 1) {
            ConstraintLayout constraintLayout4 = (ConstraintLayout) this.a.y(R.id.company);
            i.b(constraintLayout4, "company");
            constraintLayout4.setVisibility(8);
            ConstraintLayout constraintLayout5 = (ConstraintLayout) this.a.y(R.id.employee);
            i.b(constraintLayout5, "employee");
            constraintLayout5.setVisibility(0);
            constraintLayout = (ConstraintLayout) this.a.y(R.id.academy);
            i.b(constraintLayout, "academy");
            constraintLayout.setVisibility(8);
        } else {
            ConstraintLayout constraintLayout6 = (ConstraintLayout) this.a.y(R.id.academy);
            i.b(constraintLayout6, "academy");
            constraintLayout6.setVisibility(0);
            ConstraintLayout constraintLayout7 = (ConstraintLayout) this.a.y(R.id.company);
            i.b(constraintLayout7, "company");
            constraintLayout7.setVisibility(8);
        }
        constraintLayout = (ConstraintLayout) this.a.y(R.id.employee);
        i.b(constraintLayout, "employee");
        constraintLayout.setVisibility(8);
    }
}
