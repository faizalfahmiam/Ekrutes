package com.chaos.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.karumi.dexter.R;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import o0.e.a.b;
import o0.e.a.c;
import u0.b.h.k;
import u0.h.j.l;

public class PinView extends k {
    public static final InputFilter[] J = new InputFilter[0];
    public static final int[] K = {16842913};
    public a A;
    public boolean B;
    public boolean C;
    public float D;
    public int E;
    public int F;
    public int G;
    public Drawable H;
    public boolean I;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public final Paint o;
    public final TextPaint p;
    public ColorStateList q;
    public int r = -16777216;
    public int s;
    public final Rect t = new Rect();
    public final RectF u = new RectF();
    public final RectF v = new RectF();
    public final Path w = new Path();
    public final PointF x = new PointF();
    public ValueAnimator y;
    public boolean z = false;

    public class a implements Runnable {
        public boolean f;

        public a(o0.e.a.a aVar) {
        }

        public void run() {
            if (!this.f) {
                PinView.this.removeCallbacks(this);
                PinView pinView = PinView.this;
                InputFilter[] inputFilterArr = PinView.J;
                if (pinView.isCursorVisible() && pinView.isFocused()) {
                    PinView pinView2 = PinView.this;
                    boolean z = pinView2.C;
                    boolean z2 = !z;
                    if (z != z2) {
                        pinView2.C = z2;
                        pinView2.invalidate();
                    }
                    PinView.this.postDelayed(this, 500);
                }
            }
        }
    }

    public PinView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.pinViewStyle);
        TextPaint textPaint = new TextPaint();
        this.p = textPaint;
        Resources resources = getResources();
        Paint paint = new Paint(1);
        this.o = paint;
        paint.setStyle(Paint.Style.STROKE);
        textPaint.set(getPaint());
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, c.a, R.attr.pinViewStyle, 0);
        this.i = obtainStyledAttributes.getInt(12, 0);
        this.j = obtainStyledAttributes.getInt(5, 4);
        this.l = (int) obtainStyledAttributes.getDimension(6, (float) resources.getDimensionPixelSize(R.dimen.pv_pin_view_item_size));
        this.k = (int) obtainStyledAttributes.getDimension(9, (float) resources.getDimensionPixelSize(R.dimen.pv_pin_view_item_size));
        this.n = obtainStyledAttributes.getDimensionPixelSize(8, resources.getDimensionPixelSize(R.dimen.pv_pin_view_item_spacing));
        this.m = (int) obtainStyledAttributes.getDimension(7, 0.0f);
        this.s = (int) obtainStyledAttributes.getDimension(11, (float) resources.getDimensionPixelSize(R.dimen.pv_pin_view_item_line_width));
        this.q = obtainStyledAttributes.getColorStateList(10);
        this.B = obtainStyledAttributes.getBoolean(1, true);
        this.F = obtainStyledAttributes.getColor(2, getCurrentTextColor());
        this.E = obtainStyledAttributes.getDimensionPixelSize(3, resources.getDimensionPixelSize(R.dimen.pv_pin_view_cursor_width));
        this.H = obtainStyledAttributes.getDrawable(0);
        this.I = obtainStyledAttributes.getBoolean(4, false);
        obtainStyledAttributes.recycle();
        ColorStateList colorStateList = this.q;
        if (colorStateList != null) {
            this.r = colorStateList.getDefaultColor();
        }
        k();
        a();
        setMaxLength(this.j);
        paint.setStrokeWidth((float) this.s);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.5f, 1.0f);
        this.y = ofFloat;
        ofFloat.setDuration(150L);
        this.y.setInterpolator(new DecelerateInterpolator());
        this.y.addUpdateListener(new o0.e.a.a(this));
        super.setCursorVisible(false);
        setCustomSelectionActionModeCallback(new b(this));
        setLongClickable(false);
    }

    private void setMaxLength(int i2) {
        if (i2 >= 0) {
            setFilters(new InputFilter[]{new InputFilter.LengthFilter(i2)});
            return;
        }
        setFilters(J);
    }

    public final void a() {
        int i2 = this.i;
        if (i2 == 1) {
            if (((float) this.m) > ((float) this.s) / 2.0f) {
                throw new IllegalArgumentException("The itemRadius can not be greater than lineWidth when viewType is line");
            }
        } else if (i2 == 0) {
            if (((float) this.m) > ((float) this.k) / 2.0f) {
                throw new IllegalArgumentException("The itemRadius can not be greater than itemWidth");
            }
        }
    }

    public final void b(Canvas canvas, int i2) {
        if (!this.I || i2 >= getText().length()) {
            canvas.drawPath(this.w, this.o);
        }
    }

    public final void c(Canvas canvas, Paint paint, CharSequence charSequence, int i2) {
        int i3 = i2 + 1;
        paint.getTextBounds(charSequence.toString(), i2, i3, this.t);
        PointF pointF = this.x;
        float f = pointF.x;
        float f2 = pointF.y;
        float abs = f - (Math.abs((float) this.t.width()) / 2.0f);
        Rect rect = this.t;
        canvas.drawText(charSequence, i2, i3, abs - ((float) rect.left), ((Math.abs((float) rect.height()) / 2.0f) + f2) - ((float) this.t.bottom), paint);
    }

    public final Paint d(int i2) {
        if (!this.z || i2 != getText().length() - 1) {
            return getPaint();
        }
        this.p.setColor(getPaint().getColor());
        return this.p;
    }

    @Override // u0.b.h.k
    public void drawableStateChanged() {
        super.drawableStateChanged();
        ColorStateList colorStateList = this.q;
        if (colorStateList == null || colorStateList.isStateful()) {
            j();
        }
    }

    public final void e(boolean z2) {
        if (this.C != z2) {
            this.C = z2;
            invalidate();
        }
    }

    public final void f() {
        if (isCursorVisible() && isFocused()) {
            if (this.A == null) {
                this.A = new a(null);
            }
            removeCallbacks(this.A);
            this.C = false;
            postDelayed(this.A, 500);
            return;
        }
        a aVar = this.A;
        if (aVar != null) {
            removeCallbacks(aVar);
        }
    }

    public final void g() {
        setSelection(getText().length());
    }

    public int getCurrentLineColor() {
        return this.r;
    }

    public int getCursorColor() {
        return this.F;
    }

    public int getCursorWidth() {
        return this.E;
    }

    public int getItemCount() {
        return this.j;
    }

    public int getItemHeight() {
        return this.l;
    }

    public int getItemRadius() {
        return this.m;
    }

    public int getItemSpacing() {
        return this.n;
    }

    public int getItemWidth() {
        return this.k;
    }

    public ColorStateList getLineColors() {
        return this.q;
    }

    public int getLineWidth() {
        return this.s;
    }

    public final void h() {
        a aVar = this.A;
        if (aVar != null) {
            if (!aVar.f) {
                PinView.this.removeCallbacks(aVar);
                aVar.f = true;
            }
            e(false);
        }
    }

    public final void i() {
        RectF rectF = this.u;
        float abs = (Math.abs(rectF.width()) / 2.0f) + rectF.left;
        RectF rectF2 = this.u;
        float f = rectF2.top;
        this.x.set(abs, (Math.abs(rectF2.height()) / 2.0f) + f);
    }

    public boolean isCursorVisible() {
        return this.B;
    }

    public boolean isSuggestionsEnabled() {
        return false;
    }

    public final void j() {
        ColorStateList colorStateList = this.q;
        boolean z2 = false;
        int colorForState = colorStateList != null ? colorStateList.getColorForState(getDrawableState(), 0) : getCurrentTextColor();
        if (colorForState != this.r) {
            this.r = colorForState;
            z2 = true;
        }
        if (z2) {
            invalidate();
        }
    }

    public final void k() {
        float f = (float) (((int) ((2.0f * getResources().getDisplayMetrics().density) + 0.5f)) * 2);
        this.D = ((float) this.l) - getTextSize() > f ? getTextSize() + f : getTextSize();
    }

    public final void l(int i2) {
        float f = ((float) this.s) / 2.0f;
        int scrollX = getScrollX();
        AtomicInteger atomicInteger = l.a;
        int paddingStart = scrollX + getPaddingStart();
        int i3 = this.n;
        int i4 = this.k;
        float f2 = ((float) (((i3 + i4) * i2) + paddingStart)) + f;
        if (i3 == 0 && i2 > 0) {
            f2 -= (float) (this.s * i2);
        }
        float f3 = (((float) i4) + f2) - ((float) this.s);
        float paddingTop = ((float) (getPaddingTop() + getScrollY())) + f;
        this.u.set(f2, paddingTop, f3, (((float) this.l) + paddingTop) - ((float) this.s));
    }

    public final void m(int i2) {
        boolean z2;
        boolean z3;
        if (this.n != 0) {
            z3 = true;
        } else {
            boolean z4 = i2 == 0 && i2 != this.j - 1;
            if (i2 != this.j - 1 || i2 == 0) {
                z3 = z4;
                z2 = false;
                RectF rectF = this.u;
                int i3 = this.m;
                n(rectF, (float) i3, (float) i3, z3, z2);
            }
            z3 = z4;
        }
        z2 = true;
        RectF rectF2 = this.u;
        int i32 = this.m;
        n(rectF2, (float) i32, (float) i32, z3, z2);
    }

    public final void n(RectF rectF, float f, float f2, boolean z2, boolean z3) {
        this.w.reset();
        float f3 = rectF.left;
        float f4 = rectF.top;
        float f5 = (rectF.right - f3) - (f * 2.0f);
        float f6 = (rectF.bottom - f4) - (2.0f * f2);
        this.w.moveTo(f3, f4 + f2);
        Path path = this.w;
        float f7 = -f2;
        if (z2) {
            path.rQuadTo(0.0f, f7, f, f7);
        } else {
            path.rLineTo(0.0f, f7);
            this.w.rLineTo(f, 0.0f);
        }
        this.w.rLineTo(f5, 0.0f);
        Path path2 = this.w;
        if (z3) {
            path2.rQuadTo(f, 0.0f, f, f2);
        } else {
            path2.rLineTo(f, 0.0f);
            this.w.rLineTo(0.0f, f2);
        }
        this.w.rLineTo(0.0f, f6);
        Path path3 = this.w;
        if (z3) {
            path3.rQuadTo(0.0f, f2, -f, f2);
        } else {
            path3.rLineTo(0.0f, f2);
            this.w.rLineTo(-f, 0.0f);
        }
        this.w.rLineTo(-f5, 0.0f);
        Path path4 = this.w;
        float f8 = -f;
        if (z2) {
            path4.rQuadTo(f8, 0.0f, f8, -f2);
        } else {
            path4.rLineTo(f8, 0.0f);
            this.w.rLineTo(0.0f, -f2);
        }
        this.w.rLineTo(0.0f, -f6);
        this.w.close();
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        a aVar = this.A;
        if (aVar != null) {
            aVar.f = false;
            f();
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    public void onDraw(Canvas canvas) {
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        canvas.save();
        this.o.setColor(this.r);
        this.o.setStyle(Paint.Style.STROKE);
        this.o.setStrokeWidth((float) this.s);
        getPaint().setColor(getCurrentTextColor());
        int[] iArr = K;
        int length = getText().length();
        int i4 = 0;
        while (i4 < this.j) {
            boolean z6 = true;
            boolean z7 = isFocused() && length == i4;
            Paint paint = this.o;
            if (z7) {
                ColorStateList colorStateList = this.q;
                i2 = colorStateList != null ? colorStateList.getColorForState(iArr, this.r) : this.r;
            } else {
                i2 = this.r;
            }
            paint.setColor(i2);
            l(i4);
            i();
            canvas.save();
            if (this.i == 0) {
                m(i4);
                canvas.clipPath(this.w);
            }
            if (this.H != null) {
                float f = ((float) this.s) / 2.0f;
                this.H.setBounds(Math.round(this.u.left - f), Math.round(this.u.top - f), Math.round(this.u.right + f), Math.round(this.u.bottom + f));
                this.H.setState(z7 ? iArr : getDrawableState());
                this.H.draw(canvas);
            }
            canvas.restore();
            if (z7 && this.C) {
                PointF pointF = this.x;
                float f2 = pointF.x;
                float f3 = pointF.y - (this.D / 2.0f);
                int color = this.o.getColor();
                float strokeWidth = this.o.getStrokeWidth();
                this.o.setColor(this.F);
                this.o.setStrokeWidth((float) this.E);
                canvas.drawLine(f2, f3, f2, f3 + this.D, this.o);
                this.o.setColor(color);
                this.o.setStrokeWidth(strokeWidth);
            }
            int i5 = this.i;
            if (i5 == 0) {
                b(canvas, i4);
            } else if (i5 == 1 && (!this.I || i4 >= getText().length())) {
                if (this.n != 0 || (i3 = this.j) <= 1) {
                    z4 = true;
                } else {
                    if (i4 == 0) {
                        z5 = true;
                    } else if (i4 == i3 - 1) {
                        z4 = false;
                    } else {
                        z5 = false;
                    }
                    z3 = z5;
                    z2 = false;
                    this.o.setStyle(Paint.Style.FILL);
                    this.o.setStrokeWidth(((float) this.s) / 10.0f);
                    float f4 = ((float) this.s) / 2.0f;
                    RectF rectF = this.v;
                    RectF rectF2 = this.u;
                    float f5 = rectF2.bottom;
                    rectF.set(rectF2.left - f4, f5 - f4, rectF2.right + f4, f5 + f4);
                    RectF rectF3 = this.v;
                    float f6 = (float) this.m;
                    n(rectF3, f6, f6, z3, z2);
                    canvas.drawPath(this.w, this.o);
                }
                z3 = z4;
                z2 = true;
                this.o.setStyle(Paint.Style.FILL);
                this.o.setStrokeWidth(((float) this.s) / 10.0f);
                float f42 = ((float) this.s) / 2.0f;
                RectF rectF4 = this.v;
                RectF rectF22 = this.u;
                float f52 = rectF22.bottom;
                rectF4.set(rectF22.left - f42, f52 - f42, rectF22.right + f42, f52 + f42);
                RectF rectF32 = this.v;
                float f62 = (float) this.m;
                n(rectF32, f62, f62, z3, z2);
                canvas.drawPath(this.w, this.o);
            }
            if (getText().length() > i4) {
                int inputType = getInputType() & 4095;
                if (!(inputType == 129 || inputType == 225 || inputType == 18)) {
                    z6 = false;
                }
                if (z6) {
                    Paint d = d(i4);
                    PointF pointF2 = this.x;
                    canvas.drawCircle(pointF2.x, pointF2.y, d.getTextSize() / 2.0f, d);
                } else {
                    c(canvas, d(i4), getText(), i4);
                }
            } else if (!TextUtils.isEmpty(getHint()) && getHint().length() == this.j) {
                Paint d2 = d(i4);
                d2.setColor(getCurrentHintTextColor());
                c(canvas, d2, getHint(), i4);
            }
            i4++;
        }
        if (isFocused() && getText().length() != this.j && this.i == 0) {
            int length2 = getText().length();
            l(length2);
            i();
            m(length2);
            Paint paint2 = this.o;
            ColorStateList colorStateList2 = this.q;
            paint2.setColor(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.r) : this.r);
            b(canvas, length2);
        }
        canvas.restore();
    }

    public void onFocusChanged(boolean z2, int i2, Rect rect) {
        super.onFocusChanged(z2, i2, rect);
        if (z2) {
            g();
            f();
        }
    }

    public void onMeasure(int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        int i4 = this.l;
        if (mode != 1073741824) {
            int i5 = this.j;
            int i6 = (i5 * this.k) + ((i5 - 1) * this.n);
            AtomicInteger atomicInteger = l.a;
            size = i6 + getPaddingEnd() + getPaddingStart();
            if (this.n == 0) {
                size -= (this.j - 1) * this.s;
            }
        }
        if (mode2 != 1073741824) {
            size2 = getPaddingTop() + i4 + getPaddingBottom();
        }
        setMeasuredDimension(size, size2);
    }

    public void onScreenStateChanged(int i2) {
        a aVar;
        super.onScreenStateChanged(i2);
        if (i2 == 0) {
            h();
        } else if (i2 == 1 && (aVar = this.A) != null) {
            aVar.f = false;
            f();
        }
    }

    public void onSelectionChanged(int i2, int i3) {
        super.onSelectionChanged(i2, i3);
        if (i3 != getText().length()) {
            g();
        }
    }

    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        ValueAnimator valueAnimator;
        if (i2 != charSequence.length()) {
            g();
        }
        f();
        if (this.z) {
            if ((i4 - i3 > 0) && (valueAnimator = this.y) != null) {
                valueAnimator.end();
                this.y.start();
            }
        }
    }

    public void setAnimationEnable(boolean z2) {
        this.z = z2;
    }

    public void setCursorColor(int i2) {
        this.F = i2;
        if (isCursorVisible()) {
            e(true);
        }
    }

    public void setCursorVisible(boolean z2) {
        if (this.B != z2) {
            this.B = z2;
            e(z2);
            f();
        }
    }

    public void setCursorWidth(int i2) {
        this.E = i2;
        if (isCursorVisible()) {
            e(true);
        }
    }

    public void setHideLineWhenFilled(boolean z2) {
        this.I = z2;
    }

    public void setItemBackground(Drawable drawable) {
        this.G = 0;
        this.H = drawable;
        invalidate();
    }

    public void setItemBackgroundColor(int i2) {
        Drawable drawable = this.H;
        if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable.mutate()).setColor(i2);
            this.G = 0;
            return;
        }
        setItemBackground(new ColorDrawable(i2));
    }

    public void setItemBackgroundResources(int i2) {
        if (i2 == 0 || this.G == i2) {
            Drawable drawable = getResources().getDrawable(i2, getContext().getTheme());
            this.H = drawable;
            setItemBackground(drawable);
            this.G = i2;
        }
    }

    public void setItemCount(int i2) {
        this.j = i2;
        setMaxLength(i2);
        requestLayout();
    }

    public void setItemHeight(int i2) {
        this.l = i2;
        k();
        requestLayout();
    }

    public void setItemRadius(int i2) {
        this.m = i2;
        a();
        requestLayout();
    }

    public void setItemSpacing(int i2) {
        this.n = i2;
        requestLayout();
    }

    public void setItemWidth(int i2) {
        this.k = i2;
        a();
        requestLayout();
    }

    public void setLineColor(int i2) {
        this.q = ColorStateList.valueOf(i2);
        j();
    }

    public void setLineColor(ColorStateList colorStateList) {
        Objects.requireNonNull(colorStateList);
        this.q = colorStateList;
        j();
    }

    public void setLineWidth(int i2) {
        this.s = i2;
        a();
        requestLayout();
    }

    public void setTextSize(float f) {
        super.setTextSize(f);
        k();
    }

    public void setTextSize(int i2, float f) {
        super.setTextSize(i2, f);
        k();
    }

    public void setTypeface(Typeface typeface) {
        super.setTypeface(typeface);
        TextPaint textPaint = this.p;
        if (textPaint != null) {
            textPaint.set(getPaint());
        }
    }

    public void setTypeface(Typeface typeface, int i2) {
        super.setTypeface(typeface, i2);
    }
}
