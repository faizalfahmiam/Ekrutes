package z0.b.a;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import com.karumi.dexter.R;

public class a extends LinearLayout {
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i;
    public int j;
    public Animator k;
    public Animator l;
    public Animator m;
    public Animator n;
    public int o = -1;
    public AbstractC0266a p;

    /* renamed from: z0.b.a.a$a  reason: collision with other inner class name */
    public interface AbstractC0266a {
        void a(View view, int i);
    }

    public class b implements Interpolator {
        public b(a aVar) {
        }

        public float getInterpolation(float f) {
            return Math.abs(1.0f - f);
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Animator animator;
        Animator animator2;
        int i9 = -1;
        int i10 = 1;
        int i11 = R.animator.scale_with_alpha;
        int i12 = R.drawable.white_radius;
        int i13 = 17;
        if (attributeSet == null) {
            i2 = 17;
            i8 = -1;
            i7 = -1;
            i6 = 0;
            i5 = R.drawable.white_radius;
            i4 = 0;
            i3 = 0;
        } else {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.a);
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, -1);
            i8 = obtainStyledAttributes.getDimensionPixelSize(5, -1);
            i7 = obtainStyledAttributes.getDimensionPixelSize(6, -1);
            i11 = obtainStyledAttributes.getResourceId(0, R.animator.scale_with_alpha);
            i6 = obtainStyledAttributes.getResourceId(1, 0);
            i5 = obtainStyledAttributes.getResourceId(2, R.drawable.white_radius);
            i4 = obtainStyledAttributes.getResourceId(3, i5);
            i3 = obtainStyledAttributes.getInt(7, -1);
            int i14 = obtainStyledAttributes.getInt(4, -1);
            obtainStyledAttributes.recycle();
            i2 = i14;
            i9 = dimensionPixelSize;
        }
        int applyDimension = (int) (TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics()) + 0.5f);
        this.g = i9 < 0 ? applyDimension : i9;
        this.h = i8 < 0 ? applyDimension : i8;
        this.f = i7 < 0 ? applyDimension : i7;
        this.k = AnimatorInflater.loadAnimator(getContext(), i11);
        Animator loadAnimator = AnimatorInflater.loadAnimator(getContext(), i11);
        this.m = loadAnimator;
        loadAnimator.setDuration(0);
        Context context2 = getContext();
        if (i6 == 0) {
            animator = AnimatorInflater.loadAnimator(context2, i11);
            animator.setInterpolator(new b(this));
        } else {
            animator = AnimatorInflater.loadAnimator(context2, i6);
        }
        this.l = animator;
        Context context3 = getContext();
        if (i6 == 0) {
            animator2 = AnimatorInflater.loadAnimator(context3, i11);
            animator2.setInterpolator(new b(this));
        } else {
            animator2 = AnimatorInflater.loadAnimator(context3, i6);
        }
        this.n = animator2;
        animator2.setDuration(0);
        this.i = i5 != 0 ? i5 : i12;
        this.j = i4 != 0 ? i4 : i5;
        setOrientation(i3 != 1 ? 0 : i10);
        setGravity(i2 >= 0 ? i2 : i13);
    }

    public void setIndicatorCreatedListener(AbstractC0266a aVar) {
        this.p = aVar;
    }
}
