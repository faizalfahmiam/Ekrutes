package s0.h.d.l;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

public class c extends Drawable implements Drawable.Callback, b, a {
    public static final PorterDuff.Mode l = PorterDuff.Mode.SRC_IN;
    public int f;
    public PorterDuff.Mode g;
    public boolean h;
    public e i;
    public boolean j;
    public Drawable k;

    public c(Drawable drawable) {
        this.i = new e(this.i);
        a(drawable);
    }

    @Override // s0.h.d.l.b
    public final void a(Drawable drawable) {
        Drawable drawable2 = this.k;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.k = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            e eVar = this.i;
            if (eVar != null) {
                eVar.b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    @Override // s0.h.d.l.b
    public final Drawable b() {
        return this.k;
    }

    public boolean c() {
        throw null;
    }

    public final boolean d(int[] iArr) {
        if (!c()) {
            return false;
        }
        e eVar = this.i;
        ColorStateList colorStateList = eVar.c;
        PorterDuff.Mode mode = eVar.d;
        if (colorStateList == null || mode == null) {
            this.h = false;
            clearColorFilter();
        } else {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!(this.h && colorForState == this.f && mode == this.g)) {
                setColorFilter(colorForState, mode);
                this.f = colorForState;
                this.g = mode;
                this.h = true;
                return true;
            }
        }
        return false;
    }

    public void draw(Canvas canvas) {
        this.k.draw(canvas);
    }

    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        e eVar = this.i;
        return changingConfigurations | (eVar != null ? eVar.getChangingConfigurations() : 0) | this.k.getChangingConfigurations();
    }

    public Drawable.ConstantState getConstantState() {
        e eVar = this.i;
        if (eVar == null) {
            return null;
        }
        if (!(eVar.b != null)) {
            return null;
        }
        eVar.a = getChangingConfigurations();
        return this.i;
    }

    public Drawable getCurrent() {
        return this.k.getCurrent();
    }

    public int getIntrinsicHeight() {
        return this.k.getIntrinsicHeight();
    }

    public int getIntrinsicWidth() {
        return this.k.getIntrinsicWidth();
    }

    public int getMinimumHeight() {
        return this.k.getMinimumHeight();
    }

    public int getMinimumWidth() {
        return this.k.getMinimumWidth();
    }

    public int getOpacity() {
        return this.k.getOpacity();
    }

    public boolean getPadding(Rect rect) {
        return this.k.getPadding(rect);
    }

    public int[] getState() {
        return this.k.getState();
    }

    public Region getTransparentRegion() {
        return this.k.getTransparentRegion();
    }

    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    public boolean isAutoMirrored() {
        return this.k.isAutoMirrored();
    }

    public boolean isStateful() {
        e eVar;
        ColorStateList colorStateList = (!c() || (eVar = this.i) == null) ? null : eVar.c;
        return (colorStateList != null && colorStateList.isStateful()) || this.k.isStateful();
    }

    public void jumpToCurrentState() {
        this.k.jumpToCurrentState();
    }

    public Drawable mutate() {
        if (!this.j && super.mutate() == this) {
            this.i = new e(this.i);
            Drawable drawable = this.k;
            if (drawable != null) {
                drawable.mutate();
            }
            e eVar = this.i;
            if (eVar != null) {
                Drawable drawable2 = this.k;
                eVar.b = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.j = true;
        }
        return this;
    }

    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.k;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    public boolean onLevelChange(int i2) {
        return this.k.setLevel(i2);
    }

    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
        scheduleSelf(runnable, j2);
    }

    public void setAlpha(int i2) {
        this.k.setAlpha(i2);
    }

    public void setAutoMirrored(boolean z) {
        this.k.setAutoMirrored(z);
    }

    public void setChangingConfigurations(int i2) {
        this.k.setChangingConfigurations(i2);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.k.setColorFilter(colorFilter);
    }

    public void setDither(boolean z) {
        this.k.setDither(z);
    }

    public void setFilterBitmap(boolean z) {
        this.k.setFilterBitmap(z);
    }

    public boolean setState(int[] iArr) {
        return d(iArr) || this.k.setState(iArr);
    }

    public void setTint(int i2) {
        setTintList(ColorStateList.valueOf(i2));
    }

    public void setTintList(ColorStateList colorStateList) {
        throw null;
    }

    public boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2) || this.k.setVisible(z, z2);
    }

    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    public c(e eVar, Resources resources) {
        Drawable.ConstantState constantState;
        this.i = eVar;
        if (eVar != null && (constantState = eVar.b) != null) {
            a(constantState.newDrawable(resources));
        }
    }
}
