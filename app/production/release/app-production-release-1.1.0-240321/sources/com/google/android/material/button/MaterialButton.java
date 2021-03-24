package com.google.android.material.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import com.karumi.dexter.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import o0.h.a.c.r.j;
import o0.h.a.c.w.g;
import o0.h.a.c.w.n;
import u0.b.h.f;
import u0.h.j.l;

public class MaterialButton extends f implements Checkable, n {
    public static final int[] t = {16842911};
    public static final int[] u = {16842912};
    public final o0.h.a.c.h.a h;
    public final LinkedHashSet<a> i;
    public b j;
    public PorterDuff.Mode k;
    public ColorStateList l;
    public Drawable m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public boolean r;
    public int s;

    public interface a {
        void a(MaterialButton materialButton, boolean z);
    }

    public interface b {
        void a(MaterialButton materialButton, boolean z);
    }

    public static class c extends u0.j.a.a {
        public static final Parcelable.Creator<c> CREATOR = new a();
        public boolean h;

        public static class a implements Parcelable.ClassLoaderCreator<c> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new c(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new c[i];
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }
        }

        public c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                c.class.getClassLoader();
            }
            this.h = parcel.readInt() != 1 ? false : true;
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // u0.j.a.a
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f, i);
            parcel.writeInt(this.h ? 1 : 0);
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialButtonStyle);
    }

    public MaterialButton(Context context, AttributeSet attributeSet, int i2) {
        super(o0.h.a.c.a0.a.a.a(context, attributeSet, i2, 2131952253), attributeSet, i2);
        this.i = new LinkedHashSet<>();
        this.q = false;
        this.r = false;
        Context context2 = getContext();
        TypedArray d = j.d(context2, attributeSet, o0.h.a.c.b.l, i2, 2131952253, new int[0]);
        this.p = d.getDimensionPixelSize(12, 0);
        this.k = o0.h.a.c.a.t(d.getInt(15, -1), PorterDuff.Mode.SRC_IN);
        this.l = o0.h.a.c.a.l(getContext(), d, 14);
        this.m = o0.h.a.c.a.n(getContext(), d, 10);
        this.s = d.getInteger(11, 1);
        this.n = d.getDimensionPixelSize(13, 0);
        o0.h.a.c.h.a aVar = new o0.h.a.c.h.a(this, o0.h.a.c.w.j.b(context2, attributeSet, i2, 2131952253, new o0.h.a.c.w.a((float) 0)).a());
        this.h = aVar;
        Objects.requireNonNull(aVar);
        aVar.c = d.getDimensionPixelOffset(1, 0);
        aVar.d = d.getDimensionPixelOffset(2, 0);
        aVar.e = d.getDimensionPixelOffset(3, 0);
        aVar.f = d.getDimensionPixelOffset(4, 0);
        if (d.hasValue(8)) {
            int dimensionPixelSize = d.getDimensionPixelSize(8, -1);
            aVar.g = dimensionPixelSize;
            aVar.e(aVar.b.e((float) dimensionPixelSize));
            aVar.p = true;
        }
        aVar.h = d.getDimensionPixelSize(20, 0);
        aVar.i = o0.h.a.c.a.t(d.getInt(7, -1), PorterDuff.Mode.SRC_IN);
        aVar.j = o0.h.a.c.a.l(aVar.a.getContext(), d, 6);
        aVar.k = o0.h.a.c.a.l(aVar.a.getContext(), d, 19);
        aVar.l = o0.h.a.c.a.l(aVar.a.getContext(), d, 16);
        aVar.q = d.getBoolean(5, false);
        int dimensionPixelSize2 = d.getDimensionPixelSize(9, 0);
        MaterialButton materialButton = aVar.a;
        AtomicInteger atomicInteger = l.a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = aVar.a.getPaddingTop();
        int paddingEnd = aVar.a.getPaddingEnd();
        int paddingBottom = aVar.a.getPaddingBottom();
        if (d.hasValue(0)) {
            aVar.o = true;
            aVar.a.setSupportBackgroundTintList(aVar.j);
            aVar.a.setSupportBackgroundTintMode(aVar.i);
        } else {
            MaterialButton materialButton2 = aVar.a;
            g gVar = new g(aVar.b);
            gVar.n(aVar.a.getContext());
            gVar.setTintList(aVar.j);
            PorterDuff.Mode mode = aVar.i;
            if (mode != null) {
                gVar.setTintMode(mode);
            }
            gVar.s((float) aVar.h, aVar.k);
            g gVar2 = new g(aVar.b);
            gVar2.setTint(0);
            gVar2.r((float) aVar.h, aVar.n ? o0.h.a.c.a.k(aVar.a, R.attr.colorSurface) : 0);
            g gVar3 = new g(aVar.b);
            aVar.m = gVar3;
            gVar3.setTint(-1);
            RippleDrawable rippleDrawable = new RippleDrawable(o0.h.a.c.u.a.a(aVar.l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{gVar2, gVar}), aVar.c, aVar.e, aVar.d, aVar.f), aVar.m);
            aVar.r = rippleDrawable;
            materialButton2.setInternalBackground(rippleDrawable);
            g b2 = aVar.b();
            if (b2 != null) {
                b2.o((float) dimensionPixelSize2);
            }
        }
        aVar.a.setPaddingRelative(paddingStart + aVar.c, paddingTop + aVar.e, paddingEnd + aVar.d, paddingBottom + aVar.f);
        d.recycle();
        setCompoundDrawablePadding(this.p);
        c(this.m != null);
    }

    private String getA11yClassName() {
        return (a() ? CompoundButton.class : Button.class).getName();
    }

    public boolean a() {
        o0.h.a.c.h.a aVar = this.h;
        return aVar != null && aVar.q;
    }

    public final boolean b() {
        o0.h.a.c.h.a aVar = this.h;
        return aVar != null && !aVar.o;
    }

    public final void c(boolean z) {
        Drawable drawable = this.m;
        boolean z2 = false;
        if (drawable != null) {
            Drawable mutate = u0.h.b.c.e0(drawable).mutate();
            this.m = mutate;
            mutate.setTintList(this.l);
            PorterDuff.Mode mode = this.k;
            if (mode != null) {
                this.m.setTintMode(mode);
            }
            int i2 = this.n;
            if (i2 == 0) {
                i2 = this.m.getIntrinsicWidth();
            }
            int i3 = this.n;
            if (i3 == 0) {
                i3 = this.m.getIntrinsicHeight();
            }
            Drawable drawable2 = this.m;
            int i4 = this.o;
            drawable2.setBounds(i4, 0, i2 + i4, i3);
        }
        int i5 = this.s;
        boolean z3 = i5 == 1 || i5 == 2;
        if (z) {
            Drawable drawable3 = this.m;
            if (z3) {
                setCompoundDrawablesRelative(drawable3, null, null, null);
            } else {
                setCompoundDrawablesRelative(null, null, drawable3, null);
            }
        } else {
            Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
            Drawable drawable4 = compoundDrawablesRelative[0];
            Drawable drawable5 = compoundDrawablesRelative[2];
            if ((z3 && drawable4 != this.m) || (!z3 && drawable5 != this.m)) {
                z2 = true;
            }
            if (z2) {
                Drawable drawable6 = this.m;
                if (z3) {
                    setCompoundDrawablesRelative(drawable6, null, null, null);
                } else {
                    setCompoundDrawablesRelative(null, null, drawable6, null);
                }
            }
        }
    }

    public final void d() {
        if (this.m != null && getLayout() != null) {
            int i2 = this.s;
            boolean z = true;
            if (i2 == 1 || i2 == 3) {
                this.o = 0;
                c(false);
                return;
            }
            TextPaint paint = getPaint();
            String charSequence = getText().toString();
            if (getTransformationMethod() != null) {
                charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
            }
            int min = Math.min((int) paint.measureText(charSequence), getLayout().getEllipsizedWidth());
            int i3 = this.n;
            if (i3 == 0) {
                i3 = this.m.getIntrinsicWidth();
            }
            int measuredWidth = getMeasuredWidth() - min;
            AtomicInteger atomicInteger = l.a;
            int paddingEnd = ((((measuredWidth - getPaddingEnd()) - i3) - this.p) - getPaddingStart()) / 2;
            boolean z2 = getLayoutDirection() == 1;
            if (this.s != 4) {
                z = false;
            }
            if (z2 != z) {
                paddingEnd = -paddingEnd;
            }
            if (this.o != paddingEnd) {
                this.o = paddingEnd;
                c(false);
            }
        }
    }

    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (b()) {
            return this.h.g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.m;
    }

    public int getIconGravity() {
        return this.s;
    }

    public int getIconPadding() {
        return this.p;
    }

    public int getIconSize() {
        return this.n;
    }

    public ColorStateList getIconTint() {
        return this.l;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.k;
    }

    public ColorStateList getRippleColor() {
        if (b()) {
            return this.h.l;
        }
        return null;
    }

    public o0.h.a.c.w.j getShapeAppearanceModel() {
        if (b()) {
            return this.h.b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (b()) {
            return this.h.k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (b()) {
            return this.h.h;
        }
        return 0;
    }

    @Override // u0.b.h.f
    public ColorStateList getSupportBackgroundTintList() {
        if (b()) {
            return this.h.j;
        }
        return super.getSupportBackgroundTintList();
    }

    @Override // u0.b.h.f
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        if (b()) {
            return this.h.i;
        }
        return super.getSupportBackgroundTintMode();
    }

    public boolean isChecked() {
        return this.q;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (b()) {
            o0.h.a.c.a.A(this, this.h.b());
        }
    }

    public int[] onCreateDrawableState(int i2) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i2 + 2);
        if (a()) {
            Button.mergeDrawableStates(onCreateDrawableState, t);
        }
        if (isChecked()) {
            Button.mergeDrawableStates(onCreateDrawableState, u);
        }
        return onCreateDrawableState;
    }

    @Override // u0.b.h.f
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // u0.b.h.f
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // u0.b.h.f
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        o0.h.a.c.h.a aVar;
        super.onLayout(z, i2, i3, i4, i5);
        if (Build.VERSION.SDK_INT == 21 && (aVar = this.h) != null) {
            int i6 = i5 - i3;
            int i7 = i4 - i2;
            Drawable drawable = aVar.m;
            if (drawable != null) {
                drawable.setBounds(aVar.c, aVar.e, i7 - aVar.d, i6 - aVar.f);
            }
        }
    }

    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        d();
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.f);
        setChecked(cVar.h);
    }

    public Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.h = this.q;
        return cVar;
    }

    @Override // u0.b.h.f
    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        super.onTextChanged(charSequence, i2, i3, i4);
        d();
    }

    public boolean performClick() {
        toggle();
        return super.performClick();
    }

    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    public void setBackgroundColor(int i2) {
        if (b()) {
            o0.h.a.c.h.a aVar = this.h;
            if (aVar.b() != null) {
                aVar.b().setTint(i2);
                return;
            }
            return;
        }
        super.setBackgroundColor(i2);
    }

    @Override // u0.b.h.f
    public void setBackgroundDrawable(Drawable drawable) {
        if (b()) {
            if (drawable != getBackground()) {
                Log.w("MaterialButton", "Do not set the background; MaterialButton manages its own background drawable.");
                o0.h.a.c.h.a aVar = this.h;
                aVar.o = true;
                aVar.a.setSupportBackgroundTintList(aVar.j);
                aVar.a.setSupportBackgroundTintMode(aVar.i);
            } else {
                getBackground().setState(drawable.getState());
                return;
            }
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // u0.b.h.f
    public void setBackgroundResource(int i2) {
        setBackgroundDrawable(i2 != 0 ? u0.b.d.a.a.b(getContext(), i2) : null);
    }

    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (b()) {
            this.h.q = z;
        }
    }

    public void setChecked(boolean z) {
        if (a() && isEnabled() && this.q != z) {
            this.q = z;
            refreshDrawableState();
            if (!this.r) {
                this.r = true;
                Iterator<a> it = this.i.iterator();
                while (it.hasNext()) {
                    it.next().a(this, this.q);
                }
                this.r = false;
            }
        }
    }

    public void setCornerRadius(int i2) {
        if (b()) {
            o0.h.a.c.h.a aVar = this.h;
            if (!aVar.p || aVar.g != i2) {
                aVar.g = i2;
                aVar.p = true;
                aVar.e(aVar.b.e((float) i2));
            }
        }
    }

    public void setCornerRadiusResource(int i2) {
        if (b()) {
            setCornerRadius(getResources().getDimensionPixelSize(i2));
        }
    }

    public void setElevation(float f) {
        super.setElevation(f);
        if (b()) {
            g b2 = this.h.b();
            g.b bVar = b2.f;
            if (bVar.o != f) {
                bVar.o = f;
                b2.w();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.m != drawable) {
            this.m = drawable;
            c(true);
        }
    }

    public void setIconGravity(int i2) {
        if (this.s != i2) {
            this.s = i2;
            d();
        }
    }

    public void setIconPadding(int i2) {
        if (this.p != i2) {
            this.p = i2;
            setCompoundDrawablePadding(i2);
        }
    }

    public void setIconResource(int i2) {
        setIcon(i2 != 0 ? u0.b.d.a.a.b(getContext(), i2) : null);
    }

    public void setIconSize(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        } else if (this.n != i2) {
            this.n = i2;
            c(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.l != colorStateList) {
            this.l = colorStateList;
            c(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.k != mode) {
            this.k = mode;
            c(false);
        }
    }

    public void setIconTintResource(int i2) {
        setIconTint(u0.b.d.a.a.a(getContext(), i2));
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(b bVar) {
        this.j = bVar;
    }

    public void setPressed(boolean z) {
        b bVar = this.j;
        if (bVar != null) {
            bVar.a(this, z);
        }
        super.setPressed(z);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (b()) {
            o0.h.a.c.h.a aVar = this.h;
            if (aVar.l != colorStateList) {
                aVar.l = colorStateList;
                if (aVar.a.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) aVar.a.getBackground()).setColor(o0.h.a.c.u.a.a(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i2) {
        if (b()) {
            setRippleColor(u0.b.d.a.a.a(getContext(), i2));
        }
    }

    @Override // o0.h.a.c.w.n
    public void setShapeAppearanceModel(o0.h.a.c.w.j jVar) {
        if (b()) {
            this.h.e(jVar);
            return;
        }
        throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (b()) {
            o0.h.a.c.h.a aVar = this.h;
            aVar.n = z;
            aVar.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (b()) {
            o0.h.a.c.h.a aVar = this.h;
            if (aVar.k != colorStateList) {
                aVar.k = colorStateList;
                aVar.f();
            }
        }
    }

    public void setStrokeColorResource(int i2) {
        if (b()) {
            setStrokeColor(u0.b.d.a.a.a(getContext(), i2));
        }
    }

    public void setStrokeWidth(int i2) {
        if (b()) {
            o0.h.a.c.h.a aVar = this.h;
            if (aVar.h != i2) {
                aVar.h = i2;
                aVar.f();
            }
        }
    }

    public void setStrokeWidthResource(int i2) {
        if (b()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i2));
        }
    }

    @Override // u0.b.h.f
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (b()) {
            o0.h.a.c.h.a aVar = this.h;
            if (aVar.j != colorStateList) {
                aVar.j = colorStateList;
                if (aVar.b() != null) {
                    aVar.b().setTintList(aVar.j);
                    return;
                }
                return;
            }
            return;
        }
        super.setSupportBackgroundTintList(colorStateList);
    }

    @Override // u0.b.h.f
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (b()) {
            o0.h.a.c.h.a aVar = this.h;
            if (aVar.i != mode) {
                aVar.i = mode;
                if (aVar.b() != null && aVar.i != null) {
                    aVar.b().setTintMode(aVar.i);
                    return;
                }
                return;
            }
            return;
        }
        super.setSupportBackgroundTintMode(mode);
    }

    public void toggle() {
        setChecked(!this.q);
    }
}
