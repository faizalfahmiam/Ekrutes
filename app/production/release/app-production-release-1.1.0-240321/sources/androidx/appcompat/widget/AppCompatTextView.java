package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import u0.b.a;
import u0.b.h.q0;
import u0.b.h.s0;
import u0.b.h.t0;
import u0.b.h.w;
import u0.b.h.x;
import u0.h.b.c;
import u0.h.d.d;
import u0.h.d.k;
import u0.h.h.b;
import u0.h.k.b;
import u0.h.k.e;

public class AppCompatTextView extends TextView implements e, b {
    public final u0.b.h.e f;
    public final x g;
    public final w h;
    public Future<u0.h.h.b> i;

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AppCompatTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        s0.a(context);
        q0.a(this, getContext());
        u0.b.h.e eVar = new u0.b.h.e(this);
        this.f = eVar;
        eVar.d(attributeSet, i2);
        x xVar = new x(this);
        this.g = xVar;
        xVar.e(attributeSet, i2);
        xVar.b();
        this.h = new w(this);
    }

    public void drawableStateChanged() {
        super.drawableStateChanged();
        u0.b.h.e eVar = this.f;
        if (eVar != null) {
            eVar.a();
        }
        x xVar = this.g;
        if (xVar != null) {
            xVar.b();
        }
    }

    public int getAutoSizeMaxTextSize() {
        if (b.a) {
            return super.getAutoSizeMaxTextSize();
        }
        x xVar = this.g;
        if (xVar != null) {
            return Math.round(xVar.i.e);
        }
        return -1;
    }

    public int getAutoSizeMinTextSize() {
        if (b.a) {
            return super.getAutoSizeMinTextSize();
        }
        x xVar = this.g;
        if (xVar != null) {
            return Math.round(xVar.i.d);
        }
        return -1;
    }

    public int getAutoSizeStepGranularity() {
        if (b.a) {
            return super.getAutoSizeStepGranularity();
        }
        x xVar = this.g;
        if (xVar != null) {
            return Math.round(xVar.i.c);
        }
        return -1;
    }

    public int[] getAutoSizeTextAvailableSizes() {
        if (b.a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        x xVar = this.g;
        return xVar != null ? xVar.i.f : new int[0];
    }

    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (b.a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        x xVar = this.g;
        if (xVar != null) {
            return xVar.i.a;
        }
        return 0;
    }

    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public ColorStateList getSupportBackgroundTintList() {
        u0.b.h.e eVar = this.f;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        u0.b.h.e eVar = this.f;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        t0 t0Var = this.g.h;
        if (t0Var != null) {
            return t0Var.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        t0 t0Var = this.g.h;
        if (t0Var != null) {
            return t0Var.b;
        }
        return null;
    }

    public CharSequence getText() {
        Future<u0.h.h.b> future = this.i;
        if (future != null) {
            try {
                this.i = null;
                c.W(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    public TextClassifier getTextClassifier() {
        w wVar;
        return (Build.VERSION.SDK_INT >= 28 || (wVar = this.h) == null) ? super.getTextClassifier() : wVar.a();
    }

    public b.a getTextMetricsParamsCompat() {
        return c.E(this);
    }

    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        a.b(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
    }

    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        x xVar = this.g;
        if (xVar != null && !u0.h.k.b.a) {
            xVar.i.a();
        }
    }

    public void onMeasure(int i2, int i3) {
        Future<u0.h.h.b> future = this.i;
        if (future != null) {
            try {
                this.i = null;
                c.W(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i2, i3);
    }

    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        super.onTextChanged(charSequence, i2, i3, i4);
        x xVar = this.g;
        if (xVar != null && !u0.h.k.b.a && xVar.d()) {
            this.g.i.a();
        }
    }

    public void setAutoSizeTextTypeUniformWithConfiguration(int i2, int i3, int i4, int i5) {
        if (u0.h.k.b.a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i2, i3, i4, i5);
            return;
        }
        x xVar = this.g;
        if (xVar != null) {
            xVar.g(i2, i3, i4, i5);
        }
    }

    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i2) {
        if (u0.h.k.b.a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i2);
            return;
        }
        x xVar = this.g;
        if (xVar != null) {
            xVar.h(iArr, i2);
        }
    }

    public void setAutoSizeTextTypeWithDefaults(int i2) {
        if (u0.h.k.b.a) {
            super.setAutoSizeTextTypeWithDefaults(i2);
            return;
        }
        x xVar = this.g;
        if (xVar != null) {
            xVar.i(i2);
        }
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        u0.b.h.e eVar = this.f;
        if (eVar != null) {
            eVar.e();
        }
    }

    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        u0.b.h.e eVar = this.f;
        if (eVar != null) {
            eVar.f(i2);
        }
    }

    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        x xVar = this.g;
        if (xVar != null) {
            xVar.b();
        }
    }

    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        x xVar = this.g;
        if (xVar != null) {
            xVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i2, int i3, int i4, int i5) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable b = i2 != 0 ? u0.b.d.a.a.b(context, i2) : null;
        Drawable b2 = i3 != 0 ? u0.b.d.a.a.b(context, i3) : null;
        Drawable b3 = i4 != 0 ? u0.b.d.a.a.b(context, i4) : null;
        if (i5 != 0) {
            drawable = u0.b.d.a.a.b(context, i5);
        }
        setCompoundDrawablesRelativeWithIntrinsicBounds(b, b2, b3, drawable);
        x xVar = this.g;
        if (xVar != null) {
            xVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i2, int i3, int i4, int i5) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable b = i2 != 0 ? u0.b.d.a.a.b(context, i2) : null;
        Drawable b2 = i3 != 0 ? u0.b.d.a.a.b(context, i3) : null;
        Drawable b3 = i4 != 0 ? u0.b.d.a.a.b(context, i4) : null;
        if (i5 != 0) {
            drawable = u0.b.d.a.a.b(context, i5);
        }
        setCompoundDrawablesWithIntrinsicBounds(b, b2, b3, drawable);
        x xVar = this.g;
        if (xVar != null) {
            xVar.b();
        }
    }

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(c.f0(this, callback));
    }

    public void setFirstBaselineToTopHeight(int i2) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setFirstBaselineToTopHeight(i2);
        } else {
            c.R(this, i2);
        }
    }

    public void setLastBaselineToBottomHeight(int i2) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setLastBaselineToBottomHeight(i2);
        } else {
            c.S(this, i2);
        }
    }

    public void setLineHeight(int i2) {
        c.U(this, i2);
    }

    public void setPrecomputedText(u0.h.h.b bVar) {
        c.W(this, bVar);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        u0.b.h.e eVar = this.f;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        u0.b.h.e eVar = this.f;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // u0.h.k.e
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.g.j(colorStateList);
        this.g.b();
    }

    @Override // u0.h.k.e
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.g.k(mode);
        this.g.b();
    }

    public void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        x xVar = this.g;
        if (xVar != null) {
            xVar.f(context, i2);
        }
    }

    public void setTextClassifier(TextClassifier textClassifier) {
        w wVar;
        if (Build.VERSION.SDK_INT >= 28 || (wVar = this.h) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            wVar.b = textClassifier;
        }
    }

    public void setTextFuture(Future<u0.h.h.b> future) {
        this.i = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(b.a aVar) {
        int i2 = Build.VERSION.SDK_INT;
        TextDirectionHeuristic textDirectionHeuristic = aVar.b;
        int i3 = 1;
        if (!(textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_RTL || textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
                i3 = 2;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
                i3 = 3;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
                i3 = 4;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
                i3 = 5;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_LTR) {
                i3 = 6;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_RTL) {
                i3 = 7;
            }
        }
        setTextDirection(i3);
        if (i2 < 23) {
            float textScaleX = aVar.a.getTextScaleX();
            getPaint().set(aVar.a);
            if (textScaleX == getTextScaleX()) {
                setTextScaleX((textScaleX / 2.0f) + 1.0f);
            }
            setTextScaleX(textScaleX);
            return;
        }
        getPaint().set(aVar.a);
        setBreakStrategy(aVar.c);
        setHyphenationFrequency(aVar.d);
    }

    public void setTextSize(int i2, float f2) {
        boolean z = u0.h.k.b.a;
        if (z) {
            super.setTextSize(i2, f2);
            return;
        }
        x xVar = this.g;
        if (xVar != null && !z && !xVar.d()) {
            xVar.i.f(i2, f2);
        }
    }

    public void setTypeface(Typeface typeface, int i2) {
        Typeface typeface2;
        if (typeface == null || i2 <= 0) {
            typeface2 = null;
        } else {
            Context context = getContext();
            k kVar = d.a;
            if (context != null) {
                typeface2 = Typeface.create(typeface, i2);
            } else {
                throw new IllegalArgumentException("Context cannot be null");
            }
        }
        if (typeface2 != null) {
            typeface = typeface2;
        }
        super.setTypeface(typeface, i2);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        x xVar = this.g;
        if (xVar != null) {
            xVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        x xVar = this.g;
        if (xVar != null) {
            xVar.b();
        }
    }
}
