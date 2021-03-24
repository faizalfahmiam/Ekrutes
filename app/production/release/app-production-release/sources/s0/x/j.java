package s0.x;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import s0.e.a;

public class j extends AnimatorListenerAdapter {
    public final /* synthetic */ a a;
    public final /* synthetic */ i b;

    public j(i iVar, a aVar) {
        this.b = iVar;
        this.a = aVar;
    }

    public void onAnimationEnd(Animator animator) {
        this.a.remove(animator);
        this.b.r.remove(animator);
    }

    public void onAnimationStart(Animator animator) {
        this.b.r.add(animator);
    }
}
