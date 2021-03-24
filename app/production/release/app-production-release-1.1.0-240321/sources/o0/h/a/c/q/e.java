package o0.h.a.c.q;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

public class e extends AnimatorListenerAdapter {
    public boolean a;
    public final /* synthetic */ m b;

    public e(ExtendedFloatingActionButton extendedFloatingActionButton, m mVar) {
        this.b = mVar;
    }

    public void onAnimationCancel(Animator animator) {
        this.a = true;
        this.b.b();
    }

    public void onAnimationEnd(Animator animator) {
        this.b.a();
        if (!this.a) {
            this.b.f(null);
        }
    }

    public void onAnimationStart(Animator animator) {
        this.b.onAnimationStart(animator);
        this.a = false;
    }
}
