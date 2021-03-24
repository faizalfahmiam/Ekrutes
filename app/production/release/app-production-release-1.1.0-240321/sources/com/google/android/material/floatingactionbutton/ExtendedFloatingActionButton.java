package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.karumi.dexter.R;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import o0.h.a.c.q.m;
import o0.h.a.c.r.j;
import u0.h.j.l;

public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.b {
    public static final Property<View, Float> D = new a(Float.class, "width");
    public static final Property<View, Float> E = new b(Float.class, "height");
    public final m A;
    public final CoordinatorLayout.c<ExtendedFloatingActionButton> B;
    public boolean C;
    public int v = 0;
    public final o0.h.a.c.q.a w;
    public final m x;
    public final m y;
    public final m z;

    public static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.c<T> {
        public Rect a;
        public boolean b;
        public boolean c;

        public ExtendedFloatingActionButtonBehavior() {
            this.b = false;
            this.c = true;
        }

        public ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o0.h.a.c.b.g);
            this.b = obtainStyledAttributes.getBoolean(0, false);
            this.c = obtainStyledAttributes.getBoolean(1, true);
            obtainStyledAttributes.recycle();
        }

        public final boolean B(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) extendedFloatingActionButton.getLayoutParams();
            if ((this.b || this.c) && fVar.f == view.getId()) {
                return true;
            }
            return false;
        }

        public final boolean C(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            m mVar;
            m mVar2;
            if (!B(appBarLayout, extendedFloatingActionButton)) {
                return false;
            }
            if (this.a == null) {
                this.a = new Rect();
            }
            Rect rect = this.a;
            o0.h.a.c.r.d.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                if (this.c) {
                    mVar2 = extendedFloatingActionButton.x;
                } else {
                    mVar2 = extendedFloatingActionButton.A;
                }
                ExtendedFloatingActionButton.e(extendedFloatingActionButton, mVar2);
                return true;
            }
            if (this.c) {
                mVar = extendedFloatingActionButton.y;
            } else {
                mVar = extendedFloatingActionButton.z;
            }
            ExtendedFloatingActionButton.e(extendedFloatingActionButton, mVar);
            return true;
        }

        public final boolean D(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            m mVar;
            m mVar2;
            if (!B(view, extendedFloatingActionButton)) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                if (this.c) {
                    mVar2 = extendedFloatingActionButton.x;
                } else {
                    mVar2 = extendedFloatingActionButton.A;
                }
                ExtendedFloatingActionButton.e(extendedFloatingActionButton, mVar2);
                return true;
            }
            if (this.c) {
                mVar = extendedFloatingActionButton.y;
            } else {
                mVar = extendedFloatingActionButton.z;
            }
            ExtendedFloatingActionButton.e(extendedFloatingActionButton, mVar);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean a(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void f(CoordinatorLayout.f fVar) {
            if (fVar.h == 0) {
                fVar.h = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean g(CoordinatorLayout coordinatorLayout, View view, View view2) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                C(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.f ? ((CoordinatorLayout.f) layoutParams).a instanceof BottomSheetBehavior : false) {
                    D(view2, extendedFloatingActionButton);
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean k(CoordinatorLayout coordinatorLayout, View view, int i) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            List<View> e = coordinatorLayout.e(extendedFloatingActionButton);
            int size = e.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view2 = e.get(i2);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof CoordinatorLayout.f ? ((CoordinatorLayout.f) layoutParams).a instanceof BottomSheetBehavior : false) && D(view2, extendedFloatingActionButton)) {
                        break;
                    }
                } else if (C(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.r(extendedFloatingActionButton, i);
            return true;
        }
    }

    public static class a extends Property<View, Float> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // android.util.Property
        public Float get(View view) {
            return Float.valueOf((float) view.getLayoutParams().width);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // android.util.Property
        public void set(View view, Float f) {
            View view2 = view;
            view2.getLayoutParams().width = f.intValue();
            view2.requestLayout();
        }
    }

    public static class b extends Property<View, Float> {
        public b(Class cls, String str) {
            super(cls, str);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // android.util.Property
        public Float get(View view) {
            return Float.valueOf((float) view.getLayoutParams().height);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // android.util.Property
        public void set(View view, Float f) {
            View view2 = view;
            view2.getLayoutParams().height = f.intValue();
            view2.requestLayout();
        }
    }

    public class c extends o0.h.a.c.q.b {
        public final g g;
        public final boolean h;

        public c(o0.h.a.c.q.a aVar, g gVar, boolean z) {
            super(ExtendedFloatingActionButton.this, aVar);
            this.g = gVar;
            this.h = z;
        }

        @Override // o0.h.a.c.q.m, o0.h.a.c.q.b
        public void a() {
            super.a();
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(false);
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = this.g.a().width;
                layoutParams.height = this.g.a().height;
            }
        }

        @Override // o0.h.a.c.q.m
        public int c() {
            return R.animator.mtrl_extended_fab_change_size_motion_spec;
        }

        @Override // o0.h.a.c.q.m
        public void d() {
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.C = this.h;
            ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = this.g.a().width;
                layoutParams.height = this.g.a().height;
                ExtendedFloatingActionButton.this.requestLayout();
            }
        }

        @Override // o0.h.a.c.q.m, o0.h.a.c.q.b
        public AnimatorSet e() {
            o0.h.a.c.c.g i2 = i();
            if (i2.g("width")) {
                PropertyValuesHolder[] e = i2.e("width");
                e[0].setFloatValues((float) ExtendedFloatingActionButton.this.getWidth(), (float) this.g.getWidth());
                i2.b.put("width", e);
            }
            if (i2.g("height")) {
                PropertyValuesHolder[] e2 = i2.e("height");
                e2[0].setFloatValues((float) ExtendedFloatingActionButton.this.getHeight(), (float) this.g.getHeight());
                i2.b.put("height", e2);
            }
            return h(i2);
        }

        @Override // o0.h.a.c.q.m
        public void f(e eVar) {
            if (eVar != null) {
                boolean z = this.h;
                throw null;
            }
        }

        @Override // o0.h.a.c.q.m
        public boolean g() {
            boolean z = this.h;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            return z == extendedFloatingActionButton.C || extendedFloatingActionButton.getIcon() == null || TextUtils.isEmpty(ExtendedFloatingActionButton.this.getText());
        }

        @Override // o0.h.a.c.q.m, o0.h.a.c.q.b
        public void onAnimationStart(Animator animator) {
            o0.h.a.c.q.a aVar = this.d;
            Animator animator2 = aVar.a;
            if (animator2 != null) {
                animator2.cancel();
            }
            aVar.a = animator;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.C = this.h;
            extendedFloatingActionButton.setHorizontallyScrolling(true);
        }
    }

    public class d extends o0.h.a.c.q.b {
        public boolean g;

        public d(o0.h.a.c.q.a aVar) {
            super(ExtendedFloatingActionButton.this, aVar);
        }

        @Override // o0.h.a.c.q.m, o0.h.a.c.q.b
        public void a() {
            super.a();
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.v = 0;
            if (!this.g) {
                extendedFloatingActionButton.setVisibility(8);
            }
        }

        @Override // o0.h.a.c.q.m, o0.h.a.c.q.b
        public void b() {
            this.d.a = null;
            this.g = true;
        }

        @Override // o0.h.a.c.q.m
        public int c() {
            return R.animator.mtrl_extended_fab_hide_motion_spec;
        }

        @Override // o0.h.a.c.q.m
        public void d() {
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // o0.h.a.c.q.m
        public void f(e eVar) {
            if (eVar != null) {
                throw null;
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:5:0x0014 A[ORIG_RETURN, RETURN, SYNTHETIC] */
        @Override // o0.h.a.c.q.m
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean g() {
            /*
                r4 = this;
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.this
                android.util.Property<android.view.View, java.lang.Float> r1 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.D
                int r1 = r0.getVisibility()
                r2 = 0
                int r0 = r0.v
                r3 = 1
                if (r1 != 0) goto L_0x0011
                if (r0 != r3) goto L_0x0015
                goto L_0x0014
            L_0x0011:
                r1 = 2
                if (r0 == r1) goto L_0x0015
            L_0x0014:
                r2 = 1
            L_0x0015:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.d.g():boolean");
        }

        @Override // o0.h.a.c.q.m, o0.h.a.c.q.b
        public void onAnimationStart(Animator animator) {
            o0.h.a.c.q.a aVar = this.d;
            Animator animator2 = aVar.a;
            if (animator2 != null) {
                animator2.cancel();
            }
            aVar.a = animator;
            this.g = false;
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.v = 1;
        }
    }

    public static abstract class e {
    }

    public class f extends o0.h.a.c.q.b {
        public f(o0.h.a.c.q.a aVar) {
            super(ExtendedFloatingActionButton.this, aVar);
        }

        @Override // o0.h.a.c.q.m, o0.h.a.c.q.b
        public void a() {
            super.a();
            ExtendedFloatingActionButton.this.v = 0;
        }

        @Override // o0.h.a.c.q.m
        public int c() {
            return R.animator.mtrl_extended_fab_show_motion_spec;
        }

        @Override // o0.h.a.c.q.m
        public void d() {
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.setAlpha(1.0f);
            ExtendedFloatingActionButton.this.setScaleY(1.0f);
            ExtendedFloatingActionButton.this.setScaleX(1.0f);
        }

        @Override // o0.h.a.c.q.m
        public void f(e eVar) {
            if (eVar != null) {
                throw null;
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:5:0x0014 A[ORIG_RETURN, RETURN, SYNTHETIC] */
        @Override // o0.h.a.c.q.m
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean g() {
            /*
                r4 = this;
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.this
                android.util.Property<android.view.View, java.lang.Float> r1 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.D
                int r1 = r0.getVisibility()
                r2 = 0
                int r0 = r0.v
                r3 = 1
                if (r1 == 0) goto L_0x0012
                r1 = 2
                if (r0 != r1) goto L_0x0015
                goto L_0x0014
            L_0x0012:
                if (r0 == r3) goto L_0x0015
            L_0x0014:
                r2 = 1
            L_0x0015:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.f.g():boolean");
        }

        @Override // o0.h.a.c.q.m, o0.h.a.c.q.b
        public void onAnimationStart(Animator animator) {
            o0.h.a.c.q.a aVar = this.d;
            Animator animator2 = aVar.a;
            if (animator2 != null) {
                animator2.cancel();
            }
            aVar.a = animator;
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.v = 2;
        }
    }

    public interface g {
        ViewGroup.LayoutParams a();

        int getHeight();

        int getWidth();
    }

    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet) {
        super(o0.h.a.c.a0.a.a.a(context, attributeSet, R.attr.extendedFloatingActionButtonStyle, 2131952276), attributeSet, R.attr.extendedFloatingActionButtonStyle);
        o0.h.a.c.q.a aVar = new o0.h.a.c.q.a();
        this.w = aVar;
        f fVar = new f(aVar);
        this.z = fVar;
        d dVar = new d(aVar);
        this.A = dVar;
        this.C = true;
        Context context2 = getContext();
        this.B = new ExtendedFloatingActionButtonBehavior(context2, attributeSet);
        TypedArray d2 = j.d(context2, attributeSet, o0.h.a.c.b.f, R.attr.extendedFloatingActionButtonStyle, 2131952276, new int[0]);
        o0.h.a.c.c.g a2 = o0.h.a.c.c.g.a(context2, d2, 3);
        o0.h.a.c.c.g a3 = o0.h.a.c.c.g.a(context2, d2, 2);
        o0.h.a.c.c.g a4 = o0.h.a.c.c.g.a(context2, d2, 1);
        o0.h.a.c.c.g a5 = o0.h.a.c.c.g.a(context2, d2, 4);
        o0.h.a.c.q.a aVar2 = new o0.h.a.c.q.a();
        c cVar = new c(aVar2, new o0.h.a.c.q.c(this), true);
        this.y = cVar;
        c cVar2 = new c(aVar2, new o0.h.a.c.q.d(this), false);
        this.x = cVar2;
        fVar.f = a2;
        dVar.f = a3;
        cVar.f = a4;
        cVar2.f = a5;
        d2.recycle();
        setShapeAppearanceModel(o0.h.a.c.w.j.b(context2, attributeSet, R.attr.extendedFloatingActionButtonStyle, 2131952276, o0.h.a.c.w.j.m).a());
    }

    public static void e(ExtendedFloatingActionButton extendedFloatingActionButton, m mVar) {
        Objects.requireNonNull(extendedFloatingActionButton);
        if (!mVar.g()) {
            AtomicInteger atomicInteger = l.a;
            if (!(extendedFloatingActionButton.isLaidOut() && !extendedFloatingActionButton.isInEditMode())) {
                mVar.d();
                mVar.f(null);
                return;
            }
            extendedFloatingActionButton.measure(0, 0);
            AnimatorSet e2 = mVar.e();
            e2.addListener(new o0.h.a.c.q.e(extendedFloatingActionButton, mVar));
            for (Animator.AnimatorListener animatorListener : ((o0.h.a.c.q.b) mVar).c) {
                e2.addListener(animatorListener);
            }
            e2.start();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<ExtendedFloatingActionButton> getBehavior() {
        return this.B;
    }

    public int getCollapsedSize() {
        AtomicInteger atomicInteger = l.a;
        return getIconSize() + (Math.min(getPaddingStart(), getPaddingEnd()) * 2);
    }

    public o0.h.a.c.c.g getExtendMotionSpec() {
        return ((o0.h.a.c.q.b) this.y).f;
    }

    public o0.h.a.c.c.g getHideMotionSpec() {
        return ((o0.h.a.c.q.b) this.A).f;
    }

    public o0.h.a.c.c.g getShowMotionSpec() {
        return ((o0.h.a.c.q.b) this.z).f;
    }

    public o0.h.a.c.c.g getShrinkMotionSpec() {
        return ((o0.h.a.c.q.b) this.x).f;
    }

    @Override // com.google.android.material.button.MaterialButton
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.C && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.C = false;
            this.x.d();
        }
    }

    public void setExtendMotionSpec(o0.h.a.c.c.g gVar) {
        ((o0.h.a.c.q.b) this.y).f = gVar;
    }

    public void setExtendMotionSpecResource(int i) {
        setExtendMotionSpec(o0.h.a.c.c.g.b(getContext(), i));
    }

    public void setExtended(boolean z2) {
        if (this.C != z2) {
            m mVar = z2 ? this.y : this.x;
            if (!mVar.g()) {
                mVar.d();
            }
        }
    }

    public void setHideMotionSpec(o0.h.a.c.c.g gVar) {
        ((o0.h.a.c.q.b) this.A).f = gVar;
    }

    public void setHideMotionSpecResource(int i) {
        setHideMotionSpec(o0.h.a.c.c.g.b(getContext(), i));
    }

    public void setShowMotionSpec(o0.h.a.c.c.g gVar) {
        ((o0.h.a.c.q.b) this.z).f = gVar;
    }

    public void setShowMotionSpecResource(int i) {
        setShowMotionSpec(o0.h.a.c.c.g.b(getContext(), i));
    }

    public void setShrinkMotionSpec(o0.h.a.c.c.g gVar) {
        ((o0.h.a.c.q.b) this.x).f = gVar;
    }

    public void setShrinkMotionSpecResource(int i) {
        setShrinkMotionSpec(o0.h.a.c.c.g.b(getContext(), i));
    }
}
