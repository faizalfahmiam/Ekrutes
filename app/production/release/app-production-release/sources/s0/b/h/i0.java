package s0.b.h;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicInteger;
import s0.b.g.i.p;
import s0.h.j.l;

public class i0 implements p {
    public static Method F;
    public static Method G;
    public static Method H;
    public final Handler A;
    public final Rect B = new Rect();
    public Rect C;
    public boolean D;
    public PopupWindow E;
    public Context f;
    public ListAdapter g;
    public d0 h;
    public int i = -2;
    public int j = -2;
    public int k;
    public int l;
    public int m = 1002;
    public boolean n;
    public boolean o;
    public boolean p;
    public int q = 0;
    public int r = Integer.MAX_VALUE;
    public int s = 0;
    public DataSetObserver t;
    public View u;
    public AdapterView.OnItemClickListener v;
    public final e w = new e();
    public final d x = new d();
    public final c y = new c();
    public final a z = new a();

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            d0 d0Var = i0.this.h;
            if (d0Var != null) {
                d0Var.setListSelectionHidden(true);
                d0Var.requestLayout();
            }
        }
    }

    public class b extends DataSetObserver {
        public b() {
        }

        public void onChanged() {
            if (i0.this.c()) {
                i0.this.a();
            }
        }

        public void onInvalidated() {
            i0.this.dismiss();
        }
    }

    public class c implements AbsListView.OnScrollListener {
        public c() {
        }

        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        public void onScrollStateChanged(AbsListView absListView, int i) {
            boolean z = true;
            if (i == 1) {
                if (i0.this.E.getInputMethodMode() != 2) {
                    z = false;
                }
                if (!z && i0.this.E.getContentView() != null) {
                    i0 i0Var = i0.this;
                    i0Var.A.removeCallbacks(i0Var.w);
                    i0.this.w.run();
                }
            }
        }
    }

    public class d implements View.OnTouchListener {
        public d() {
        }

        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = i0.this.E) != null && popupWindow.isShowing() && x >= 0 && x < i0.this.E.getWidth() && y >= 0 && y < i0.this.E.getHeight()) {
                i0 i0Var = i0.this;
                i0Var.A.postDelayed(i0Var.w, 250);
                return false;
            } else if (action != 1) {
                return false;
            } else {
                i0 i0Var2 = i0.this;
                i0Var2.A.removeCallbacks(i0Var2.w);
                return false;
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        public void run() {
            d0 d0Var = i0.this.h;
            if (d0Var != null) {
                AtomicInteger atomicInteger = l.a;
                if (d0Var.isAttachedToWindow() && i0.this.h.getCount() > i0.this.h.getChildCount()) {
                    int childCount = i0.this.h.getChildCount();
                    i0 i0Var = i0.this;
                    if (childCount <= i0Var.r) {
                        i0Var.E.setInputMethodMode(2);
                        i0.this.a();
                    }
                }
            }
        }
    }

    static {
        Class cls = Boolean.TYPE;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 <= 28) {
            try {
                F = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", cls);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                H = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (i2 <= 23) {
            try {
                G = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, cls);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public i0(Context context, AttributeSet attributeSet, int i2, int i3) {
        this.f = context;
        this.A = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s0.b.b.o, i2, i3);
        this.k = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.l = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.n = true;
        }
        obtainStyledAttributes.recycle();
        o oVar = new o(context, attributeSet, i2, i3);
        this.E = oVar;
        oVar.setInputMethodMode(1);
    }

    @Override // s0.b.g.i.p
    public void a() {
        int i2;
        int i3;
        int i4;
        d0 d0Var;
        int i5;
        int i6 = Build.VERSION.SDK_INT;
        if (this.h == null) {
            d0 q2 = q(this.f, !this.D);
            this.h = q2;
            q2.setAdapter(this.g);
            this.h.setOnItemClickListener(this.v);
            this.h.setFocusable(true);
            this.h.setFocusableInTouchMode(true);
            this.h.setOnItemSelectedListener(new h0(this));
            this.h.setOnScrollListener(this.y);
            this.E.setContentView(this.h);
        } else {
            ViewGroup viewGroup = (ViewGroup) this.E.getContentView();
        }
        Drawable background = this.E.getBackground();
        int i7 = 0;
        if (background != null) {
            background.getPadding(this.B);
            Rect rect = this.B;
            int i8 = rect.top;
            i2 = rect.bottom + i8;
            if (!this.n) {
                this.l = -i8;
            }
        } else {
            this.B.setEmpty();
            i2 = 0;
        }
        boolean z2 = this.E.getInputMethodMode() == 2;
        View view = this.u;
        int i9 = this.l;
        if (i6 <= 23) {
            Method method = G;
            if (method != null) {
                try {
                    i3 = ((Integer) method.invoke(this.E, view, Integer.valueOf(i9), Boolean.valueOf(z2))).intValue();
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
                }
            }
            i3 = this.E.getMaxAvailableHeight(view, i9);
        } else {
            i3 = this.E.getMaxAvailableHeight(view, i9, z2);
        }
        if (this.i == -1) {
            i4 = i3 + i2;
        } else {
            int i10 = this.j;
            if (i10 != -2) {
                i5 = 1073741824;
                if (i10 == -1) {
                    int i11 = this.f.getResources().getDisplayMetrics().widthPixels;
                    Rect rect2 = this.B;
                    i10 = i11 - (rect2.left + rect2.right);
                }
            } else {
                int i12 = this.f.getResources().getDisplayMetrics().widthPixels;
                Rect rect3 = this.B;
                i10 = i12 - (rect3.left + rect3.right);
                i5 = RecyclerView.UNDEFINED_DURATION;
            }
            int a2 = this.h.a(View.MeasureSpec.makeMeasureSpec(i10, i5), i3 - 0, -1);
            i4 = a2 + (a2 > 0 ? this.h.getPaddingBottom() + this.h.getPaddingTop() + i2 + 0 : 0);
        }
        boolean z3 = this.E.getInputMethodMode() == 2;
        s0.h.b.c.a0(this.E, this.m);
        if (this.E.isShowing()) {
            View view2 = this.u;
            AtomicInteger atomicInteger = l.a;
            if (view2.isAttachedToWindow()) {
                int i13 = this.j;
                if (i13 == -1) {
                    i13 = -1;
                } else if (i13 == -2) {
                    i13 = this.u.getWidth();
                }
                int i14 = this.i;
                if (i14 == -1) {
                    if (!z3) {
                        i4 = -1;
                    }
                    if (z3) {
                        this.E.setWidth(this.j == -1 ? -1 : 0);
                        this.E.setHeight(0);
                    } else {
                        PopupWindow popupWindow = this.E;
                        if (this.j == -1) {
                            i7 = -1;
                        }
                        popupWindow.setWidth(i7);
                        this.E.setHeight(-1);
                    }
                } else if (i14 != -2) {
                    i4 = i14;
                }
                this.E.setOutsideTouchable(true);
                this.E.update(this.u, this.k, this.l, i13 < 0 ? -1 : i13, i4 < 0 ? -1 : i4);
                return;
            }
            return;
        }
        int i15 = this.j;
        if (i15 == -1) {
            i15 = -1;
        } else if (i15 == -2) {
            i15 = this.u.getWidth();
        }
        int i16 = this.i;
        if (i16 == -1) {
            i4 = -1;
        } else if (i16 != -2) {
            i4 = i16;
        }
        this.E.setWidth(i15);
        this.E.setHeight(i4);
        if (i6 <= 28) {
            Method method2 = F;
            if (method2 != null) {
                try {
                    method2.invoke(this.E, Boolean.TRUE);
                } catch (Exception unused2) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            this.E.setIsClippedToScreen(true);
        }
        this.E.setOutsideTouchable(true);
        this.E.setTouchInterceptor(this.x);
        if (this.p) {
            s0.h.b.c.U(this.E, this.o);
        }
        if (i6 <= 28) {
            Method method3 = H;
            if (method3 != null) {
                try {
                    method3.invoke(this.E, this.C);
                } catch (Exception e2) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e2);
                }
            }
        } else {
            this.E.setEpicenterBounds(this.C);
        }
        this.E.showAsDropDown(this.u, this.k, this.l, this.q);
        this.h.setSelection(-1);
        if ((!this.D || this.h.isInTouchMode()) && (d0Var = this.h) != null) {
            d0Var.setListSelectionHidden(true);
            d0Var.requestLayout();
        }
        if (!this.D) {
            this.A.post(this.z);
        }
    }

    public int b() {
        return this.k;
    }

    @Override // s0.b.g.i.p
    public boolean c() {
        return this.E.isShowing();
    }

    @Override // s0.b.g.i.p
    public void dismiss() {
        this.E.dismiss();
        this.E.setContentView(null);
        this.h = null;
        this.A.removeCallbacks(this.w);
    }

    public Drawable f() {
        return this.E.getBackground();
    }

    @Override // s0.b.g.i.p
    public ListView g() {
        return this.h;
    }

    public void i(Drawable drawable) {
        this.E.setBackgroundDrawable(drawable);
    }

    public void j(int i2) {
        this.l = i2;
        this.n = true;
    }

    public void l(int i2) {
        this.k = i2;
    }

    public int n() {
        if (!this.n) {
            return 0;
        }
        return this.l;
    }

    public void p(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.t;
        if (dataSetObserver == null) {
            this.t = new b();
        } else {
            ListAdapter listAdapter2 = this.g;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.g = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.t);
        }
        d0 d0Var = this.h;
        if (d0Var != null) {
            d0Var.setAdapter(this.g);
        }
    }

    public d0 q(Context context, boolean z2) {
        return new d0(context, z2);
    }

    public void r(int i2) {
        Drawable background = this.E.getBackground();
        if (background != null) {
            background.getPadding(this.B);
            Rect rect = this.B;
            this.j = rect.left + rect.right + i2;
            return;
        }
        this.j = i2;
    }

    public void s(boolean z2) {
        this.D = z2;
        this.E.setFocusable(z2);
    }
}
