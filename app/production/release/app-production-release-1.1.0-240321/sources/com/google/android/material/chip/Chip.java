package com.google.android.material.chip;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import o0.h.a.c.k.b;
import o0.h.a.c.t.d;
import o0.h.a.c.w.g;
import o0.h.a.c.w.j;
import o0.h.a.c.w.n;
import u0.b.h.g;
import u0.h.j.l;
import u0.h.j.v.b;

public class Chip extends g implements b.a, n {
    public static final int[] A = {16842911};
    public static final Rect y = new Rect();
    public static final int[] z = {16842913};
    public o0.h.a.c.k.b i;
    public InsetDrawable j;
    public RippleDrawable k;
    public View.OnClickListener l;
    public CompoundButton.OnCheckedChangeListener m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public int t;
    public final b u;
    public final Rect v = new Rect();
    public final RectF w = new RectF();
    public final d x = new a();

    public class a extends d {
        public a() {
        }

        @Override // o0.h.a.c.t.d
        public void a(int i) {
        }

        @Override // o0.h.a.c.t.d
        public void b(Typeface typeface, boolean z) {
            CharSequence charSequence;
            Chip chip = Chip.this;
            o0.h.a.c.k.b bVar = chip.i;
            if (bVar.J0) {
                charSequence = bVar.K;
            } else {
                charSequence = chip.getText();
            }
            chip.setText(charSequence);
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    public class b extends u0.j.b.a {
        public b(Chip chip) {
            super(chip);
        }

        @Override // u0.j.b.a
        public int n(float f, float f2) {
            Chip chip = Chip.this;
            Rect rect = Chip.y;
            return (!chip.e() || !Chip.this.getCloseIconTouchBounds().contains(f, f2)) ? 0 : 1;
        }

        @Override // u0.j.b.a
        public void o(List<Integer> list) {
            boolean z = false;
            list.add(0);
            Chip chip = Chip.this;
            Rect rect = Chip.y;
            if (chip.e()) {
                Chip chip2 = Chip.this;
                o0.h.a.c.k.b bVar = chip2.i;
                if (bVar != null && bVar.Q) {
                    z = true;
                }
                if (z && chip2.l != null) {
                    list.add(1);
                }
            }
        }

        @Override // u0.j.b.a
        public boolean r(int i, int i2, Bundle bundle) {
            boolean z = false;
            if (i2 == 16) {
                if (i == 0) {
                    return Chip.this.performClick();
                }
                if (i == 1) {
                    Chip chip = Chip.this;
                    chip.playSoundEffect(0);
                    View.OnClickListener onClickListener = chip.l;
                    if (onClickListener != null) {
                        onClickListener.onClick(chip);
                        z = true;
                    }
                    chip.u.w(1, 1);
                }
            }
            return z;
        }

        @Override // u0.j.b.a
        public void s(u0.h.j.v.b bVar) {
            bVar.a.setCheckable(Chip.this.f());
            bVar.a.setClickable(Chip.this.isClickable());
            if (Chip.this.f() || Chip.this.isClickable()) {
                bVar.a.setClassName(Chip.this.f() ? "android.widget.CompoundButton" : "android.widget.Button");
            } else {
                bVar.a.setClassName("android.view.View");
            }
            CharSequence text = Chip.this.getText();
            if (Build.VERSION.SDK_INT >= 23) {
                bVar.a.setText(text);
            } else {
                bVar.a.setContentDescription(text);
            }
        }

        @Override // u0.j.b.a
        public void t(int i, u0.h.j.v.b bVar) {
            String str = BuildConfig.FLAVOR;
            if (i == 1) {
                CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
                if (closeIconContentDescription == null) {
                    CharSequence text = Chip.this.getText();
                    Context context = Chip.this.getContext();
                    Object[] objArr = new Object[1];
                    if (!TextUtils.isEmpty(text)) {
                        str = text;
                    }
                    objArr[0] = str;
                    closeIconContentDescription = context.getString(R.string.mtrl_chip_close_icon_content_description, objArr).trim();
                }
                bVar.a.setContentDescription(closeIconContentDescription);
                bVar.a.setBoundsInParent(Chip.this.getCloseIconTouchBoundsInt());
                bVar.a(b.a.e);
                bVar.a.setEnabled(Chip.this.isEnabled());
                return;
            }
            bVar.a.setContentDescription(str);
            bVar.a.setBoundsInParent(Chip.y);
        }

        @Override // u0.j.b.a
        public void u(int i, boolean z) {
            if (i == 1) {
                Chip chip = Chip.this;
                chip.q = z;
                chip.refreshDrawableState();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:53:0x017c  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0210  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x02e9  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0305  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0328  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x033b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Chip(android.content.Context r17, android.util.AttributeSet r18) {
        /*
        // Method dump skipped, instructions count: 875
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private RectF getCloseIconTouchBounds() {
        this.w.setEmpty();
        if (e()) {
            o0.h.a.c.k.b bVar = this.i;
            bVar.B(bVar.getBounds(), this.w);
        }
        return this.w;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.v.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.v;
    }

    private o0.h.a.c.t.b getTextAppearance() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.q0.f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z2) {
        if (this.p != z2) {
            this.p = z2;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z2) {
        if (this.o != z2) {
            this.o = z2;
            refreshDrawableState();
        }
    }

    @Override // o0.h.a.c.k.b.a
    public void a() {
        d(this.t);
        requestLayout();
        invalidateOutline();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0069, code lost:
        if (r0.right == r7) goto L_0x006b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean d(int r10) {
        /*
        // Method dump skipped, instructions count: 144
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.d(int):boolean");
    }

    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        boolean z2;
        if (motionEvent.getAction() == 10) {
            try {
                Field declaredField = u0.j.b.a.class.getDeclaredField("m");
                declaredField.setAccessible(true);
                if (((Integer) declaredField.get(this.u)).intValue() != Integer.MIN_VALUE) {
                    Method declaredMethod = u0.j.b.a.class.getDeclaredMethod("x", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(this.u, Integer.valueOf((int) RecyclerView.UNDEFINED_DURATION));
                    z2 = true;
                    if (!z2 || this.u.m(motionEvent) || super.dispatchHoverEvent(motionEvent)) {
                        return true;
                    }
                    return false;
                }
            } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e);
            }
        }
        z2 = false;
        return !z2 ? true : true;
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        b bVar = this.u;
        Objects.requireNonNull(bVar);
        boolean z2 = false;
        int i2 = 0;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i3 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i3 = 33;
                                } else if (keyCode == 21) {
                                    i3 = 17;
                                } else if (keyCode != 22) {
                                    i3 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z3 = false;
                                while (i2 < repeatCount && bVar.p(i3, null)) {
                                    i2++;
                                    z3 = true;
                                }
                                z2 = z3;
                                break;
                            }
                            break;
                    }
                }
                if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                    int i4 = bVar.l;
                    if (i4 != Integer.MIN_VALUE) {
                        bVar.r(i4, 16, null);
                    }
                    z2 = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                z2 = bVar.p(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                z2 = bVar.p(1, null);
            }
        }
        if (!z2 || this.u.l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // u0.b.h.g
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void drawableStateChanged() {
        /*
        // Method dump skipped, instructions count: 116
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.drawableStateChanged():void");
    }

    public final boolean e() {
        o0.h.a.c.k.b bVar = this.i;
        return (bVar == null || bVar.E() == null) ? false : true;
    }

    public boolean f() {
        o0.h.a.c.k.b bVar = this.i;
        return bVar != null && bVar.W;
    }

    public final void g() {
        if (this.j != null) {
            this.j = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            int[] iArr = o0.h.a.c.u.a.a;
            i();
        }
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.j;
        return insetDrawable == null ? this.i : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.Y;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.Z;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.E;
        }
        return null;
    }

    public float getChipCornerRadius() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return Math.max(0.0f, bVar.D());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.i;
    }

    public float getChipEndPadding() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.j0;
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        Drawable drawable;
        o0.h.a.c.k.b bVar = this.i;
        if (bVar == null || (drawable = bVar.M) == null) {
            return null;
        }
        return drawable instanceof u0.h.d.l.b ? ((u0.h.d.l.b) drawable).b() : drawable;
    }

    public float getChipIconSize() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.O;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.N;
        }
        return null;
    }

    public float getChipMinHeight() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.F;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.c0;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.H;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.I;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.E();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.V;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.i0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.U;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.h0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.T;
        }
        return null;
    }

    public TextUtils.TruncateAt getEllipsize() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.I0;
        }
        return null;
    }

    public void getFocusedRect(Rect rect) {
        b bVar = this.u;
        if (bVar.l == 1 || bVar.k == 1) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public o0.h.a.c.c.g getHideMotionSpec() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.b0;
        }
        return null;
    }

    public float getIconEndPadding() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.e0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.d0;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.J;
        }
        return null;
    }

    public j getShapeAppearanceModel() {
        return this.i.f.a;
    }

    public o0.h.a.c.c.g getShowMotionSpec() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.a0;
        }
        return null;
    }

    public float getTextEndPadding() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.g0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            return bVar.f0;
        }
        return 0.0f;
    }

    public final void h() {
        b bVar;
        if (e()) {
            o0.h.a.c.k.b bVar2 = this.i;
            if ((bVar2 != null && bVar2.Q) && this.l != null) {
                bVar = this.u;
                l.q(this, bVar);
            }
        }
        bVar = null;
        l.q(this, bVar);
    }

    public final void i() {
        this.k = new RippleDrawable(o0.h.a.c.u.a.a(this.i.J), getBackgroundDrawable(), null);
        this.i.n0(false);
        RippleDrawable rippleDrawable = this.k;
        AtomicInteger atomicInteger = l.a;
        setBackground(rippleDrawable);
        j();
    }

    public final void j() {
        o0.h.a.c.k.b bVar;
        if (!TextUtils.isEmpty(getText()) && (bVar = this.i) != null) {
            int C = (int) (bVar.C() + bVar.j0 + bVar.g0);
            o0.h.a.c.k.b bVar2 = this.i;
            int z2 = (int) (bVar2.z() + bVar2.c0 + bVar2.f0);
            if (this.j != null) {
                Rect rect = new Rect();
                this.j.getPadding(rect);
                z2 += rect.left;
                C += rect.right;
            }
            int paddingTop = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            AtomicInteger atomicInteger = l.a;
            setPaddingRelative(z2, paddingTop, C, paddingBottom);
        }
    }

    public final void k() {
        TextPaint paint = getPaint();
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            paint.drawableState = bVar.getState();
        }
        o0.h.a.c.t.b textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.c(getContext(), paint, this.x);
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        o0.h.a.c.a.A(this, this.i);
    }

    public int[] onCreateDrawableState(int i2) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i2 + 2);
        if (isChecked()) {
            CheckBox.mergeDrawableStates(onCreateDrawableState, z);
        }
        if (f()) {
            CheckBox.mergeDrawableStates(onCreateDrawableState, A);
        }
        return onCreateDrawableState;
    }

    public void onFocusChanged(boolean z2, int i2, Rect rect) {
        super.onFocusChanged(z2, i2, rect);
        b bVar = this.u;
        int i3 = bVar.l;
        if (i3 != Integer.MIN_VALUE) {
            bVar.k(i3);
        }
        if (z2) {
            bVar.p(i2, rect);
        }
    }

    public boolean onHoverEvent(MotionEvent motionEvent) {
        boolean z2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10) {
                z2 = false;
            }
            return super.onHoverEvent(motionEvent);
        }
        z2 = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        setCloseIconHovered(z2);
        return super.onHoverEvent(motionEvent);
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName((f() || isClickable()) ? f() ? "android.widget.CompoundButton" : "android.widget.Button" : "android.view.View");
        accessibilityNodeInfo.setCheckable(f());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            if (chipGroup.h) {
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    if (i3 >= chipGroup.getChildCount()) {
                        i4 = -1;
                        break;
                    }
                    if (chipGroup.getChildAt(i3) instanceof Chip) {
                        if (((Chip) chipGroup.getChildAt(i3)) == this) {
                            break;
                        }
                        i4++;
                    }
                    i3++;
                }
                i2 = i4;
            } else {
                i2 = -1;
            }
            Object tag = getTag(R.id.row_index_key);
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) b.c.a(!(tag instanceof Integer) ? -1 : ((Integer) tag).intValue(), 1, i2, 1, false, isChecked()).a);
        }
    }

    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i2) {
        if (!getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) || !isEnabled()) {
            return null;
        }
        return PointerIcon.getSystemIcon(getContext(), 1002);
    }

    @TargetApi(17)
    public void onRtlPropertiesChanged(int i2) {
        super.onRtlPropertiesChanged(i2);
        if (this.s != i2) {
            this.s = i2;
            j();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001e, code lost:
        if (r0 != 3) goto L_0x004c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x004f  */
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L_0x0045
            if (r0 == r3) goto L_0x002b
            r4 = 2
            if (r0 == r4) goto L_0x0021
            r1 = 3
            if (r0 == r1) goto L_0x0040
            goto L_0x004c
        L_0x0021:
            boolean r0 = r5.o
            if (r0 == 0) goto L_0x004c
            if (r1 != 0) goto L_0x004a
            r5.setCloseIconPressed(r2)
            goto L_0x004a
        L_0x002b:
            boolean r0 = r5.o
            if (r0 == 0) goto L_0x0040
            r5.playSoundEffect(r2)
            android.view.View$OnClickListener r0 = r5.l
            if (r0 == 0) goto L_0x0039
            r0.onClick(r5)
        L_0x0039:
            com.google.android.material.chip.Chip$b r0 = r5.u
            r0.w(r3, r3)
            r0 = 1
            goto L_0x0041
        L_0x0040:
            r0 = 0
        L_0x0041:
            r5.setCloseIconPressed(r2)
            goto L_0x004d
        L_0x0045:
            if (r1 == 0) goto L_0x004c
            r5.setCloseIconPressed(r3)
        L_0x004a:
            r0 = 1
            goto L_0x004d
        L_0x004c:
            r0 = 0
        L_0x004d:
            if (r0 != 0) goto L_0x0055
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L_0x0056
        L_0x0055:
            r2 = 1
        L_0x0056:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.k) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    public void setBackgroundColor(int i2) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // u0.b.h.g
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.k) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // u0.b.h.g
    public void setBackgroundResource(int i2) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.K(z2);
        }
    }

    public void setCheckableResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.K(bVar.k0.getResources().getBoolean(i2));
        }
    }

    public void setChecked(boolean z2) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        o0.h.a.c.k.b bVar = this.i;
        if (bVar == null) {
            this.n = z2;
        } else if (bVar.W) {
            boolean isChecked = isChecked();
            super.setChecked(z2);
            if (isChecked != z2 && (onCheckedChangeListener = this.m) != null) {
                onCheckedChangeListener.onCheckedChanged(this, z2);
            }
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.L(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z2) {
        setCheckedIconVisible(z2);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i2) {
        setCheckedIconVisible(i2);
    }

    public void setCheckedIconResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.L(u0.b.d.a.a.b(bVar.k0, i2));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.M(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.M(u0.b.d.a.a.a(bVar.k0, i2));
        }
    }

    public void setCheckedIconVisible(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.N(bVar.k0.getResources().getBoolean(i2));
        }
    }

    public void setCheckedIconVisible(boolean z2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.N(z2);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null && bVar.E != colorStateList) {
            bVar.E = colorStateList;
            bVar.onStateChange(bVar.getState());
        }
    }

    public void setChipBackgroundColorResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.O(u0.b.d.a.a.a(bVar.k0, i2));
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.P(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.P(bVar.k0.getResources().getDimension(i2));
        }
    }

    public void setChipDrawable(o0.h.a.c.k.b bVar) {
        o0.h.a.c.k.b bVar2 = this.i;
        if (bVar2 != bVar) {
            if (bVar2 != null) {
                bVar2.H0 = new WeakReference<>(null);
            }
            this.i = bVar;
            bVar.J0 = false;
            Objects.requireNonNull(bVar);
            bVar.H0 = new WeakReference<>(this);
            d(this.t);
        }
    }

    public void setChipEndPadding(float f) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null && bVar.j0 != f) {
            bVar.j0 = f;
            bVar.invalidateSelf();
            bVar.I();
        }
    }

    public void setChipEndPaddingResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.Q(bVar.k0.getResources().getDimension(i2));
        }
    }

    public void setChipIcon(Drawable drawable) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.R(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z2) {
        setChipIconVisible(z2);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i2) {
        setChipIconVisible(i2);
    }

    public void setChipIconResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.R(u0.b.d.a.a.b(bVar.k0, i2));
        }
    }

    public void setChipIconSize(float f) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.S(f);
        }
    }

    public void setChipIconSizeResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.S(bVar.k0.getResources().getDimension(i2));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.T(colorStateList);
        }
    }

    public void setChipIconTintResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.T(u0.b.d.a.a.a(bVar.k0, i2));
        }
    }

    public void setChipIconVisible(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.U(bVar.k0.getResources().getBoolean(i2));
        }
    }

    public void setChipIconVisible(boolean z2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.U(z2);
        }
    }

    public void setChipMinHeight(float f) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null && bVar.F != f) {
            bVar.F = f;
            bVar.invalidateSelf();
            bVar.I();
        }
    }

    public void setChipMinHeightResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.V(bVar.k0.getResources().getDimension(i2));
        }
    }

    public void setChipStartPadding(float f) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null && bVar.c0 != f) {
            bVar.c0 = f;
            bVar.invalidateSelf();
            bVar.I();
        }
    }

    public void setChipStartPaddingResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.W(bVar.k0.getResources().getDimension(i2));
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.X(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.X(u0.b.d.a.a.a(bVar.k0, i2));
        }
    }

    public void setChipStrokeWidth(float f) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.Y(f);
        }
    }

    public void setChipStrokeWidthResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.Y(bVar.k0.getResources().getDimension(i2));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i2) {
        setText(getResources().getString(i2));
    }

    public void setCloseIcon(Drawable drawable) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.Z(drawable);
        }
        h();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null && bVar.V != charSequence) {
            u0.h.h.a c = u0.h.h.a.c();
            bVar.V = c.d(charSequence, c.c, true);
            bVar.invalidateSelf();
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z2) {
        setCloseIconVisible(z2);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i2) {
        setCloseIconVisible(i2);
    }

    public void setCloseIconEndPadding(float f) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.a0(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.a0(bVar.k0.getResources().getDimension(i2));
        }
    }

    public void setCloseIconResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.Z(u0.b.d.a.a.b(bVar.k0, i2));
        }
        h();
    }

    public void setCloseIconSize(float f) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.b0(f);
        }
    }

    public void setCloseIconSizeResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.b0(bVar.k0.getResources().getDimension(i2));
        }
    }

    public void setCloseIconStartPadding(float f) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.c0(f);
        }
    }

    public void setCloseIconStartPaddingResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.c0(bVar.k0.getResources().getDimension(i2));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.e0(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.e0(u0.b.d.a.a.a(bVar.k0, i2));
        }
    }

    public void setCloseIconVisible(int i2) {
        setCloseIconVisible(getResources().getBoolean(i2));
    }

    public void setCloseIconVisible(boolean z2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.f0(z2);
        }
        h();
    }

    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i2, int i3, int i4, int i5) {
        if (i2 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (i4 == 0) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i2, i3, i4, i5);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i2, int i3, int i4, int i5) {
        if (i2 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (i4 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i2, i3, i4, i5);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
    }

    public void setElevation(float f) {
        super.setElevation(f);
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            g.b bVar2 = bVar.f;
            if (bVar2.o != f) {
                bVar2.o = f;
                bVar.w();
            }
        }
    }

    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.i != null) {
            if (truncateAt != TextUtils.TruncateAt.MARQUEE) {
                super.setEllipsize(truncateAt);
                o0.h.a.c.k.b bVar = this.i;
                if (bVar != null) {
                    bVar.I0 = truncateAt;
                    return;
                }
                return;
            }
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z2) {
        this.r = z2;
        d(this.t);
    }

    public void setGravity(int i2) {
        if (i2 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i2);
        }
    }

    public void setHideMotionSpec(o0.h.a.c.c.g gVar) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.b0 = gVar;
        }
    }

    public void setHideMotionSpecResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.b0 = o0.h.a.c.c.g.b(bVar.k0, i2);
        }
    }

    public void setIconEndPadding(float f) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.g0(f);
        }
    }

    public void setIconEndPaddingResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.g0(bVar.k0.getResources().getDimension(i2));
        }
    }

    public void setIconStartPadding(float f) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.h0(f);
        }
    }

    public void setIconStartPaddingResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.h0(bVar.k0.getResources().getDimension(i2));
        }
    }

    public void setLayoutDirection(int i2) {
        if (this.i != null) {
            super.setLayoutDirection(i2);
        }
    }

    public void setLines(int i2) {
        if (i2 <= 1) {
            super.setLines(i2);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    public void setMaxLines(int i2) {
        if (i2 <= 1) {
            super.setMaxLines(i2);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    public void setMaxWidth(int i2) {
        super.setMaxWidth(i2);
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.K0 = i2;
        }
    }

    public void setMinLines(int i2) {
        if (i2 <= 1) {
            super.setMinLines(i2);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    public void setOnCheckedChangeListenerInternal(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.m = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.l = onClickListener;
        h();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.i0(colorStateList);
        }
        if (!this.i.F0) {
            i();
        }
    }

    public void setRippleColorResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.i0(u0.b.d.a.a.a(bVar.k0, i2));
            if (!this.i.F0) {
                i();
            }
        }
    }

    @Override // o0.h.a.c.w.n
    public void setShapeAppearanceModel(j jVar) {
        o0.h.a.c.k.b bVar = this.i;
        bVar.f.a = jVar;
        bVar.invalidateSelf();
    }

    public void setShowMotionSpec(o0.h.a.c.c.g gVar) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.a0 = gVar;
        }
    }

    public void setShowMotionSpecResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.a0 = o0.h.a.c.c.g.b(bVar.k0, i2);
        }
    }

    public void setSingleLine(boolean z2) {
        if (z2) {
            super.setSingleLine(z2);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            if (charSequence == null) {
                charSequence = BuildConfig.FLAVOR;
            }
            super.setText(bVar.J0 ? null : charSequence, bufferType);
            o0.h.a.c.k.b bVar2 = this.i;
            if (bVar2 != null) {
                bVar2.j0(charSequence);
            }
        }
    }

    public void setTextAppearance(int i2) {
        super.setTextAppearance(i2);
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.k0(new o0.h.a.c.t.b(bVar.k0, i2));
        }
        k();
    }

    public void setTextAppearance(o0.h.a.c.t.b bVar) {
        o0.h.a.c.k.b bVar2 = this.i;
        if (bVar2 != null) {
            bVar2.k0(bVar);
        }
        k();
    }

    public void setTextAppearanceResource(int i2) {
        setTextAppearance(getContext(), i2);
    }

    public void setTextEndPadding(float f) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null && bVar.g0 != f) {
            bVar.g0 = f;
            bVar.invalidateSelf();
            bVar.I();
        }
    }

    public void setTextEndPaddingResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.l0(bVar.k0.getResources().getDimension(i2));
        }
    }

    public void setTextStartPadding(float f) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null && bVar.f0 != f) {
            bVar.f0 = f;
            bVar.invalidateSelf();
            bVar.I();
        }
    }

    public void setTextStartPaddingResource(int i2) {
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.m0(bVar.k0.getResources().getDimension(i2));
        }
    }

    public void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        o0.h.a.c.k.b bVar = this.i;
        if (bVar != null) {
            bVar.k0(new o0.h.a.c.t.b(bVar.k0, i2));
        }
        k();
    }
}
