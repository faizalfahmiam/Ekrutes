package u0.x;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public class k extends AnimatorListenerAdapter {
    public final /* synthetic */ i a;

    public k(i iVar) {
        this.a = iVar;
    }

    public void onAnimationEnd(Animator animator) {
        this.a.s();
        animator.removeListener(this);
    }
}
