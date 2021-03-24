package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.karumi.dexter.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import m0.h.a.c.w.g;
import m0.h.a.c.w.j;
import s0.h.j.l;
import s0.h.j.v.b;
import s0.h.j.v.d;
import s0.j.b.e;

public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {
    public boolean A;
    public int B;
    public int C;
    public WeakReference<V> D;
    public WeakReference<View> E;
    public final ArrayList<d> F = new ArrayList<>();
    public VelocityTracker G;
    public int H;
    public int I;
    public boolean J;
    public Map<View, Integer> K;
    public final e.c L = new b();
    public int a = 0;
    public boolean b = true;
    public float c;
    public int d;
    public boolean e;
    public int f;
    public boolean g;
    public g h;
    public boolean i;
    public j j;
    public boolean k;
    public BottomSheetBehavior<V>.f l = null;
    public ValueAnimator m;
    public int n;
    public int o;
    public int p;
    public float q = 0.5f;
    public int r;
    public float s = -1.0f;
    public boolean t;
    public boolean u;
    public boolean v = true;
    public int w = 4;
    public s0.j.b.e x;
    public boolean y;
    public int z;

    public class a implements Runnable {
        public final /* synthetic */ View f;
        public final /* synthetic */ int g;

        public a(View view, int i) {
            this.f = view;
            this.g = i;
        }

        public void run() {
            BottomSheetBehavior.this.M(this.f, this.g);
        }
    }

    public class b extends e.c {
        public b() {
        }

        @Override // s0.j.b.e.c
        public int a(View view, int i, int i2) {
            return view.getLeft();
        }

        @Override // s0.j.b.e.c
        public int b(View view, int i, int i2) {
            int I = BottomSheetBehavior.this.I();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return s0.h.b.c.h(i, I, bottomSheetBehavior.t ? bottomSheetBehavior.C : bottomSheetBehavior.r);
        }

        @Override // s0.j.b.e.c
        public int d(View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.t ? bottomSheetBehavior.C : bottomSheetBehavior.r;
        }

        @Override // s0.j.b.e.c
        public void f(int i) {
            if (i == 1) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.v) {
                    bottomSheetBehavior.L(1);
                }
            }
        }

        @Override // s0.j.b.e.c
        public void g(View view, int i, int i2, int i3, int i4) {
            BottomSheetBehavior.this.F(i2);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0080, code lost:
            if (java.lang.Math.abs(r8.getTop() - r7.a.n) < java.lang.Math.abs(r8.getTop() - r7.a.p)) goto L_0x0082;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:0x00b8, code lost:
            if (java.lang.Math.abs(r9 - r7.a.p) < java.lang.Math.abs(r9 - r7.a.r)) goto L_0x00ba;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:49:0x00f0, code lost:
            if (r9 < java.lang.Math.abs(r9 - r10.r)) goto L_0x0082;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:51:0x0102, code lost:
            if (java.lang.Math.abs(r9 - r1) < java.lang.Math.abs(r9 - r7.a.r)) goto L_0x00ba;
         */
        @Override // s0.j.b.e.c
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void h(android.view.View r8, float r9, float r10) {
            /*
            // Method dump skipped, instructions count: 267
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.b.h(android.view.View, float, float):void");
        }

        @Override // s0.j.b.e.c
        public boolean i(View view, int i) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i2 = bottomSheetBehavior.w;
            if (i2 == 1 || bottomSheetBehavior.J) {
                return false;
            }
            if (i2 == 3 && bottomSheetBehavior.H == i) {
                WeakReference<View> weakReference = bottomSheetBehavior.E;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.D;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    public class c implements s0.h.j.v.d {
        public final /* synthetic */ int a;

        public c(int i) {
            this.a = i;
        }

        @Override // s0.h.j.v.d
        public boolean a(View view, d.a aVar) {
            BottomSheetBehavior.this.K(this.a);
            return true;
        }
    }

    public static abstract class d {
        public abstract void a(View view, float f);

        public abstract void b(View view, int i);
    }

    public static class e extends s0.j.a.a {
        public static final Parcelable.Creator<e> CREATOR = new a();
        public final int h;
        public int i;
        public boolean j;
        public boolean k;
        public boolean l;

        public static class a implements Parcelable.ClassLoaderCreator<e> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new e(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new e[i];
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public e createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new e(parcel, classLoader);
            }
        }

        public e(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.h = parcel.readInt();
            this.i = parcel.readInt();
            boolean z = false;
            this.j = parcel.readInt() == 1;
            this.k = parcel.readInt() == 1;
            this.l = parcel.readInt() == 1 ? true : z;
        }

        public e(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.h = bottomSheetBehavior.w;
            this.i = bottomSheetBehavior.d;
            this.j = bottomSheetBehavior.b;
            this.k = bottomSheetBehavior.t;
            this.l = bottomSheetBehavior.u;
        }

        @Override // s0.j.a.a
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeParcelable(this.f, i2);
            parcel.writeInt(this.h);
            parcel.writeInt(this.i);
            parcel.writeInt(this.j ? 1 : 0);
            parcel.writeInt(this.k ? 1 : 0);
            parcel.writeInt(this.l ? 1 : 0);
        }
    }

    public class f implements Runnable {
        public final View f;
        public boolean g;
        public int h;

        public f(View view, int i2) {
            this.f = view;
            this.h = i2;
        }

        public void run() {
            s0.j.b.e eVar = BottomSheetBehavior.this.x;
            if (eVar == null || !eVar.i(true)) {
                BottomSheetBehavior.this.L(this.h);
            } else {
                View view = this.f;
                AtomicInteger atomicInteger = l.a;
                view.postOnAnimation(this);
            }
            this.g = false;
        }
    }

    public BottomSheetBehavior() {
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i2;
        int i3;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m0.h.a.c.b.c);
        this.g = obtainStyledAttributes.hasValue(11);
        boolean hasValue = obtainStyledAttributes.hasValue(1);
        if (hasValue) {
            E(context, attributeSet, hasValue, m0.h.a.c.a.l(context, obtainStyledAttributes, 1));
        } else {
            E(context, attributeSet, hasValue, null);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.m = ofFloat;
        ofFloat.setDuration(500L);
        this.m.addUpdateListener(new m0.h.a.c.g.a(this));
        this.s = obtainStyledAttributes.getDimension(0, -1.0f);
        TypedValue peekValue = obtainStyledAttributes.peekValue(7);
        if (peekValue == null || (i3 = peekValue.data) != -1) {
            J(obtainStyledAttributes.getDimensionPixelSize(7, -1));
        } else {
            J(i3);
        }
        boolean z2 = obtainStyledAttributes.getBoolean(6, false);
        if (this.t != z2) {
            this.t = z2;
            if (!z2 && this.w == 5) {
                K(4);
            }
            Q();
        }
        this.i = obtainStyledAttributes.getBoolean(10, false);
        boolean z3 = obtainStyledAttributes.getBoolean(4, true);
        if (this.b != z3) {
            this.b = z3;
            if (this.D != null) {
                C();
            }
            L((!this.b || this.w != 6) ? this.w : 3);
            Q();
        }
        this.u = obtainStyledAttributes.getBoolean(9, false);
        this.v = obtainStyledAttributes.getBoolean(2, true);
        this.a = obtainStyledAttributes.getInt(8, 0);
        float f2 = obtainStyledAttributes.getFloat(5, 0.5f);
        if (f2 <= 0.0f || f2 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.q = f2;
        if (this.D != null) {
            this.p = (int) ((1.0f - f2) * ((float) this.C));
        }
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(3);
        if (peekValue2 == null || peekValue2.type != 16) {
            i2 = obtainStyledAttributes.getDimensionPixelOffset(3, 0);
            if (i2 < 0) {
                throw new IllegalArgumentException("offset must be greater than or equal to 0");
            }
        } else {
            i2 = peekValue2.data;
            if (i2 < 0) {
                throw new IllegalArgumentException("offset must be greater than or equal to 0");
            }
        }
        this.n = i2;
        obtainStyledAttributes.recycle();
        this.c = (float) ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public static <V extends View> BottomSheetBehavior<V> H(V v2) {
        ViewGroup.LayoutParams layoutParams = v2.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.f) {
            CoordinatorLayout.c cVar = ((CoordinatorLayout.f) layoutParams).a;
            if (cVar instanceof BottomSheetBehavior) {
                return (BottomSheetBehavior) cVar;
            }
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, V v2, MotionEvent motionEvent) {
        if (!v2.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.w == 1 && actionMasked == 0) {
            return true;
        }
        s0.j.b.e eVar = this.x;
        if (eVar != null) {
            eVar.n(motionEvent);
        }
        if (actionMasked == 0) {
            this.H = -1;
            VelocityTracker velocityTracker = this.G;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.G = null;
            }
        }
        if (this.G == null) {
            this.G = VelocityTracker.obtain();
        }
        this.G.addMovement(motionEvent);
        if (actionMasked == 2 && !this.y) {
            float abs = Math.abs(((float) this.I) - motionEvent.getY());
            s0.j.b.e eVar2 = this.x;
            if (abs > ((float) eVar2.b)) {
                eVar2.b(v2, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.y;
    }

    public final void B(V v2, b.a aVar, int i2) {
        l.o(v2, aVar, null, new c(i2));
    }

    public final void C() {
        int D2 = D();
        if (this.b) {
            this.r = Math.max(this.C - D2, this.o);
        } else {
            this.r = this.C - D2;
        }
    }

    public final int D() {
        return this.e ? Math.max(this.f, this.C - ((this.B * 9) / 16)) : this.d;
    }

    public final void E(Context context, AttributeSet attributeSet, boolean z2, ColorStateList colorStateList) {
        if (this.g) {
            this.j = j.b(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal, new m0.h.a.c.w.a((float) 0)).a();
            g gVar = new g(this.j);
            this.h = gVar;
            gVar.f.b = new m0.h.a.c.o.a(context);
            gVar.w();
            if (!z2 || colorStateList == null) {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(16842801, typedValue, true);
                this.h.setTint(typedValue.data);
                return;
            }
            this.h.p(colorStateList);
        }
    }

    public void F(int i2) {
        float f2;
        float f3;
        V v2 = this.D.get();
        if (!(v2 == null || this.F.isEmpty())) {
            int i3 = this.r;
            if (i2 > i3 || i3 == I()) {
                int i4 = this.r;
                f2 = (float) (i4 - i2);
                f3 = (float) (this.C - i4);
            } else {
                int i5 = this.r;
                f2 = (float) (i5 - i2);
                f3 = (float) (i5 - I());
            }
            float f4 = f2 / f3;
            for (int i6 = 0; i6 < this.F.size(); i6++) {
                this.F.get(i6).a(v2, f4);
            }
        }
    }

    public View G(View view) {
        AtomicInteger atomicInteger = l.a;
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View G2 = G(viewGroup.getChildAt(i2));
            if (G2 != null) {
                return G2;
            }
        }
        return null;
    }

    public int I() {
        return this.b ? this.o : this.n;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0021  */
    /* JADX WARNING: Removed duplicated region for block: B:20:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void J(int r4) {
        /*
            r3 = this;
            r0 = 1
            r1 = -1
            r2 = 0
            if (r4 != r1) goto L_0x000c
            boolean r4 = r3.e
            if (r4 != 0) goto L_0x0015
            r3.e = r0
            goto L_0x001f
        L_0x000c:
            boolean r1 = r3.e
            if (r1 != 0) goto L_0x0017
            int r1 = r3.d
            if (r1 == r4) goto L_0x0015
            goto L_0x0017
        L_0x0015:
            r0 = 0
            goto L_0x001f
        L_0x0017:
            r3.e = r2
            int r4 = java.lang.Math.max(r2, r4)
            r3.d = r4
        L_0x001f:
            if (r0 == 0) goto L_0x003a
            java.lang.ref.WeakReference<V extends android.view.View> r4 = r3.D
            if (r4 == 0) goto L_0x003a
            r3.C()
            int r4 = r3.w
            r0 = 4
            if (r4 != r0) goto L_0x003a
            java.lang.ref.WeakReference<V extends android.view.View> r4 = r3.D
            java.lang.Object r4 = r4.get()
            android.view.View r4 = (android.view.View) r4
            if (r4 == 0) goto L_0x003a
            r4.requestLayout()
        L_0x003a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.J(int):void");
    }

    public void K(int i2) {
        if (i2 != this.w) {
            if (this.D != null) {
                N(i2);
            } else if (i2 == 4 || i2 == 3 || i2 == 6 || (this.t && i2 == 5)) {
                this.w = i2;
            }
        }
    }

    public void L(int i2) {
        V v2;
        if (this.w != i2) {
            this.w = i2;
            WeakReference<V> weakReference = this.D;
            if (!(weakReference == null || (v2 = weakReference.get()) == null)) {
                if (i2 == 3) {
                    S(true);
                } else if (i2 == 6 || i2 == 5 || i2 == 4) {
                    S(false);
                }
                R(i2);
                for (int i3 = 0; i3 < this.F.size(); i3++) {
                    this.F.get(i3).b(v2, i2);
                }
                Q();
            }
        }
    }

    public void M(View view, int i2) {
        int i3;
        int i4;
        if (i2 == 4) {
            i3 = this.r;
        } else if (i2 == 6) {
            i3 = this.p;
            if (this.b && i3 <= (i4 = this.o)) {
                i2 = 3;
                i3 = i4;
            }
        } else if (i2 == 3) {
            i3 = I();
        } else if (!this.t || i2 != 5) {
            throw new IllegalArgumentException(m0.b.a.a.a.c("Illegal state argument: ", i2));
        } else {
            i3 = this.C;
        }
        P(view, i2, i3, false);
    }

    public final void N(int i2) {
        V v2 = this.D.get();
        if (v2 != null) {
            ViewParent parent = v2.getParent();
            if (parent != null && parent.isLayoutRequested()) {
                AtomicInteger atomicInteger = l.a;
                if (v2.isAttachedToWindow()) {
                    v2.post(new a(v2, i2));
                    return;
                }
            }
            M(v2, i2);
        }
    }

    public boolean O(View view, float f2) {
        if (this.u) {
            return true;
        }
        if (view.getTop() < this.r) {
            return false;
        }
        return Math.abs(((f2 * 0.1f) + ((float) view.getTop())) - ((float) this.r)) / ((float) D()) > 0.5f;
    }

    public void P(View view, int i2, int i3, boolean z2) {
        boolean z3;
        if (z2) {
            z3 = this.x.t(view.getLeft(), i3);
        } else {
            s0.j.b.e eVar = this.x;
            int left = view.getLeft();
            eVar.s = view;
            eVar.c = -1;
            z3 = eVar.l(left, i3, 0, 0);
            if (!z3 && eVar.a == 0 && eVar.s != null) {
                eVar.s = null;
            }
        }
        if (z3) {
            L(2);
            R(i2);
            if (this.l == null) {
                this.l = new f(view, i2);
            }
            BottomSheetBehavior<V>.f fVar = this.l;
            boolean z4 = fVar.g;
            fVar.h = i2;
            if (!z4) {
                AtomicInteger atomicInteger = l.a;
                view.postOnAnimation(fVar);
                this.l.g = true;
                return;
            }
            return;
        }
        L(i2);
    }

    public final void Q() {
        V v2;
        b.a aVar;
        WeakReference<V> weakReference = this.D;
        if (weakReference != null && (v2 = weakReference.get()) != null) {
            l.n(524288, v2);
            l.i(v2, 0);
            l.n(262144, v2);
            l.i(v2, 0);
            l.n(1048576, v2);
            l.i(v2, 0);
            if (this.t && this.w != 5) {
                B(v2, b.a.j, 5);
            }
            int i2 = this.w;
            int i3 = 6;
            if (i2 == 3) {
                if (this.b) {
                    i3 = 4;
                }
                aVar = b.a.i;
            } else if (i2 == 4) {
                if (this.b) {
                    i3 = 3;
                }
                aVar = b.a.h;
            } else if (i2 == 6) {
                B(v2, b.a.i, 4);
                B(v2, b.a.h, 3);
                return;
            } else {
                return;
            }
            B(v2, aVar, i3);
        }
    }

    public final void R(int i2) {
        ValueAnimator valueAnimator;
        if (i2 != 2) {
            boolean z2 = i2 == 3;
            if (this.k != z2) {
                this.k = z2;
                if (this.h != null && (valueAnimator = this.m) != null) {
                    if (valueAnimator.isRunning()) {
                        this.m.reverse();
                        return;
                    }
                    float f2 = z2 ? 0.0f : 1.0f;
                    this.m.setFloatValues(1.0f - f2, f2);
                    this.m.start();
                }
            }
        }
    }

    public final void S(boolean z2) {
        WeakReference<V> weakReference = this.D;
        if (weakReference != null) {
            ViewParent parent = weakReference.get().getParent();
            if (parent instanceof CoordinatorLayout) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
                int childCount = coordinatorLayout.getChildCount();
                if (z2) {
                    if (this.K == null) {
                        this.K = new HashMap(childCount);
                    } else {
                        return;
                    }
                }
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = coordinatorLayout.getChildAt(i2);
                    if (childAt != this.D.get() && z2) {
                        this.K.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    }
                }
                if (!z2) {
                    this.K = null;
                }
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void f(CoordinatorLayout.f fVar) {
        this.D = null;
        this.x = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void i() {
        this.D = null;
        this.x = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean j(CoordinatorLayout coordinatorLayout, V v2, MotionEvent motionEvent) {
        s0.j.b.e eVar;
        if (!v2.isShown() || !this.v) {
            this.y = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        View view = null;
        if (actionMasked == 0) {
            this.H = -1;
            VelocityTracker velocityTracker = this.G;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.G = null;
            }
        }
        if (this.G == null) {
            this.G = VelocityTracker.obtain();
        }
        this.G.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x2 = (int) motionEvent.getX();
            this.I = (int) motionEvent.getY();
            if (this.w != 2) {
                WeakReference<View> weakReference = this.E;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && coordinatorLayout.p(view2, x2, this.I)) {
                    this.H = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.J = true;
                }
            }
            this.y = this.H == -1 && !coordinatorLayout.p(v2, x2, this.I);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.J = false;
            this.H = -1;
            if (this.y) {
                this.y = false;
                return false;
            }
        }
        if (!this.y && (eVar = this.x) != null && eVar.u(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.E;
        if (weakReference2 != null) {
            view = weakReference2.get();
        }
        if (actionMasked != 2 || view == null || this.y || this.w == 1 || coordinatorLayout.p(view, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.x == null || Math.abs(((float) this.I) - motionEvent.getY()) <= ((float) this.x.b)) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v2, int i2) {
        int i3;
        g gVar;
        WindowInsets rootWindowInsets;
        AtomicInteger atomicInteger = l.a;
        if (coordinatorLayout.getFitsSystemWindows() && !v2.getFitsSystemWindows()) {
            v2.setFitsSystemWindows(true);
        }
        if (this.D == null) {
            this.f = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            if (Build.VERSION.SDK_INT >= 29 && !this.i && (rootWindowInsets = coordinatorLayout.getRootWindowInsets()) != null) {
                this.d += rootWindowInsets.getSystemGestureInsets().bottom;
            }
            this.D = new WeakReference<>(v2);
            if (this.g && (gVar = this.h) != null) {
                v2.setBackground(gVar);
            }
            g gVar2 = this.h;
            if (gVar2 != null) {
                float f2 = this.s;
                if (f2 == -1.0f) {
                    f2 = v2.getElevation();
                }
                gVar2.o(f2);
                boolean z2 = this.w == 3;
                this.k = z2;
                this.h.q(z2 ? 0.0f : 1.0f);
            }
            Q();
            if (v2.getImportantForAccessibility() == 0) {
                v2.setImportantForAccessibility(1);
            }
        }
        if (this.x == null) {
            this.x = new s0.j.b.e(coordinatorLayout.getContext(), coordinatorLayout, this.L);
        }
        int top = v2.getTop();
        coordinatorLayout.r(v2, i2);
        this.B = coordinatorLayout.getWidth();
        int height = coordinatorLayout.getHeight();
        this.C = height;
        this.o = Math.max(0, height - v2.getHeight());
        this.p = (int) ((1.0f - this.q) * ((float) this.C));
        C();
        int i4 = this.w;
        if (i4 == 3) {
            i3 = I();
        } else if (i4 == 6) {
            i3 = this.p;
        } else if (this.t && i4 == 5) {
            i3 = this.C;
        } else if (i4 == 4) {
            i3 = this.r;
        } else {
            if (i4 == 1 || i4 == 2) {
                l.k(v2, top - v2.getTop());
            }
            this.E = new WeakReference<>(G(v2));
            return true;
        }
        l.k(v2, i3);
        this.E = new WeakReference<>(G(v2));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean n(CoordinatorLayout coordinatorLayout, V v2, View view, float f2, float f3) {
        WeakReference<View> weakReference = this.E;
        return (weakReference == null || view != weakReference.get() || this.w == 3) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void p(CoordinatorLayout coordinatorLayout, V v2, View view, int i2, int i3, int[] iArr, int i4) {
        int i5;
        if (i4 != 1) {
            WeakReference<View> weakReference = this.E;
            if (view == (weakReference != null ? weakReference.get() : null)) {
                int top = v2.getTop();
                int i6 = top - i3;
                if (i3 <= 0) {
                    if (i3 < 0 && !view.canScrollVertically(-1)) {
                        int i7 = this.r;
                        if (i6 > i7 && !this.t) {
                            iArr[1] = top - i7;
                            l.k(v2, -iArr[1]);
                            i5 = 4;
                        } else if (this.v) {
                            iArr[1] = i3;
                            l.k(v2, -i3);
                            L(1);
                        } else {
                            return;
                        }
                    }
                    F(v2.getTop());
                    this.z = i3;
                    this.A = true;
                } else if (i6 < I()) {
                    iArr[1] = top - I();
                    l.k(v2, -iArr[1]);
                    i5 = 3;
                } else if (this.v) {
                    iArr[1] = i3;
                    l.k(v2, -i3);
                    L(1);
                    F(v2.getTop());
                    this.z = i3;
                    this.A = true;
                } else {
                    return;
                }
                L(i5);
                F(v2.getTop());
                this.z = i3;
                this.A = true;
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void r(CoordinatorLayout coordinatorLayout, V v2, View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void u(CoordinatorLayout coordinatorLayout, V v2, Parcelable parcelable) {
        e eVar = (e) parcelable;
        int i2 = this.a;
        if (i2 != 0) {
            if (i2 == -1 || (i2 & 1) == 1) {
                this.d = eVar.i;
            }
            if (i2 == -1 || (i2 & 2) == 2) {
                this.b = eVar.j;
            }
            if (i2 == -1 || (i2 & 4) == 4) {
                this.t = eVar.k;
            }
            if (i2 == -1 || (i2 & 8) == 8) {
                this.u = eVar.l;
            }
        }
        int i3 = eVar.h;
        if (i3 == 1 || i3 == 2) {
            this.w = 4;
        } else {
            this.w = i3;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable v(CoordinatorLayout coordinatorLayout, V v2) {
        return new e((Parcelable) View.BaseSavedState.EMPTY_STATE, (BottomSheetBehavior<?>) this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean x(CoordinatorLayout coordinatorLayout, V v2, View view, View view2, int i2, int i3) {
        this.z = 0;
        this.A = false;
        return (i2 & 2) != 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002e, code lost:
        if (r2 > r4) goto L_0x00b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0070, code lost:
        if (java.lang.Math.abs(r2 - r1.o) < java.lang.Math.abs(r2 - r1.r)) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0081, code lost:
        if (r2 < java.lang.Math.abs(r2 - r1.r)) goto L_0x0083;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0083, code lost:
        r2 = r1.n;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0093, code lost:
        if (java.lang.Math.abs(r2 - r4) < java.lang.Math.abs(r2 - r1.r)) goto L_0x00b0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00ae, code lost:
        if (java.lang.Math.abs(r2 - r1.p) < java.lang.Math.abs(r2 - r1.r)) goto L_0x00b0;
     */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void z(androidx.coordinatorlayout.widget.CoordinatorLayout r2, V r3, android.view.View r4, int r5) {
        /*
        // Method dump skipped, instructions count: 191
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.z(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }
}
