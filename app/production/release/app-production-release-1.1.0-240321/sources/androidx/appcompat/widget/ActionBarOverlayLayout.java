package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.R;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import u0.b.g.i.m;
import u0.b.h.a0;
import u0.b.h.b0;
import u0.h.j.g;
import u0.h.j.h;
import u0.h.j.i;
import u0.h.j.l;
import u0.h.j.u;

@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements a0, g, h {
    public static final int[] K = {R.attr.actionBarSize, 16842841};
    public u A;
    public u B;
    public u C;
    public d D;
    public OverScroller E;
    public ViewPropertyAnimator F;
    public final AnimatorListenerAdapter G;
    public final Runnable H;
    public final Runnable I;
    public final i J;
    public int f;
    public int g = 0;
    public ContentFrameLayout h;
    public ActionBarContainer i;
    public b0 j;
    public Drawable k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public int q;
    public int r;
    public final Rect s = new Rect();
    public final Rect t = new Rect();
    public final Rect u = new Rect();
    public final Rect v = new Rect();
    public final Rect w = new Rect();
    public final Rect x = new Rect();
    public final Rect y = new Rect();
    public u z;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.F = null;
            actionBarOverlayLayout.p = false;
        }

        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.F = null;
            actionBarOverlayLayout.p = false;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        public void run() {
            ActionBarOverlayLayout.this.q();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.F = actionBarOverlayLayout.i.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.G);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        public void run() {
            ActionBarOverlayLayout.this.q();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.F = actionBarOverlayLayout.i.animate().translationY((float) (-ActionBarOverlayLayout.this.i.getHeight())).setListener(ActionBarOverlayLayout.this.G);
        }
    }

    public interface d {
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e(int i, int i2) {
            super(i, i2);
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        u uVar = u.b;
        this.z = uVar;
        this.A = uVar;
        this.B = uVar;
        this.C = uVar;
        this.G = new a();
        this.H = new b();
        this.I = new c();
        r(context);
        this.J = new i();
    }

    @Override // u0.b.h.a0
    public void a(Menu menu, m.a aVar) {
        s();
        this.j.a(menu, aVar);
    }

    @Override // u0.b.h.a0
    public boolean b() {
        s();
        return this.j.b();
    }

    @Override // u0.h.j.g
    public void c(View view, View view2, int i2, int i3) {
        if (i3 == 0) {
            onNestedScrollAccepted(view, view2, i2);
        }
    }

    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // u0.b.h.a0
    public void d() {
        s();
        this.j.d();
    }

    public void draw(Canvas canvas) {
        int i2;
        super.draw(canvas);
        if (this.k != null && !this.l) {
            if (this.i.getVisibility() == 0) {
                i2 = (int) (this.i.getTranslationY() + ((float) this.i.getBottom()) + 0.5f);
            } else {
                i2 = 0;
            }
            this.k.setBounds(0, i2, getWidth(), this.k.getIntrinsicHeight() + i2);
            this.k.draw(canvas);
        }
    }

    @Override // u0.b.h.a0
    public boolean e() {
        s();
        return this.j.e();
    }

    @Override // u0.b.h.a0
    public boolean f() {
        s();
        return this.j.f();
    }

    public boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // u0.b.h.a0
    public boolean g() {
        s();
        return this.j.g();
    }

    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.i;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    public int getNestedScrollAxes() {
        return this.J.a();
    }

    public CharSequence getTitle() {
        s();
        return this.j.getTitle();
    }

    @Override // u0.b.h.a0
    public boolean h() {
        s();
        return this.j.h();
    }

    @Override // u0.h.j.g
    public void i(View view, int i2) {
        if (i2 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // u0.h.j.g
    public void j(View view, int i2, int i3, int[] iArr, int i4) {
        if (i4 == 0) {
            onNestedPreScroll(view, i2, i3, iArr);
        }
    }

    @Override // u0.b.h.a0
    public void k(int i2) {
        s();
        if (i2 == 2) {
            this.j.v();
        } else if (i2 == 5) {
            this.j.w();
        } else if (i2 == 109) {
            setOverlayMode(true);
        }
    }

    @Override // u0.b.h.a0
    public void l() {
        s();
        this.j.i();
    }

    @Override // u0.h.j.h
    public void m(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        if (i6 == 0) {
            onNestedScroll(view, i2, i3, i4, i5);
        }
    }

    @Override // u0.h.j.g
    public void n(View view, int i2, int i3, int i4, int i5, int i6) {
        if (i6 == 0) {
            onNestedScroll(view, i2, i3, i4, i5);
        }
    }

    @Override // u0.h.j.g
    public boolean o(View view, View view2, int i2, int i3) {
        return i3 == 0 && onStartNestedScroll(view, view2, i2);
    }

    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        s();
        Objects.requireNonNull(windowInsets);
        u uVar = new u(windowInsets);
        boolean p2 = p(this.i, new Rect(uVar.b(), uVar.d(), uVar.c(), uVar.a()), true, true, false, true);
        Rect rect = this.s;
        AtomicInteger atomicInteger = l.a;
        WindowInsets i2 = uVar.i();
        if (i2 != null) {
            u.j(computeSystemWindowInsets(i2, rect));
        } else {
            rect.setEmpty();
        }
        Rect rect2 = this.s;
        u g2 = uVar.a.g(rect2.left, rect2.top, rect2.right, rect2.bottom);
        this.z = g2;
        boolean z2 = true;
        if (!this.A.equals(g2)) {
            this.A = this.z;
            p2 = true;
        }
        if (!this.t.equals(this.s)) {
            this.t.set(this.s);
        } else {
            z2 = p2;
        }
        if (z2) {
            requestLayout();
        }
        return uVar.a.a().a.c().a.b().i();
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        r(getContext());
        AtomicInteger atomicInteger = l.a;
        requestApplyInsets();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q();
    }

    public void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i7 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i8 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i7, i8, measuredWidth + i7, measuredHeight + i8);
            }
        }
    }

    public void onMeasure(int i2, int i3) {
        int i4;
        u uVar;
        s();
        measureChildWithMargins(this.i, i2, 0, i3, 0);
        e eVar = (e) this.i.getLayoutParams();
        int max = Math.max(0, this.i.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int max2 = Math.max(0, this.i.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.i.getMeasuredState());
        AtomicInteger atomicInteger = l.a;
        boolean z2 = (getWindowSystemUiVisibility() & 256) != 0;
        if (z2) {
            i4 = this.f;
            if (this.n && this.i.getTabContainer() != null) {
                i4 += this.f;
            }
        } else {
            i4 = this.i.getVisibility() != 8 ? this.i.getMeasuredHeight() : 0;
        }
        this.u.set(this.s);
        u uVar2 = this.z;
        this.B = uVar2;
        if (this.m || z2) {
            u0.h.d.b a2 = u0.h.d.b.a(uVar2.b(), this.B.d() + i4, this.B.c(), this.B.a() + 0);
            u uVar3 = this.B;
            u.c bVar = Build.VERSION.SDK_INT >= 29 ? new u.b(uVar3) : new u.a(uVar3);
            bVar.c(a2);
            uVar = bVar.a();
        } else {
            Rect rect = this.u;
            rect.top += i4;
            rect.bottom += 0;
            uVar = uVar2.a.g(0, i4, 0, 0);
        }
        this.B = uVar;
        p(this.h, this.u, true, true, true, true);
        if (!this.C.equals(this.B)) {
            u uVar4 = this.B;
            this.C = uVar4;
            l.d(this.h, uVar4);
        }
        measureChildWithMargins(this.h, i2, 0, i3, 0);
        e eVar2 = (e) this.h.getLayoutParams();
        int max3 = Math.max(max, this.h.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int max4 = Math.max(max2, this.h.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.h.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + max3, getSuggestedMinimumWidth()), i2, combineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + max4, getSuggestedMinimumHeight()), i3, combineMeasuredStates2 << 16));
    }

    public boolean onNestedFling(View view, float f2, float f3, boolean z2) {
        boolean z3 = false;
        if (!this.o || !z2) {
            return false;
        }
        this.E.fling(0, 0, 0, (int) f3, 0, 0, RecyclerView.UNDEFINED_DURATION, Integer.MAX_VALUE);
        if (this.E.getFinalY() > this.i.getHeight()) {
            z3 = true;
        }
        if (z3) {
            q();
            this.I.run();
        } else {
            q();
            this.H.run();
        }
        this.p = true;
        return true;
    }

    public boolean onNestedPreFling(View view, float f2, float f3) {
        return false;
    }

    public void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
    }

    public void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        int i6 = this.q + i3;
        this.q = i6;
        setActionBarHideOffset(i6);
    }

    public void onNestedScrollAccepted(View view, View view2, int i2) {
        u0.b.c.u uVar;
        u0.b.g.g gVar;
        this.J.a = i2;
        this.q = getActionBarHideOffset();
        q();
        d dVar = this.D;
        if (dVar != null && (gVar = (uVar = (u0.b.c.u) dVar).t) != null) {
            gVar.a();
            uVar.t = null;
        }
    }

    public boolean onStartNestedScroll(View view, View view2, int i2) {
        if ((i2 & 2) == 0 || this.i.getVisibility() != 0) {
            return false;
        }
        return this.o;
    }

    public void onStopNestedScroll(View view) {
        if (this.o && !this.p) {
            if (this.q <= this.i.getHeight()) {
                q();
                postDelayed(this.H, 600);
            } else {
                q();
                postDelayed(this.I, 600);
            }
        }
        d dVar = this.D;
        if (dVar != null) {
            Objects.requireNonNull((u0.b.c.u) dVar);
        }
    }

    public void onWindowSystemUiVisibilityChanged(int i2) {
        super.onWindowSystemUiVisibilityChanged(i2);
        s();
        int i3 = this.r ^ i2;
        this.r = i2;
        boolean z2 = (i2 & 4) == 0;
        boolean z3 = (i2 & 256) != 0;
        d dVar = this.D;
        if (dVar != null) {
            ((u0.b.c.u) dVar).p = !z3;
            if (z2 || !z3) {
                u0.b.c.u uVar = (u0.b.c.u) dVar;
                if (uVar.q) {
                    uVar.q = false;
                    uVar.w(true);
                }
            } else {
                u0.b.c.u uVar2 = (u0.b.c.u) dVar;
                if (!uVar2.q) {
                    uVar2.q = true;
                    uVar2.w(true);
                }
            }
        }
        if ((i3 & 256) != 0 && this.D != null) {
            AtomicInteger atomicInteger = l.a;
            requestApplyInsets();
        }
    }

    public void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        this.g = i2;
        d dVar = this.D;
        if (dVar != null) {
            ((u0.b.c.u) dVar).o = i2;
        }
    }

    public final boolean p(View view, Rect rect, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        int i2;
        int i3;
        int i4;
        int i5;
        e eVar = (e) view.getLayoutParams();
        if (!z2 || ((ViewGroup.MarginLayoutParams) eVar).leftMargin == (i5 = rect.left)) {
            z6 = false;
        } else {
            ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i5;
            z6 = true;
        }
        if (z3 && ((ViewGroup.MarginLayoutParams) eVar).topMargin != (i4 = rect.top)) {
            ((ViewGroup.MarginLayoutParams) eVar).topMargin = i4;
            z6 = true;
        }
        if (z5 && ((ViewGroup.MarginLayoutParams) eVar).rightMargin != (i3 = rect.right)) {
            ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i3;
            z6 = true;
        }
        if (!z4 || ((ViewGroup.MarginLayoutParams) eVar).bottomMargin == (i2 = rect.bottom)) {
            return z6;
        }
        ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i2;
        return true;
    }

    public void q() {
        removeCallbacks(this.H);
        removeCallbacks(this.I);
        ViewPropertyAnimator viewPropertyAnimator = this.F;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void r(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(K);
        boolean z2 = false;
        this.f = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.k = drawable;
        setWillNotDraw(drawable == null);
        obtainStyledAttributes.recycle();
        if (context.getApplicationInfo().targetSdkVersion < 19) {
            z2 = true;
        }
        this.l = z2;
        this.E = new OverScroller(context);
    }

    public void s() {
        b0 b0Var;
        if (this.h == null) {
            this.h = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.i = (ActionBarContainer) findViewById(R.id.action_bar_container);
            View findViewById = findViewById(R.id.action_bar);
            if (findViewById instanceof b0) {
                b0Var = (b0) findViewById;
            } else if (findViewById instanceof Toolbar) {
                b0Var = ((Toolbar) findViewById).getWrapper();
            } else {
                StringBuilder s2 = o0.b.a.a.a.s("Can't make a decor toolbar out of ");
                s2.append(findViewById.getClass().getSimpleName());
                throw new IllegalStateException(s2.toString());
            }
            this.j = b0Var;
        }
    }

    public void setActionBarHideOffset(int i2) {
        q();
        this.i.setTranslationY((float) (-Math.max(0, Math.min(i2, this.i.getHeight()))));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.D = dVar;
        if (getWindowToken() != null) {
            ((u0.b.c.u) this.D).o = this.g;
            int i2 = this.r;
            if (i2 != 0) {
                onWindowSystemUiVisibilityChanged(i2);
                AtomicInteger atomicInteger = l.a;
                requestApplyInsets();
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z2) {
        this.n = z2;
    }

    public void setHideOnContentScrollEnabled(boolean z2) {
        if (z2 != this.o) {
            this.o = z2;
            if (!z2) {
                q();
                setActionBarHideOffset(0);
            }
        }
    }

    public void setIcon(int i2) {
        s();
        this.j.setIcon(i2);
    }

    public void setIcon(Drawable drawable) {
        s();
        this.j.setIcon(drawable);
    }

    public void setLogo(int i2) {
        s();
        this.j.s(i2);
    }

    public void setOverlayMode(boolean z2) {
        this.m = z2;
        this.l = z2 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z2) {
    }

    public void setUiOptions(int i2) {
    }

    @Override // u0.b.h.a0
    public void setWindowCallback(Window.Callback callback) {
        s();
        this.j.setWindowCallback(callback);
    }

    @Override // u0.b.h.a0
    public void setWindowTitle(CharSequence charSequence) {
        s();
        this.j.setWindowTitle(charSequence);
    }

    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
