package m0.h.a.c.b0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.transformation.FabTransformationBehavior;
import m0.h.a.c.l.c;

public class c extends AnimatorListenerAdapter {
    public final /* synthetic */ m0.h.a.c.l.c a;

    public c(FabTransformationBehavior fabTransformationBehavior, m0.h.a.c.l.c cVar) {
        this.a = cVar;
    }

    public void onAnimationEnd(Animator animator) {
        c.e revealInfo = this.a.getRevealInfo();
        revealInfo.c = Float.MAX_VALUE;
        this.a.setRevealInfo(revealInfo);
    }
}
