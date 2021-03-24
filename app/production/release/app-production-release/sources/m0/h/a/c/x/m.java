package m0.h.a.c.x;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import java.util.Objects;
import m0.h.a.c.c.a;

public class m implements Runnable {
    public final /* synthetic */ BaseTransientBottomBar f;

    public m(BaseTransientBottomBar baseTransientBottomBar) {
        this.f = baseTransientBottomBar;
    }

    public void run() {
        BaseTransientBottomBar.j jVar = this.f.c;
        if (jVar != null) {
            jVar.setVisibility(0);
            if (this.f.c.getAnimationMode() == 1) {
                BaseTransientBottomBar baseTransientBottomBar = this.f;
                Objects.requireNonNull(baseTransientBottomBar);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.setInterpolator(a.a);
                ofFloat.addUpdateListener(new c(baseTransientBottomBar));
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
                ofFloat2.setInterpolator(a.d);
                ofFloat2.addUpdateListener(new d(baseTransientBottomBar));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ofFloat, ofFloat2);
                animatorSet.setDuration(150L);
                animatorSet.addListener(new a(baseTransientBottomBar));
                animatorSet.start();
                return;
            }
            BaseTransientBottomBar baseTransientBottomBar2 = this.f;
            int c = baseTransientBottomBar2.c();
            baseTransientBottomBar2.c.setTranslationY((float) c);
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setIntValues(c, 0);
            valueAnimator.setInterpolator(a.b);
            valueAnimator.setDuration(250L);
            valueAnimator.addListener(new e(baseTransientBottomBar2));
            valueAnimator.addUpdateListener(new f(baseTransientBottomBar2, c));
            valueAnimator.start();
        }
    }
}
