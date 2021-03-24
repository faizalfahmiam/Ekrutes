package androidx.viewpager2.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import s0.b0.c.f;
import s0.h.j.l;
import s0.h.j.v.b;
import s0.h.j.v.d;
import s0.t.b.t;
import s0.t.b.u;

public final class ViewPager2 extends ViewGroup {
    public final Rect f = new Rect();
    public final Rect g = new Rect();
    public s0.b0.c.c h = new s0.b0.c.c(3);
    public int i;
    public boolean j = false;
    public RecyclerView.i k = new a();
    public LinearLayoutManager l;
    public int m = -1;
    public Parcelable n;
    public RecyclerView o;
    public u p;
    public s0.b0.c.f q;
    public s0.b0.c.c r;
    public s0.b0.c.d s;
    public s0.b0.c.e t;
    public RecyclerView.l u = null;
    public boolean v = false;
    public boolean w = true;
    public int x = -1;
    public b y = new f();

    public class a extends c {
        public a() {
            super(null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.j = true;
            viewPager2.q.l = true;
        }
    }

    public abstract class b {
        public b(ViewPager2 viewPager2, a aVar) {
        }

        public abstract void a(s0.b0.c.c cVar, RecyclerView recyclerView);
    }

    public static abstract class c extends RecyclerView.i {
        public c(a aVar) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void b(int i, int i2) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void c(int i, int i2, Object obj) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void d(int i, int i2) {
            a();
        }
    }

    public class d extends LinearLayoutManager {
        public d(Context context) {
            super(1, false);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public boolean C0(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i, Bundle bundle) {
            Objects.requireNonNull(ViewPager2.this.y);
            return super.C0(vVar, a0Var, i, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public boolean J0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            return false;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void Z0(RecyclerView.a0 a0Var, int[] iArr) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.Z0(a0Var, iArr);
                return;
            }
            int pageSize = ViewPager2.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void k0(RecyclerView.v vVar, RecyclerView.a0 a0Var, s0.h.j.v.b bVar) {
            super.k0(vVar, a0Var, bVar);
            Objects.requireNonNull(ViewPager2.this.y);
        }
    }

    public static abstract class e {
        public void a(int i) {
        }

        public void b(int i, float f, int i2) {
        }

        public void c(int i) {
        }
    }

    public class f extends b {
        public final s0.h.j.v.d a = new a();
        public final s0.h.j.v.d b = new b();
        public RecyclerView.i c;

        public class a implements s0.h.j.v.d {
            public a() {
            }

            @Override // s0.h.j.v.d
            public boolean a(View view, d.a aVar) {
                f.this.b(((ViewPager2) view).getCurrentItem() + 1);
                return true;
            }
        }

        public class b implements s0.h.j.v.d {
            public b() {
            }

            @Override // s0.h.j.v.d
            public boolean a(View view, d.a aVar) {
                f.this.b(((ViewPager2) view).getCurrentItem() - 1);
                return true;
            }
        }

        public class c extends c {
            public c() {
                super(null);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.i
            public void a() {
                f.this.c();
            }
        }

        public f() {
            super(ViewPager2.this, null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.b
        public void a(s0.b0.c.c cVar, RecyclerView recyclerView) {
            AtomicInteger atomicInteger = l.a;
            recyclerView.setImportantForAccessibility(2);
            this.c = new c();
            if (ViewPager2.this.getImportantForAccessibility() == 0) {
                ViewPager2.this.setImportantForAccessibility(1);
            }
        }

        public void b(int i) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.w) {
                viewPager2.d(i, true);
            }
        }

        public void c() {
            int c2;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i = 16908360;
            l.m(viewPager2, 16908360);
            l.n(16908361, viewPager2);
            l.i(viewPager2, 0);
            l.n(16908358, viewPager2);
            l.i(viewPager2, 0);
            l.n(16908359, viewPager2);
            l.i(viewPager2, 0);
            if (ViewPager2.this.getAdapter() != null && (c2 = ViewPager2.this.getAdapter().c()) != 0) {
                ViewPager2 viewPager22 = ViewPager2.this;
                if (viewPager22.w) {
                    if (viewPager22.getOrientation() == 0) {
                        boolean a2 = ViewPager2.this.a();
                        int i2 = a2 ? 16908360 : 16908361;
                        if (a2) {
                            i = 16908361;
                        }
                        if (ViewPager2.this.i < c2 - 1) {
                            l.o(viewPager2, new b.a(i2, null), null, this.a);
                        }
                        if (ViewPager2.this.i > 0) {
                            l.o(viewPager2, new b.a(i, null), null, this.b);
                            return;
                        }
                        return;
                    }
                    if (ViewPager2.this.i < c2 - 1) {
                        l.o(viewPager2, new b.a(16908359, null), null, this.a);
                    }
                    if (ViewPager2.this.i > 0) {
                        l.o(viewPager2, new b.a(16908358, null), null, this.b);
                    }
                }
            }
        }
    }

    public interface g {
        void a(View view, float f);
    }

    public class h extends u {
        public h() {
        }

        @Override // s0.t.b.u, s0.t.b.x
        public View d(RecyclerView.o oVar) {
            t tVar;
            if (!ViewPager2.this.s.a.m) {
                if (oVar.f()) {
                    tVar = j(oVar);
                } else if (oVar.e()) {
                    tVar = i(oVar);
                }
                return h(oVar, tVar);
            }
            return null;
        }
    }

    public class i extends RecyclerView {
        public i(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView
        public CharSequence getAccessibilityClassName() {
            Objects.requireNonNull(ViewPager2.this.y);
            return super.getAccessibilityClassName();
        }

        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.i);
            accessibilityEvent.setToIndex(ViewPager2.this.i);
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
        }

        @Override // androidx.recyclerview.widget.RecyclerView
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.w && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.w && super.onTouchEvent(motionEvent);
        }
    }

    public static class j extends View.BaseSavedState {
        public static final Parcelable.Creator<j> CREATOR = new a();
        public int f;
        public int g;
        public Parcelable h;

        public static class a implements Parcelable.ClassLoaderCreator<j> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return Build.VERSION.SDK_INT >= 24 ? new j(parcel, null) : new j(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new j[i];
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public j createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return Build.VERSION.SDK_INT >= 24 ? new j(parcel, classLoader) : new j(parcel);
            }
        }

        public j(Parcel parcel) {
            super(parcel);
            this.f = parcel.readInt();
            this.g = parcel.readInt();
            this.h = parcel.readParcelable(null);
        }

        public j(Parcelable parcelable) {
            super(parcelable);
        }

        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f);
            parcel.writeInt(this.g);
            parcel.writeParcelable(this.h, i);
        }

        public j(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f = parcel.readInt();
            this.g = parcel.readInt();
            this.h = parcel.readParcelable(classLoader);
        }
    }

    public static class k implements Runnable {
        public final int f;
        public final RecyclerView g;

        public k(int i, RecyclerView recyclerView) {
            this.f = i;
            this.g = recyclerView;
        }

        public void run() {
            this.g.smoothScrollToPosition(this.f);
        }
    }

    /* JADX INFO: finally extract failed */
    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        i iVar = new i(context);
        this.o = iVar;
        AtomicInteger atomicInteger = l.a;
        iVar.setId(View.generateViewId());
        this.o.setDescendantFocusability(131072);
        d dVar = new d(context);
        this.l = dVar;
        this.o.setLayoutManager(dVar);
        this.o.setScrollingTouchSlop(1);
        int[] iArr = s0.b0.a.a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, 0, 0);
        }
        try {
            setOrientation(obtainStyledAttributes.getInt(0, 0));
            obtainStyledAttributes.recycle();
            this.o.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.o.addOnChildAttachStateChangeListener(new s0.b0.c.i(this));
            s0.b0.c.f fVar = new s0.b0.c.f(this);
            this.q = fVar;
            this.s = new s0.b0.c.d(this, fVar, this.o);
            h hVar = new h();
            this.p = hVar;
            hVar.a(this.o);
            this.o.addOnScrollListener(this.q);
            s0.b0.c.c cVar = new s0.b0.c.c(3);
            this.r = cVar;
            this.q.a = cVar;
            s0.b0.c.g gVar = new s0.b0.c.g(this);
            s0.b0.c.h hVar2 = new s0.b0.c.h(this);
            cVar.a.add(gVar);
            this.r.a.add(hVar2);
            this.y.a(this.r, this.o);
            s0.b0.c.c cVar2 = this.r;
            cVar2.a.add(this.h);
            s0.b0.c.e eVar = new s0.b0.c.e(this.l);
            this.t = eVar;
            this.r.a.add(eVar);
            RecyclerView recyclerView = this.o;
            attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public boolean a() {
        return this.l.J() == 1;
    }

    public final void b() {
        RecyclerView.g adapter;
        if (this.m != -1 && (adapter = getAdapter()) != null) {
            Parcelable parcelable = this.n;
            if (parcelable != null) {
                if (adapter instanceof s0.b0.b.g) {
                    ((s0.b0.b.g) adapter).b(parcelable);
                }
                this.n = null;
            }
            int max = Math.max(0, Math.min(this.m, adapter.c() - 1));
            this.i = max;
            this.m = -1;
            this.o.scrollToPosition(max);
            ((f) this.y).c();
        }
    }

    public void c(int i2, boolean z) {
        if (!this.s.a.m) {
            d(i2, z);
            return;
        }
        throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
    }

    public boolean canScrollHorizontally(int i2) {
        return this.o.canScrollHorizontally(i2);
    }

    public boolean canScrollVertically(int i2) {
        return this.o.canScrollVertically(i2);
    }

    public void d(int i2, boolean z) {
        e eVar;
        RecyclerView.g adapter = getAdapter();
        boolean z2 = false;
        if (adapter == null) {
            if (this.m != -1) {
                this.m = Math.max(i2, 0);
            }
        } else if (adapter.c() > 0) {
            int min = Math.min(Math.max(i2, 0), adapter.c() - 1);
            int i3 = this.i;
            if (min == i3) {
                if (this.q.f == 0) {
                    return;
                }
            }
            if (min != i3 || !z) {
                double d2 = (double) i3;
                this.i = min;
                ((f) this.y).c();
                s0.b0.c.f fVar = this.q;
                if (!(fVar.f == 0)) {
                    fVar.f();
                    f.a aVar = fVar.g;
                    d2 = ((double) aVar.a) + ((double) aVar.b);
                }
                s0.b0.c.f fVar2 = this.q;
                fVar2.e = z ? 2 : 3;
                fVar2.m = false;
                if (fVar2.i != min) {
                    z2 = true;
                }
                fVar2.i = min;
                fVar2.d(2);
                if (z2 && (eVar = fVar2.a) != null) {
                    eVar.c(min);
                }
                if (!z) {
                    this.o.scrollToPosition(min);
                    return;
                }
                double d3 = (double) min;
                if (Math.abs(d3 - d2) > 3.0d) {
                    this.o.scrollToPosition(d3 > d2 ? min - 3 : min + 3);
                    RecyclerView recyclerView = this.o;
                    recyclerView.post(new k(min, recyclerView));
                    return;
                }
                this.o.smoothScrollToPosition(min);
            }
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof j) {
            int i2 = ((j) parcelable).f;
            sparseArray.put(this.o.getId(), sparseArray.get(i2));
            sparseArray.remove(i2);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        b();
    }

    public void e() {
        u uVar = this.p;
        if (uVar != null) {
            View d2 = uVar.d(this.l);
            if (d2 != null) {
                int Q = this.l.Q(d2);
                if (Q != this.i && getScrollState() == 0) {
                    this.r.c(Q);
                }
                this.j = false;
                return;
            }
            return;
        }
        throw new IllegalStateException("Design assumption violated.");
    }

    public CharSequence getAccessibilityClassName() {
        Objects.requireNonNull(this.y);
        Objects.requireNonNull(this.y);
        return "androidx.viewpager.widget.ViewPager";
    }

    public RecyclerView.g getAdapter() {
        return this.o.getAdapter();
    }

    public int getCurrentItem() {
        return this.i;
    }

    public int getItemDecorationCount() {
        return this.o.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.x;
    }

    public int getOrientation() {
        return this.l.r;
    }

    public int getPageSize() {
        int i2;
        int i3;
        RecyclerView recyclerView = this.o;
        if (getOrientation() == 0) {
            i2 = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            i3 = recyclerView.getPaddingRight();
        } else {
            i2 = recyclerView.getHeight() - recyclerView.getPaddingTop();
            i3 = recyclerView.getPaddingBottom();
        }
        return i2 - i3;
    }

    public int getScrollState() {
        return this.q.f;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r6) {
        /*
        // Method dump skipped, instructions count: 109
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.ViewPager2.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
    }

    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int measuredWidth = this.o.getMeasuredWidth();
        int measuredHeight = this.o.getMeasuredHeight();
        this.f.left = getPaddingLeft();
        this.f.right = (i4 - i2) - getPaddingRight();
        this.f.top = getPaddingTop();
        this.f.bottom = (i5 - i3) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.f, this.g);
        RecyclerView recyclerView = this.o;
        Rect rect = this.g;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.j) {
            e();
        }
    }

    public void onMeasure(int i2, int i3) {
        measureChild(this.o, i2, i3);
        int measuredWidth = this.o.getMeasuredWidth();
        int measuredHeight = this.o.getMeasuredHeight();
        int measuredState = this.o.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingTop = getPaddingTop();
        setMeasuredDimension(ViewGroup.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i2, measuredState), ViewGroup.resolveSizeAndState(Math.max(getPaddingBottom() + paddingTop + measuredHeight, getSuggestedMinimumHeight()), i3, measuredState << 16));
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof j)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        j jVar = (j) parcelable;
        super.onRestoreInstanceState(jVar.getSuperState());
        this.m = jVar.g;
        this.n = jVar.h;
    }

    public Parcelable onSaveInstanceState() {
        j jVar = new j(super.onSaveInstanceState());
        jVar.f = this.o.getId();
        int i2 = this.m;
        if (i2 == -1) {
            i2 = this.i;
        }
        jVar.g = i2;
        Parcelable parcelable = this.n;
        if (parcelable == null) {
            RecyclerView.g adapter = this.o.getAdapter();
            if (adapter instanceof s0.b0.b.g) {
                parcelable = ((s0.b0.b.g) adapter).a();
            }
            return jVar;
        }
        jVar.h = parcelable;
        return jVar;
    }

    public void onViewAdded(View view) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName() + " does not support direct child views");
    }

    public boolean performAccessibilityAction(int i2, Bundle bundle) {
        Objects.requireNonNull((f) this.y);
        boolean z = false;
        if (!(i2 == 8192 || i2 == 4096)) {
            return super.performAccessibilityAction(i2, bundle);
        }
        f fVar = (f) this.y;
        Objects.requireNonNull(fVar);
        if (i2 == 8192 || i2 == 4096) {
            z = true;
        }
        if (z) {
            fVar.b(i2 == 8192 ? ViewPager2.this.getCurrentItem() - 1 : ViewPager2.this.getCurrentItem() + 1);
            return true;
        }
        throw new IllegalStateException();
    }

    public void setAdapter(RecyclerView.g gVar) {
        RecyclerView.g adapter = this.o.getAdapter();
        f fVar = (f) this.y;
        Objects.requireNonNull(fVar);
        if (adapter != null) {
            adapter.a.unregisterObserver(fVar.c);
        }
        if (adapter != null) {
            adapter.a.unregisterObserver(this.k);
        }
        this.o.setAdapter(gVar);
        this.i = 0;
        b();
        f fVar2 = (f) this.y;
        fVar2.c();
        if (gVar != null) {
            gVar.a.registerObserver(fVar2.c);
        }
        if (gVar != null) {
            gVar.a.registerObserver(this.k);
        }
    }

    public void setCurrentItem(int i2) {
        c(i2, true);
    }

    public void setLayoutDirection(int i2) {
        super.setLayoutDirection(i2);
        ((f) this.y).c();
    }

    public void setOffscreenPageLimit(int i2) {
        if (i2 >= 1 || i2 == -1) {
            this.x = i2;
            this.o.requestLayout();
            return;
        }
        throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
    }

    public void setOrientation(int i2) {
        this.l.C1(i2);
        ((f) this.y).c();
    }

    public void setPageTransformer(g gVar) {
        boolean z = this.v;
        if (gVar != null) {
            if (!z) {
                this.u = this.o.getItemAnimator();
                this.v = true;
            }
            this.o.setItemAnimator(null);
        } else if (z) {
            this.o.setItemAnimator(this.u);
            this.u = null;
            this.v = false;
        }
        s0.b0.c.e eVar = this.t;
        if (gVar != eVar.b) {
            eVar.b = gVar;
            if (gVar != null) {
                s0.b0.c.f fVar = this.q;
                fVar.f();
                f.a aVar = fVar.g;
                double d2 = ((double) aVar.a) + ((double) aVar.b);
                int i2 = (int) d2;
                float f2 = (float) (d2 - ((double) i2));
                this.t.b(i2, f2, Math.round(((float) getPageSize()) * f2));
            }
        }
    }

    public void setUserInputEnabled(boolean z) {
        this.w = z;
        ((f) this.y).c();
    }
}
