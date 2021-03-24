package s0.h.d.l;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.Method;

public class d extends c {
    public static Method m;

    public d(Drawable drawable) {
        super(drawable);
        e();
    }

    public d(e eVar, Resources resources) {
        super(eVar, resources);
        e();
    }

    @Override // s0.h.d.l.c
    public boolean c() {
        if (Build.VERSION.SDK_INT != 21) {
            return false;
        }
        Drawable drawable = this.k;
        return (drawable instanceof GradientDrawable) || (drawable instanceof DrawableContainer) || (drawable instanceof InsetDrawable) || (drawable instanceof RippleDrawable);
    }

    public final void e() {
        if (m == null) {
            try {
                m = Drawable.class.getDeclaredMethod("isProjected", new Class[0]);
            } catch (Exception e) {
                Log.w("WrappedDrawableApi21", "Failed to retrieve Drawable#isProjected() method", e);
            }
        }
    }

    public Rect getDirtyBounds() {
        return this.k.getDirtyBounds();
    }

    public void getOutline(Outline outline) {
        this.k.getOutline(outline);
    }

    public boolean isProjected() {
        Method method;
        Drawable drawable = this.k;
        if (!(drawable == null || (method = m) == null)) {
            try {
                return ((Boolean) method.invoke(drawable, new Object[0])).booleanValue();
            } catch (Exception e) {
                Log.w("WrappedDrawableApi21", "Error calling Drawable#isProjected() method", e);
            }
        }
        return false;
    }

    public void setHotspot(float f, float f2) {
        this.k.setHotspot(f, f2);
    }

    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        this.k.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // s0.h.d.l.c
    public boolean setState(int[] iArr) {
        if (!super.setState(iArr)) {
            return false;
        }
        invalidateSelf();
        return true;
    }

    @Override // s0.h.d.l.c
    public void setTint(int i) {
        if (c()) {
            super.setTint(i);
        } else {
            this.k.setTint(i);
        }
    }

    @Override // s0.h.d.l.c
    public void setTintList(ColorStateList colorStateList) {
        if (c()) {
            this.i.c = colorStateList;
            d(getState());
            return;
        }
        this.k.setTintList(colorStateList);
    }

    public void setTintMode(PorterDuff.Mode mode) {
        if (c()) {
            this.i.d = mode;
            d(getState());
            return;
        }
        this.k.setTintMode(mode);
    }
}
