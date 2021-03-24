package s0.l.b;

import android.animation.Animator;
import android.view.animation.Animation;

public class i {
    public final Animation a;
    public final Animator b;

    public i(Animator animator) {
        this.a = null;
        this.b = animator;
    }

    public i(Animation animation) {
        this.a = animation;
        this.b = null;
        if (animation == null) {
            throw new IllegalStateException("Animation cannot be null");
        }
    }
}
