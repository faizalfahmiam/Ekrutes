package m0.h.a.c.d;

import android.animation.ValueAnimator;
import com.google.android.material.appbar.AppBarLayout;
import m0.h.a.c.w.g;

public class b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ g a;

    public b(AppBarLayout appBarLayout, g gVar) {
        this.a = gVar;
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.a.o(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
