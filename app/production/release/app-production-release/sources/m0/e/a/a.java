package m0.e.a;

import android.animation.ValueAnimator;
import com.chaos.view.PinView;

public class a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ PinView a;

    public a(PinView pinView) {
        this.a = pinView;
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        PinView pinView = this.a;
        pinView.p.setTextSize(pinView.getTextSize() * floatValue);
        this.a.p.setAlpha((int) (255.0f * floatValue));
        this.a.postInvalidate();
    }
}
