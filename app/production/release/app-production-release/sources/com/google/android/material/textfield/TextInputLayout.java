package com.google.android.material.textfield;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.internal.CheckableImageButton;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import m0.h.a.c.w.j;
import m0.h.a.c.z.m;
import m0.h.a.c.z.n;
import s0.b.h.c0;
import s0.h.j.l;

public class TextInputLayout extends LinearLayout {
    public final TextView A;
    public int A0;
    public CharSequence B;
    public ColorStateList B0;
    public final TextView C;
    public int C0;
    public boolean D;
    public int D0;
    public CharSequence E;
    public int E0;
    public boolean F;
    public int F0;
    public m0.h.a.c.w.g G;
    public int G0;
    public m0.h.a.c.w.g H;
    public boolean H0;
    public j I;
    public final m0.h.a.c.r.c I0;
    public final int J;
    public boolean J0;
    public int K;
    public ValueAnimator K0;
    public final int L;
    public boolean L0;
    public int M;
    public boolean M0;
    public int N;
    public int O;
    public int P;
    public int Q;
    public final Rect R = new Rect();
    public final Rect S = new Rect();
    public final RectF T = new RectF();
    public Typeface U;
    public final CheckableImageButton V;
    public ColorStateList W;
    public boolean a0;
    public PorterDuff.Mode b0;
    public boolean c0;
    public Drawable d0;
    public int e0;
    public final FrameLayout f;
    public View.OnLongClickListener f0;
    public final LinearLayout g;
    public final LinkedHashSet<f> g0 = new LinkedHashSet<>();
    public final LinearLayout h;
    public int h0 = 0;
    public final FrameLayout i;
    public final SparseArray<m> i0;
    public EditText j;
    public final CheckableImageButton j0;
    public CharSequence k;
    public final LinkedHashSet<g> k0;
    public final n l = new n(this);
    public ColorStateList l0;
    public boolean m;

    /* renamed from: m0  reason: collision with root package name */
    public boolean f8m0;
    public int n;

    /* renamed from: n0  reason: collision with root package name */
    public PorterDuff.Mode f9n0;
    public boolean o;
    public boolean o0;
    public TextView p;
    public Drawable p0;
    public int q;

    /* renamed from: q0  reason: collision with root package name */
    public int f10q0;
    public int r;

    /* renamed from: r0  reason: collision with root package name */
    public Drawable f11r0;
    public CharSequence s;

    /* renamed from: s0  reason: collision with root package name */
    public View.OnLongClickListener f12s0;
    public boolean t;

    /* renamed from: t0  reason: collision with root package name */
    public View.OnLongClickListener f13t0;
    public TextView u;

    /* renamed from: u0  reason: collision with root package name */
    public final CheckableImageButton f14u0;
    public ColorStateList v;

    /* renamed from: v0  reason: collision with root package name */
    public ColorStateList f15v0;
    public int w;

    /* renamed from: w0  reason: collision with root package name */
    public ColorStateList f16w0;
    public ColorStateList x;

    /* renamed from: x0  reason: collision with root package name */
    public ColorStateList f17x0;
    public ColorStateList y;

    /* renamed from: y0  reason: collision with root package name */
    public int f18y0;
    public CharSequence z;

    /* renamed from: z0  reason: collision with root package name */
    public int f19z0;

    public class a implements TextWatcher {
        public a() {
        }

        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.A(!textInputLayout.M0, false);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.m) {
                textInputLayout2.v(editable.length());
            }
            TextInputLayout textInputLayout3 = TextInputLayout.this;
            if (textInputLayout3.t) {
                textInputLayout3.B(editable.length());
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        public void run() {
            TextInputLayout.this.j0.performClick();
            TextInputLayout.this.j0.jumpDrawablesToCurrentState();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        public void run() {
            TextInputLayout.this.j.requestLayout();
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.I0.o(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends s0.h.j.a {
        public final TextInputLayout d;

        public e(TextInputLayout textInputLayout) {
            this.d = textInputLayout;
        }

        @Override // s0.h.j.a
        public void d(View view, s0.h.j.v.b bVar) {
            this.a.onInitializeAccessibilityNodeInfo(view, bVar.a);
            EditText editText = this.d.getEditText();
            Editable text = editText != null ? editText.getText() : null;
            CharSequence hint = this.d.getHint();
            CharSequence helperText = this.d.getHelperText();
            CharSequence error = this.d.getError();
            int counterMaxLength = this.d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.d.getCounterOverflowDescription();
            boolean z = !TextUtils.isEmpty(text);
            boolean z2 = !TextUtils.isEmpty(hint);
            boolean z3 = !TextUtils.isEmpty(helperText);
            boolean z4 = !TextUtils.isEmpty(error);
            boolean z5 = z4 || !TextUtils.isEmpty(counterOverflowDescription);
            String charSequence = z2 ? hint.toString() : BuildConfig.FLAVOR;
            StringBuilder s = m0.b.a.a.a.s(charSequence);
            s.append(((z4 || z3) && !TextUtils.isEmpty(charSequence)) ? ", " : BuildConfig.FLAVOR);
            StringBuilder s2 = m0.b.a.a.a.s(s.toString());
            if (z4) {
                helperText = error;
            } else if (!z3) {
                helperText = BuildConfig.FLAVOR;
            }
            s2.append((Object) helperText);
            String sb = s2.toString();
            if (z) {
                bVar.a.setText(text);
            } else if (!TextUtils.isEmpty(sb)) {
                bVar.a.setText(sb);
            }
            if (!TextUtils.isEmpty(sb)) {
                int i = Build.VERSION.SDK_INT;
                if (i >= 26) {
                    bVar.k(sb);
                } else {
                    if (z) {
                        sb = ((Object) text) + ", " + sb;
                    }
                    bVar.a.setText(sb);
                }
                boolean z6 = !z;
                if (i >= 26) {
                    bVar.a.setShowingHintText(z6);
                } else {
                    bVar.h(4, z6);
                }
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            bVar.a.setMaxTextLength(counterMaxLength);
            if (z5) {
                if (!z4) {
                    error = counterOverflowDescription;
                }
                bVar.a.setError(error);
            }
        }
    }

    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    public interface g {
        void a(TextInputLayout textInputLayout, int i);
    }

    public static class h extends s0.j.a.a {
        public static final Parcelable.Creator<h> CREATOR = new a();
        public CharSequence h;
        public boolean i;

        public static class a implements Parcelable.ClassLoaderCreator<h> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new h[i];
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.h = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.i = parcel.readInt() != 1 ? false : true;
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder s = m0.b.a.a.a.s("TextInputLayout.SavedState{");
            s.append(Integer.toHexString(System.identityHashCode(this)));
            s.append(" error=");
            s.append((Object) this.h);
            s.append("}");
            return s.toString();
        }

        @Override // s0.j.a.a
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeParcelable(this.f, i2);
            TextUtils.writeToParcel(this.h, parcel, i2);
            parcel.writeInt(this.i ? 1 : 0);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:102:0x059f  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x052c  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x053b  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x054a  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x055b  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x056c  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x057d  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x058e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TextInputLayout(android.content.Context r31, android.util.AttributeSet r32) {
        /*
        // Method dump skipped, instructions count: 1502
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private m getEndIconDelegate() {
        m mVar = this.i0.get(this.h0);
        return mVar != null ? mVar : this.i0.get(0);
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        if (this.f14u0.getVisibility() == 0) {
            return this.f14u0;
        }
        if (!k() || !l()) {
            return null;
        }
        return this.j0;
    }

    public static void o(ViewGroup viewGroup, boolean z2) {
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            childAt.setEnabled(z2);
            if (childAt instanceof ViewGroup) {
                o((ViewGroup) childAt, z2);
            }
        }
    }

    public static void r(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        AtomicInteger atomicInteger = l.a;
        boolean hasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z2 = false;
        int i2 = 1;
        boolean z3 = onLongClickListener != null;
        if (hasOnClickListeners || z3) {
            z2 = true;
        }
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(hasOnClickListeners);
        checkableImageButton.setPressable(hasOnClickListeners);
        checkableImageButton.setLongClickable(z3);
        if (!z2) {
            i2 = 2;
        }
        checkableImageButton.setImportantForAccessibility(i2);
    }

    private void setEditText(EditText editText) {
        if (this.j == null) {
            if (this.h0 != 3 && !(editText instanceof TextInputEditText)) {
                Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
            }
            this.j = editText;
            m();
            setTextInputAccessibilityDelegate(new e(this));
            this.I0.q(this.j.getTypeface());
            m0.h.a.c.r.c cVar = this.I0;
            float textSize = this.j.getTextSize();
            if (cVar.i != textSize) {
                cVar.i = textSize;
                cVar.k();
            }
            int gravity = this.j.getGravity();
            this.I0.n((gravity & -113) | 48);
            m0.h.a.c.r.c cVar2 = this.I0;
            if (cVar2.g != gravity) {
                cVar2.g = gravity;
                cVar2.k();
            }
            this.j.addTextChangedListener(new a());
            if (this.f16w0 == null) {
                this.f16w0 = this.j.getHintTextColors();
            }
            if (this.D) {
                if (TextUtils.isEmpty(this.E)) {
                    CharSequence hint = this.j.getHint();
                    this.k = hint;
                    setHint(hint);
                    this.j.setHint((CharSequence) null);
                }
                this.F = true;
            }
            if (this.p != null) {
                v(this.j.getText().length());
            }
            y();
            this.l.b();
            this.g.bringToFront();
            this.h.bringToFront();
            this.i.bringToFront();
            this.f14u0.bringToFront();
            Iterator<f> it = this.g0.iterator();
            while (it.hasNext()) {
                it.next().a(this);
            }
            C();
            F();
            if (!isEnabled()) {
                editText.setEnabled(false);
            }
            A(false, true);
            return;
        }
        throw new IllegalArgumentException("We already have an EditText, can only have one");
    }

    private void setErrorIconVisible(boolean z2) {
        int i2 = 0;
        this.f14u0.setVisibility(z2 ? 0 : 8);
        FrameLayout frameLayout = this.i;
        if (z2) {
            i2 = 8;
        }
        frameLayout.setVisibility(i2);
        F();
        if (!k()) {
            x();
        }
    }

    private void setHintInternal(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.E)) {
            this.E = charSequence;
            m0.h.a.c.r.c cVar = this.I0;
            if (charSequence == null || !TextUtils.equals(cVar.w, charSequence)) {
                cVar.w = charSequence;
                cVar.x = null;
                Bitmap bitmap = cVar.z;
                if (bitmap != null) {
                    bitmap.recycle();
                    cVar.z = null;
                }
                cVar.k();
            }
            if (!this.H0) {
                n();
            }
        }
    }

    private void setPlaceholderTextEnabled(boolean z2) {
        if (this.t != z2) {
            if (z2) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
                this.u = appCompatTextView;
                appCompatTextView.setId(2131362458);
                TextView textView = this.u;
                AtomicInteger atomicInteger = l.a;
                textView.setAccessibilityLiveRegion(1);
                setPlaceholderTextAppearance(this.w);
                setPlaceholderTextColor(this.v);
                TextView textView2 = this.u;
                if (textView2 != null) {
                    this.f.addView(textView2);
                    this.u.setVisibility(0);
                }
            } else {
                TextView textView3 = this.u;
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
                this.u = null;
            }
            this.t = z2;
        }
    }

    public final void A(boolean z2, boolean z3) {
        m0.h.a.c.r.c cVar;
        ColorStateList colorStateList;
        TextView textView;
        boolean isEnabled = isEnabled();
        EditText editText = this.j;
        boolean z4 = editText != null && !TextUtils.isEmpty(editText.getText());
        EditText editText2 = this.j;
        boolean z5 = editText2 != null && editText2.hasFocus();
        boolean e2 = this.l.e();
        ColorStateList colorStateList2 = this.f16w0;
        if (colorStateList2 != null) {
            m0.h.a.c.r.c cVar2 = this.I0;
            if (cVar2.l != colorStateList2) {
                cVar2.l = colorStateList2;
                cVar2.k();
            }
            m0.h.a.c.r.c cVar3 = this.I0;
            ColorStateList colorStateList3 = this.f16w0;
            if (cVar3.k != colorStateList3) {
                cVar3.k = colorStateList3;
                cVar3.k();
            }
        }
        if (!isEnabled) {
            ColorStateList colorStateList4 = this.f16w0;
            int colorForState = colorStateList4 != null ? colorStateList4.getColorForState(new int[]{-16842910}, this.G0) : this.G0;
            this.I0.m(ColorStateList.valueOf(colorForState));
            m0.h.a.c.r.c cVar4 = this.I0;
            ColorStateList valueOf = ColorStateList.valueOf(colorForState);
            if (cVar4.k != valueOf) {
                cVar4.k = valueOf;
                cVar4.k();
            }
        } else if (e2) {
            m0.h.a.c.r.c cVar5 = this.I0;
            TextView textView2 = this.l.m;
            cVar5.m(textView2 != null ? textView2.getTextColors() : null);
        } else {
            if (this.o && (textView = this.p) != null) {
                cVar = this.I0;
                colorStateList = textView.getTextColors();
            } else if (z5 && (colorStateList = this.f17x0) != null) {
                cVar = this.I0;
            }
            cVar.m(colorStateList);
        }
        if (z4 || (isEnabled() && (z5 || e2))) {
            if (z3 || this.H0) {
                ValueAnimator valueAnimator = this.K0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.K0.cancel();
                }
                if (!z2 || !this.J0) {
                    this.I0.o(1.0f);
                } else {
                    b(1.0f);
                }
                this.H0 = false;
                if (h()) {
                    n();
                }
                t();
                D();
                G();
            }
        } else if (z3 || !this.H0) {
            ValueAnimator valueAnimator2 = this.K0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.K0.cancel();
            }
            if (!z2 || !this.J0) {
                this.I0.o(0.0f);
            } else {
                b(0.0f);
            }
            if (h() && (!((m0.h.a.c.z.g) this.G).E.isEmpty()) && h()) {
                ((m0.h.a.c.z.g) this.G).x(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.H0 = true;
            TextView textView3 = this.u;
            if (textView3 != null && this.t) {
                textView3.setText((CharSequence) null);
                this.u.setVisibility(4);
            }
            D();
            G();
        }
    }

    public final void B(int i2) {
        if (i2 != 0 || this.H0) {
            TextView textView = this.u;
            if (textView != null && this.t) {
                textView.setText((CharSequence) null);
                this.u.setVisibility(4);
                return;
            }
            return;
        }
        t();
    }

    public final void C() {
        if (this.j != null) {
            TextView textView = this.A;
            int i2 = 0;
            if (!(this.V.getVisibility() == 0)) {
                i2 = this.j.getPaddingLeft();
            }
            textView.setPadding(i2, this.j.getCompoundPaddingTop(), this.A.getCompoundPaddingRight(), this.j.getCompoundPaddingBottom());
        }
    }

    public final void D() {
        this.A.setVisibility((this.z == null || this.H0) ? 8 : 0);
        x();
    }

    public final void E(boolean z2, boolean z3) {
        int defaultColor = this.B0.getDefaultColor();
        int colorForState = this.B0.getColorForState(new int[]{16843623, 16842910}, defaultColor);
        int colorForState2 = this.B0.getColorForState(new int[]{16843518, 16842910}, defaultColor);
        if (z2) {
            this.P = colorForState2;
        } else if (z3) {
            this.P = colorForState;
        } else {
            this.P = defaultColor;
        }
    }

    public final void F() {
        if (this.j != null) {
            TextView textView = this.C;
            int paddingLeft = textView.getPaddingLeft();
            int paddingTop = this.j.getPaddingTop();
            int i2 = 0;
            if (!l()) {
                if (!(this.f14u0.getVisibility() == 0)) {
                    i2 = this.j.getPaddingRight();
                }
            }
            textView.setPadding(paddingLeft, paddingTop, i2, this.j.getPaddingBottom());
        }
    }

    public final void G() {
        int visibility = this.C.getVisibility();
        int i2 = 0;
        boolean z2 = this.B != null && !this.H0;
        TextView textView = this.C;
        if (!z2) {
            i2 = 8;
        }
        textView.setVisibility(i2);
        if (visibility != this.C.getVisibility()) {
            getEndIconDelegate().c(z2);
        }
        x();
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00e5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void H() {
        /*
        // Method dump skipped, instructions count: 259
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.H():void");
    }

    public void a(f fVar) {
        this.g0.add(fVar);
        if (this.j != null) {
            fVar.a(this);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof EditText) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = (layoutParams2.gravity & -113) | 16;
            this.f.addView(view, layoutParams2);
            this.f.setLayoutParams(layoutParams);
            z();
            setEditText((EditText) view);
            return;
        }
        super.addView(view, i2, layoutParams);
    }

    public void b(float f2) {
        if (this.I0.c != f2) {
            if (this.K0 == null) {
                ValueAnimator valueAnimator = new ValueAnimator();
                this.K0 = valueAnimator;
                valueAnimator.setInterpolator(m0.h.a.c.c.a.b);
                this.K0.setDuration(167L);
                this.K0.addUpdateListener(new d());
            }
            this.K0.setFloatValues(this.I0.c, f2);
            this.K0.start();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0063  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
        // Method dump skipped, instructions count: 126
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.c():void");
    }

    public final void d() {
        e(this.j0, this.f8m0, this.l0, this.o0, this.f9n0);
    }

    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i2) {
        EditText editText;
        if (this.k == null || (editText = this.j) == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i2);
            return;
        }
        boolean z2 = this.F;
        this.F = false;
        CharSequence hint = editText.getHint();
        this.j.setHint(this.k);
        try {
            super.dispatchProvideAutofillStructure(viewStructure, i2);
        } finally {
            this.j.setHint(hint);
            this.F = z2;
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.M0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.M0 = false;
    }

    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.D) {
            m0.h.a.c.r.c cVar = this.I0;
            Objects.requireNonNull(cVar);
            int save = canvas.save();
            if (cVar.x != null && cVar.b) {
                cVar.M.getLineLeft(0);
                cVar.E.setTextSize(cVar.B);
                float f2 = cVar.q;
                float f3 = cVar.r;
                float lineAscent = (float) cVar.M.getLineAscent(0);
                float f4 = cVar.A;
                if (f4 != 1.0f) {
                    canvas.scale(f4, f4, f2, f3);
                }
                canvas.translate(f2, f3 + lineAscent);
                cVar.M.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
        m0.h.a.c.w.g gVar = this.H;
        if (gVar != null) {
            Rect bounds = gVar.getBounds();
            bounds.top = bounds.bottom - this.M;
            this.H.draw(canvas);
        }
    }

    public void drawableStateChanged() {
        boolean z2;
        boolean z3;
        ColorStateList colorStateList;
        if (!this.L0) {
            boolean z4 = true;
            this.L0 = true;
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            m0.h.a.c.r.c cVar = this.I0;
            if (cVar != null) {
                cVar.C = drawableState;
                ColorStateList colorStateList2 = cVar.l;
                if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = cVar.k) != null && colorStateList.isStateful())) {
                    cVar.k();
                    z3 = true;
                } else {
                    z3 = false;
                }
                z2 = z3 | false;
            } else {
                z2 = false;
            }
            if (this.j != null) {
                AtomicInteger atomicInteger = l.a;
                if (!isLaidOut() || !isEnabled()) {
                    z4 = false;
                }
                A(z4, false);
            }
            y();
            H();
            if (z2) {
                invalidate();
            }
            this.L0 = false;
        }
    }

    public final void e(CheckableImageButton checkableImageButton, boolean z2, ColorStateList colorStateList, boolean z3, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z2 || z3)) {
            drawable = s0.h.b.c.d0(drawable).mutate();
            if (z2) {
                drawable.setTintList(colorStateList);
            }
            if (z3) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public final void f() {
        e(this.V, this.a0, this.W, this.c0, this.b0);
    }

    public final int g() {
        float f2;
        if (!this.D) {
            return 0;
        }
        int i2 = this.K;
        if (i2 == 0 || i2 == 1) {
            f2 = this.I0.f();
        } else if (i2 != 2) {
            return 0;
        } else {
            f2 = this.I0.f() / 2.0f;
        }
        return (int) f2;
    }

    public int getBaseline() {
        EditText editText = this.j;
        if (editText == null) {
            return super.getBaseline();
        }
        return g() + getPaddingTop() + editText.getBaseline();
    }

    public m0.h.a.c.w.g getBoxBackground() {
        int i2 = this.K;
        if (i2 == 1 || i2 == 2) {
            return this.G;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.Q;
    }

    public int getBoxBackgroundMode() {
        return this.K;
    }

    public float getBoxCornerRadiusBottomEnd() {
        m0.h.a.c.w.g gVar = this.G;
        return gVar.f.a.h.a(gVar.h());
    }

    public float getBoxCornerRadiusBottomStart() {
        m0.h.a.c.w.g gVar = this.G;
        return gVar.f.a.g.a(gVar.h());
    }

    public float getBoxCornerRadiusTopEnd() {
        m0.h.a.c.w.g gVar = this.G;
        return gVar.f.a.f.a(gVar.h());
    }

    public float getBoxCornerRadiusTopStart() {
        return this.G.l();
    }

    public int getBoxStrokeColor() {
        return this.A0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.B0;
    }

    public int getBoxStrokeWidth() {
        return this.N;
    }

    public int getBoxStrokeWidthFocused() {
        return this.O;
    }

    public int getCounterMaxLength() {
        return this.n;
    }

    public CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (!this.m || !this.o || (textView = this.p) == null) {
            return null;
        }
        return textView.getContentDescription();
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.x;
    }

    public ColorStateList getCounterTextColor() {
        return this.x;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f16w0;
    }

    public EditText getEditText() {
        return this.j;
    }

    public CharSequence getEndIconContentDescription() {
        return this.j0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.j0.getDrawable();
    }

    public int getEndIconMode() {
        return this.h0;
    }

    public CheckableImageButton getEndIconView() {
        return this.j0;
    }

    public CharSequence getError() {
        n nVar = this.l;
        if (nVar.l) {
            return nVar.k;
        }
        return null;
    }

    public CharSequence getErrorContentDescription() {
        return this.l.n;
    }

    public int getErrorCurrentTextColors() {
        return this.l.g();
    }

    public Drawable getErrorIconDrawable() {
        return this.f14u0.getDrawable();
    }

    public final int getErrorTextCurrentColor() {
        return this.l.g();
    }

    public CharSequence getHelperText() {
        n nVar = this.l;
        if (nVar.r) {
            return nVar.q;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        TextView textView = this.l.s;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.D) {
            return this.E;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.I0.f();
    }

    public final int getHintCurrentCollapsedTextColor() {
        return this.I0.g();
    }

    public ColorStateList getHintTextColor() {
        return this.f17x0;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.j0.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.j0.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.t) {
            return this.s;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.w;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.v;
    }

    public CharSequence getPrefixText() {
        return this.z;
    }

    public ColorStateList getPrefixTextColor() {
        return this.A.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.A;
    }

    public CharSequence getStartIconContentDescription() {
        return this.V.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.V.getDrawable();
    }

    public CharSequence getSuffixText() {
        return this.B;
    }

    public ColorStateList getSuffixTextColor() {
        return this.C.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.C;
    }

    public Typeface getTypeface() {
        return this.U;
    }

    public final boolean h() {
        return this.D && !TextUtils.isEmpty(this.E) && (this.G instanceof m0.h.a.c.z.g);
    }

    public final int i(int i2, boolean z2) {
        int compoundPaddingLeft = this.j.getCompoundPaddingLeft() + i2;
        return (this.z == null || z2) ? compoundPaddingLeft : (compoundPaddingLeft - this.A.getMeasuredWidth()) + this.A.getPaddingLeft();
    }

    public final int j(int i2, boolean z2) {
        int compoundPaddingRight = i2 - this.j.getCompoundPaddingRight();
        if (this.z == null || !z2) {
            return compoundPaddingRight;
        }
        return this.A.getPaddingRight() + this.A.getMeasuredWidth() + compoundPaddingRight;
    }

    public final boolean k() {
        return this.h0 != 0;
    }

    public boolean l() {
        return this.i.getVisibility() == 0 && this.j0.getVisibility() == 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m() {
        /*
        // Method dump skipped, instructions count: 121
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.m():void");
    }

    public final void n() {
        float f2;
        float f3;
        float f4;
        if (h()) {
            RectF rectF = this.T;
            m0.h.a.c.r.c cVar = this.I0;
            int width = this.j.getWidth();
            int gravity = this.j.getGravity();
            boolean c2 = cVar.c(cVar.w);
            cVar.y = c2;
            if (gravity == 17 || (gravity & 7) == 1) {
                f4 = ((float) width) / 2.0f;
                f3 = cVar.b() / 2.0f;
            } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5 ? !c2 : c2) {
                f4 = (float) cVar.e.right;
                f3 = cVar.b();
            } else {
                f2 = (float) cVar.e.left;
                rectF.left = f2;
                Rect rect = cVar.e;
                rectF.top = (float) rect.top;
                rectF.right = (gravity != 17 || (gravity & 7) == 1) ? (((float) width) / 2.0f) + (cVar.b() / 2.0f) : ((gravity & 8388613) == 8388613 || (gravity & 5) == 5 ? !cVar.y : cVar.y) ? (float) rect.right : cVar.b() + f2;
                float f5 = cVar.f() + ((float) cVar.e.top);
                rectF.bottom = f5;
                float f6 = rectF.left;
                float f7 = (float) this.J;
                rectF.left = f6 - f7;
                rectF.top -= f7;
                rectF.right += f7;
                rectF.bottom = f5 + f7;
                rectF.offset((float) (-getPaddingLeft()), (float) (-getPaddingTop()));
                m0.h.a.c.z.g gVar = (m0.h.a.c.z.g) this.G;
                Objects.requireNonNull(gVar);
                gVar.x(rectF.left, rectF.top, rectF.right, rectF.bottom);
            }
            f2 = f4 - f3;
            rectF.left = f2;
            Rect rect2 = cVar.e;
            rectF.top = (float) rect2.top;
            rectF.right = (gravity != 17 || (gravity & 7) == 1) ? (((float) width) / 2.0f) + (cVar.b() / 2.0f) : ((gravity & 8388613) == 8388613 || (gravity & 5) == 5 ? !cVar.y : cVar.y) ? (float) rect2.right : cVar.b() + f2;
            float f52 = cVar.f() + ((float) cVar.e.top);
            rectF.bottom = f52;
            float f62 = rectF.left;
            float f72 = (float) this.J;
            rectF.left = f62 - f72;
            rectF.top -= f72;
            rectF.right += f72;
            rectF.bottom = f52 + f72;
            rectF.offset((float) (-getPaddingLeft()), (float) (-getPaddingTop()));
            m0.h.a.c.z.g gVar2 = (m0.h.a.c.z.g) this.G;
            Objects.requireNonNull(gVar2);
            gVar2.x(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00d3  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0171  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onLayout(boolean r5, int r6, int r7, int r8, int r9) {
        /*
        // Method dump skipped, instructions count: 382
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.onLayout(boolean, int, int, int, int):void");
    }

    public void onMeasure(int i2, int i3) {
        EditText editText;
        int max;
        super.onMeasure(i2, i3);
        boolean z2 = false;
        if (this.j != null && this.j.getMeasuredHeight() < (max = Math.max(this.h.getMeasuredHeight(), this.g.getMeasuredHeight()))) {
            this.j.setMinimumHeight(max);
            z2 = true;
        }
        boolean x2 = x();
        if (z2 || x2) {
            this.j.post(new c());
        }
        if (this.u != null && (editText = this.j) != null) {
            this.u.setGravity(editText.getGravity());
            this.u.setPadding(this.j.getCompoundPaddingLeft(), this.j.getCompoundPaddingTop(), this.j.getCompoundPaddingRight(), this.j.getCompoundPaddingBottom());
        }
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.f);
        setError(hVar.h);
        if (hVar.i) {
            this.j0.post(new b());
        }
        requestLayout();
    }

    public Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        if (this.l.e()) {
            hVar.h = getError();
        }
        hVar.i = k() && this.j0.isChecked();
        return hVar;
    }

    public void p() {
        q(this.j0, this.l0);
    }

    public final void q(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() != null && colorStateList != null && colorStateList.isStateful()) {
            int[] drawableState = getDrawableState();
            int[] drawableState2 = checkableImageButton.getDrawableState();
            int length = drawableState.length;
            int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
            System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
            int colorForState = colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor());
            Drawable mutate = s0.h.b.c.d0(drawable).mutate();
            mutate.setTintList(ColorStateList.valueOf(colorForState));
            checkableImageButton.setImageDrawable(mutate);
        }
    }

    public void s(TextView textView, int i2) {
        boolean z2 = true;
        try {
            s0.h.b.c.W(textView, i2);
            if (Build.VERSION.SDK_INT < 23 || textView.getTextColors().getDefaultColor() != -65281) {
                z2 = false;
            }
        } catch (Exception unused) {
        }
        if (z2) {
            s0.h.b.c.W(textView, R.style.TextAppearance_AppCompat_Caption);
            textView.setTextColor(s0.h.c.a.b(getContext(), R.color.design_error));
        }
    }

    public void setBoxBackgroundColor(int i2) {
        if (this.Q != i2) {
            this.Q = i2;
            this.C0 = i2;
            this.E0 = i2;
            this.F0 = i2;
            c();
        }
    }

    public void setBoxBackgroundColorResource(int i2) {
        setBoxBackgroundColor(s0.h.c.a.b(getContext(), i2));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.C0 = defaultColor;
        this.Q = defaultColor;
        this.D0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.E0 = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        this.F0 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
        c();
    }

    public void setBoxBackgroundMode(int i2) {
        if (i2 != this.K) {
            this.K = i2;
            if (this.j != null) {
                m();
            }
        }
    }

    public void setBoxStrokeColor(int i2) {
        if (this.A0 != i2) {
            this.A0 = i2;
            H();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        int defaultColor;
        if (colorStateList.isStateful()) {
            this.f18y0 = colorStateList.getDefaultColor();
            this.G0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f19z0 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
            defaultColor = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        } else {
            if (this.A0 != colorStateList.getDefaultColor()) {
                defaultColor = colorStateList.getDefaultColor();
            }
            H();
        }
        this.A0 = defaultColor;
        H();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.B0 != colorStateList) {
            this.B0 = colorStateList;
            H();
        }
    }

    public void setBoxStrokeWidth(int i2) {
        this.N = i2;
        H();
    }

    public void setBoxStrokeWidthFocused(int i2) {
        this.O = i2;
        H();
    }

    public void setBoxStrokeWidthFocusedResource(int i2) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i2));
    }

    public void setBoxStrokeWidthResource(int i2) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i2));
    }

    public void setCounterEnabled(boolean z2) {
        if (this.m != z2) {
            if (z2) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
                this.p = appCompatTextView;
                appCompatTextView.setId(R.id.textinput_counter);
                Typeface typeface = this.U;
                if (typeface != null) {
                    this.p.setTypeface(typeface);
                }
                this.p.setMaxLines(1);
                this.l.a(this.p, 2);
                ((ViewGroup.MarginLayoutParams) this.p.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(2131166261));
                w();
                u();
            } else {
                this.l.i(this.p, 2);
                this.p = null;
            }
            this.m = z2;
        }
    }

    public void setCounterMaxLength(int i2) {
        if (this.n != i2) {
            if (i2 <= 0) {
                i2 = -1;
            }
            this.n = i2;
            if (this.m) {
                u();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i2) {
        if (this.q != i2) {
            this.q = i2;
            w();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.y != colorStateList) {
            this.y = colorStateList;
            w();
        }
    }

    public void setCounterTextAppearance(int i2) {
        if (this.r != i2) {
            this.r = i2;
            w();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.x != colorStateList) {
            this.x = colorStateList;
            w();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f16w0 = colorStateList;
        this.f17x0 = colorStateList;
        if (this.j != null) {
            A(false, false);
        }
    }

    public void setEnabled(boolean z2) {
        o(this, z2);
        super.setEnabled(z2);
    }

    public void setEndIconActivated(boolean z2) {
        this.j0.setActivated(z2);
    }

    public void setEndIconCheckable(boolean z2) {
        this.j0.setCheckable(z2);
    }

    public void setEndIconContentDescription(int i2) {
        setEndIconContentDescription(i2 != 0 ? getResources().getText(i2) : null);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.j0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(int i2) {
        setEndIconDrawable(i2 != 0 ? s0.b.d.a.a.b(getContext(), i2) : null);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.j0.setImageDrawable(drawable);
    }

    public void setEndIconMode(int i2) {
        int i3 = this.h0;
        this.h0 = i2;
        Iterator<g> it = this.k0.iterator();
        while (it.hasNext()) {
            it.next().a(this, i3);
        }
        setEndIconVisible(i2 != 0);
        if (getEndIconDelegate().b(this.K)) {
            getEndIconDelegate().a();
            d();
            return;
        }
        StringBuilder s2 = m0.b.a.a.a.s("The current box background mode ");
        s2.append(this.K);
        s2.append(" is not supported by the end icon mode ");
        s2.append(i2);
        throw new IllegalStateException(s2.toString());
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.j0;
        View.OnLongClickListener onLongClickListener = this.f12s0;
        checkableImageButton.setOnClickListener(onClickListener);
        r(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f12s0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.j0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        r(checkableImageButton, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.l0 != colorStateList) {
            this.l0 = colorStateList;
            this.f8m0 = true;
            d();
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.f9n0 != mode) {
            this.f9n0 = mode;
            this.o0 = true;
            d();
        }
    }

    public void setEndIconVisible(boolean z2) {
        if (l() != z2) {
            this.j0.setVisibility(z2 ? 0 : 8);
            F();
            x();
        }
    }

    public void setError(CharSequence charSequence) {
        if (!this.l.l) {
            if (!TextUtils.isEmpty(charSequence)) {
                setErrorEnabled(true);
            } else {
                return;
            }
        }
        if (!TextUtils.isEmpty(charSequence)) {
            n nVar = this.l;
            nVar.c();
            nVar.k = charSequence;
            nVar.m.setText(charSequence);
            int i2 = nVar.i;
            if (i2 != 1) {
                nVar.j = 1;
            }
            nVar.k(i2, nVar.j, nVar.j(nVar.m, charSequence));
            return;
        }
        this.l.h();
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        n nVar = this.l;
        nVar.n = charSequence;
        TextView textView = nVar.m;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z2) {
        n nVar = this.l;
        if (nVar.l != z2) {
            nVar.c();
            if (z2) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(nVar.a, null);
                nVar.m = appCompatTextView;
                appCompatTextView.setId(R.id.textinput_error);
                nVar.m.setTextAlignment(5);
                Typeface typeface = nVar.v;
                if (typeface != null) {
                    nVar.m.setTypeface(typeface);
                }
                int i2 = nVar.o;
                nVar.o = i2;
                TextView textView = nVar.m;
                if (textView != null) {
                    nVar.b.s(textView, i2);
                }
                ColorStateList colorStateList = nVar.p;
                nVar.p = colorStateList;
                TextView textView2 = nVar.m;
                if (!(textView2 == null || colorStateList == null)) {
                    textView2.setTextColor(colorStateList);
                }
                CharSequence charSequence = nVar.n;
                nVar.n = charSequence;
                TextView textView3 = nVar.m;
                if (textView3 != null) {
                    textView3.setContentDescription(charSequence);
                }
                nVar.m.setVisibility(4);
                TextView textView4 = nVar.m;
                AtomicInteger atomicInteger = l.a;
                textView4.setAccessibilityLiveRegion(1);
                nVar.a(nVar.m, 0);
            } else {
                nVar.h();
                nVar.i(nVar.m, 0);
                nVar.m = null;
                nVar.b.y();
                nVar.b.H();
            }
            nVar.l = z2;
        }
    }

    public void setErrorIconDrawable(int i2) {
        setErrorIconDrawable(i2 != 0 ? s0.b.d.a.a.b(getContext(), i2) : null);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f14u0.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.l.l);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.f14u0;
        View.OnLongClickListener onLongClickListener = this.f13t0;
        checkableImageButton.setOnClickListener(onClickListener);
        r(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f13t0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.f14u0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        r(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f15v0 = colorStateList;
        Drawable drawable = this.f14u0.getDrawable();
        if (drawable != null) {
            drawable = s0.h.b.c.d0(drawable).mutate();
            drawable.setTintList(colorStateList);
        }
        if (this.f14u0.getDrawable() != drawable) {
            this.f14u0.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f14u0.getDrawable();
        if (drawable != null) {
            drawable = s0.h.b.c.d0(drawable).mutate();
            drawable.setTintMode(mode);
        }
        if (this.f14u0.getDrawable() != drawable) {
            this.f14u0.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(int i2) {
        n nVar = this.l;
        nVar.o = i2;
        TextView textView = nVar.m;
        if (textView != null) {
            nVar.b.s(textView, i2);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        n nVar = this.l;
        nVar.p = colorStateList;
        TextView textView = nVar.m;
        if (textView != null && colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (!this.l.r) {
                setHelperTextEnabled(true);
            }
            n nVar = this.l;
            nVar.c();
            nVar.q = charSequence;
            nVar.s.setText(charSequence);
            int i2 = nVar.i;
            if (i2 != 2) {
                nVar.j = 2;
            }
            nVar.k(i2, nVar.j, nVar.j(nVar.s, charSequence));
        } else if (this.l.r) {
            setHelperTextEnabled(false);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        n nVar = this.l;
        nVar.u = colorStateList;
        TextView textView = nVar.s;
        if (textView != null && colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setHelperTextEnabled(boolean z2) {
        n nVar = this.l;
        if (nVar.r != z2) {
            nVar.c();
            if (z2) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(nVar.a, null);
                nVar.s = appCompatTextView;
                appCompatTextView.setId(2131362457);
                nVar.s.setTextAlignment(5);
                Typeface typeface = nVar.v;
                if (typeface != null) {
                    nVar.s.setTypeface(typeface);
                }
                nVar.s.setVisibility(4);
                TextView textView = nVar.s;
                AtomicInteger atomicInteger = l.a;
                textView.setAccessibilityLiveRegion(1);
                int i2 = nVar.t;
                nVar.t = i2;
                TextView textView2 = nVar.s;
                if (textView2 != null) {
                    s0.h.b.c.W(textView2, i2);
                }
                ColorStateList colorStateList = nVar.u;
                nVar.u = colorStateList;
                TextView textView3 = nVar.s;
                if (!(textView3 == null || colorStateList == null)) {
                    textView3.setTextColor(colorStateList);
                }
                nVar.a(nVar.s, 1);
            } else {
                nVar.c();
                int i3 = nVar.i;
                if (i3 == 2) {
                    nVar.j = 0;
                }
                nVar.k(i3, nVar.j, nVar.j(nVar.s, null));
                nVar.i(nVar.s, 1);
                nVar.s = null;
                nVar.b.y();
                nVar.b.H();
            }
            nVar.r = z2;
        }
    }

    public void setHelperTextTextAppearance(int i2) {
        n nVar = this.l;
        nVar.t = i2;
        TextView textView = nVar.s;
        if (textView != null) {
            s0.h.b.c.W(textView, i2);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.D) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z2) {
        this.J0 = z2;
    }

    public void setHintEnabled(boolean z2) {
        if (z2 != this.D) {
            this.D = z2;
            if (!z2) {
                this.F = false;
                if (!TextUtils.isEmpty(this.E) && TextUtils.isEmpty(this.j.getHint())) {
                    this.j.setHint(this.E);
                }
                setHintInternal(null);
            } else {
                CharSequence hint = this.j.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.E)) {
                        setHint(hint);
                    }
                    this.j.setHint((CharSequence) null);
                }
                this.F = true;
            }
            if (this.j != null) {
                z();
            }
        }
    }

    public void setHintTextAppearance(int i2) {
        m0.h.a.c.r.c cVar = this.I0;
        m0.h.a.c.t.b bVar = new m0.h.a.c.t.b(cVar.a.getContext(), i2);
        ColorStateList colorStateList = bVar.b;
        if (colorStateList != null) {
            cVar.l = colorStateList;
        }
        float f2 = bVar.a;
        if (f2 != 0.0f) {
            cVar.j = f2;
        }
        ColorStateList colorStateList2 = bVar.f;
        if (colorStateList2 != null) {
            cVar.L = colorStateList2;
        }
        cVar.J = bVar.g;
        cVar.K = bVar.h;
        cVar.I = bVar.i;
        m0.h.a.c.t.a aVar = cVar.v;
        if (aVar != null) {
            aVar.c = true;
        }
        m0.h.a.c.r.b bVar2 = new m0.h.a.c.r.b(cVar);
        bVar.a();
        cVar.v = new m0.h.a.c.t.a(bVar2, bVar.l);
        bVar.b(cVar.a.getContext(), cVar.v);
        cVar.k();
        this.f17x0 = this.I0.l;
        if (this.j != null) {
            A(false, false);
            z();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f17x0 != colorStateList) {
            if (this.f16w0 == null) {
                m0.h.a.c.r.c cVar = this.I0;
                if (cVar.l != colorStateList) {
                    cVar.l = colorStateList;
                    cVar.k();
                }
            }
            this.f17x0 = colorStateList;
            if (this.j != null) {
                A(false, false);
            }
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i2) {
        setPasswordVisibilityToggleContentDescription(i2 != 0 ? getResources().getText(i2) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.j0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i2) {
        setPasswordVisibilityToggleDrawable(i2 != 0 ? s0.b.d.a.a.b(getContext(), i2) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.j0.setImageDrawable(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z2) {
        if (z2 && this.h0 != 1) {
            setEndIconMode(1);
        } else if (!z2) {
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.l0 = colorStateList;
        this.f8m0 = true;
        d();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f9n0 = mode;
        this.o0 = true;
        d();
    }

    public void setPlaceholderText(CharSequence charSequence) {
        int i2 = 0;
        if (!this.t || !TextUtils.isEmpty(charSequence)) {
            if (!this.t) {
                setPlaceholderTextEnabled(true);
            }
            this.s = charSequence;
        } else {
            setPlaceholderTextEnabled(false);
        }
        EditText editText = this.j;
        if (editText != null) {
            i2 = editText.getText().length();
        }
        B(i2);
    }

    public void setPlaceholderTextAppearance(int i2) {
        this.w = i2;
        TextView textView = this.u;
        if (textView != null) {
            s0.h.b.c.W(textView, i2);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.v != colorStateList) {
            this.v = colorStateList;
            TextView textView = this.u;
            if (textView != null && colorStateList != null) {
                textView.setTextColor(colorStateList);
            }
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.z = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.A.setText(charSequence);
        D();
    }

    public void setPrefixTextAppearance(int i2) {
        s0.h.b.c.W(this.A, i2);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.A.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z2) {
        this.V.setCheckable(z2);
    }

    public void setStartIconContentDescription(int i2) {
        setStartIconContentDescription(i2 != 0 ? getResources().getText(i2) : null);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.V.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i2) {
        setStartIconDrawable(i2 != 0 ? s0.b.d.a.a.b(getContext(), i2) : null);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.V.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            f();
            return;
        }
        setStartIconVisible(false);
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        setStartIconContentDescription((CharSequence) null);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.V;
        View.OnLongClickListener onLongClickListener = this.f0;
        checkableImageButton.setOnClickListener(onClickListener);
        r(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.V;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        r(checkableImageButton, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        if (this.W != colorStateList) {
            this.W = colorStateList;
            this.a0 = true;
            f();
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        if (this.b0 != mode) {
            this.b0 = mode;
            this.c0 = true;
            f();
        }
    }

    public void setStartIconVisible(boolean z2) {
        int i2 = 0;
        if ((this.V.getVisibility() == 0) != z2) {
            CheckableImageButton checkableImageButton = this.V;
            if (!z2) {
                i2 = 8;
            }
            checkableImageButton.setVisibility(i2);
            C();
            x();
        }
    }

    public void setSuffixText(CharSequence charSequence) {
        this.B = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.C.setText(charSequence);
        G();
    }

    public void setSuffixTextAppearance(int i2) {
        s0.h.b.c.W(this.C, i2);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.C.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(e eVar) {
        EditText editText = this.j;
        if (editText != null) {
            l.q(editText, eVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.U) {
            this.U = typeface;
            this.I0.q(typeface);
            n nVar = this.l;
            if (typeface != nVar.v) {
                nVar.v = typeface;
                TextView textView = nVar.m;
                if (textView != null) {
                    textView.setTypeface(typeface);
                }
                TextView textView2 = nVar.s;
                if (textView2 != null) {
                    textView2.setTypeface(typeface);
                }
            }
            TextView textView3 = this.p;
            if (textView3 != null) {
                textView3.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        TextView textView = this.u;
        if (textView != null && this.t) {
            textView.setText(this.s);
            this.u.setVisibility(0);
            this.u.bringToFront();
        }
    }

    public final void u() {
        if (this.p != null) {
            EditText editText = this.j;
            v(editText == null ? 0 : editText.getText().length());
        }
    }

    public void v(int i2) {
        boolean z2 = this.o;
        int i3 = this.n;
        String str = null;
        if (i3 == -1) {
            this.p.setText(String.valueOf(i2));
            this.p.setContentDescription(null);
            this.o = false;
        } else {
            this.o = i2 > i3;
            Context context = getContext();
            this.p.setContentDescription(context.getString(this.o ? 2131886112 : 2131886111, Integer.valueOf(i2), Integer.valueOf(this.n)));
            if (z2 != this.o) {
                w();
            }
            s0.h.h.a c2 = s0.h.h.a.c();
            TextView textView = this.p;
            String string = getContext().getString(R.string.character_counter_pattern, Integer.valueOf(i2), Integer.valueOf(this.n));
            s0.h.h.c cVar = c2.c;
            if (string != null) {
                str = c2.d(string, cVar, true).toString();
            }
            textView.setText(str);
        }
        if (this.j != null && z2 != this.o) {
            A(false, false);
            H();
            y();
        }
    }

    public final void w() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.p;
        if (textView != null) {
            s(textView, this.o ? this.q : this.r);
            if (!this.o && (colorStateList2 = this.x) != null) {
                this.p.setTextColor(colorStateList2);
            }
            if (this.o && (colorStateList = this.y) != null) {
                this.p.setTextColor(colorStateList);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0104  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean x() {
        /*
        // Method dump skipped, instructions count: 295
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.x():boolean");
    }

    public void y() {
        Drawable background;
        TextView textView;
        int currentTextColor;
        EditText editText = this.j;
        if (editText != null && this.K == 0 && (background = editText.getBackground()) != null) {
            if (c0.a(background)) {
                background = background.mutate();
            }
            if (this.l.e()) {
                currentTextColor = this.l.g();
            } else if (!this.o || (textView = this.p) == null) {
                s0.h.b.c.i(background);
                this.j.refreshDrawableState();
                return;
            } else {
                currentTextColor = textView.getCurrentTextColor();
            }
            background.setColorFilter(s0.b.h.j.c(currentTextColor, PorterDuff.Mode.SRC_IN));
        }
    }

    public final void z() {
        if (this.K != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f.getLayoutParams();
            int g2 = g();
            if (g2 != layoutParams.topMargin) {
                layoutParams.topMargin = g2;
                this.f.requestLayout();
            }
        }
    }
}
