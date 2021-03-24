package m0.h.a.c.s;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.karumi.dexter.R;
import m0.h.a.c.b;
import m0.h.a.c.r.j;
import s0.b.h.q;

public class a extends q {
    public static final int[][] k = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};
    public ColorStateList i;
    public boolean j;

    public a(Context context, AttributeSet attributeSet) {
        super(m0.h.a.c.a0.a.a.a(context, attributeSet, R.attr.radioButtonStyle, 2131952273), attributeSet, R.attr.radioButtonStyle);
        Context context2 = getContext();
        TypedArray d = j.d(context2, attributeSet, b.p, R.attr.radioButtonStyle, 2131952273, new int[0]);
        if (d.hasValue(0)) {
            setButtonTintList(m0.h.a.c.a.l(context2, d, 0));
        }
        this.j = d.getBoolean(1, false);
        d.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.i == null) {
            int k2 = m0.h.a.c.a.k(this, R.attr.colorControlActivated);
            int k3 = m0.h.a.c.a.k(this, 2130968780);
            int k4 = m0.h.a.c.a.k(this, 2130968788);
            int[][] iArr = k;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = m0.h.a.c.a.q(k4, k2, 1.0f);
            iArr2[1] = m0.h.a.c.a.q(k4, k3, 0.54f);
            iArr2[2] = m0.h.a.c.a.q(k4, k3, 0.38f);
            iArr2[3] = m0.h.a.c.a.q(k4, k3, 0.38f);
            this.i = new ColorStateList(iArr, iArr2);
        }
        return this.i;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.j && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.j = z;
        setButtonTintList(z ? getMaterialThemeColorsTintList() : null);
    }
}
