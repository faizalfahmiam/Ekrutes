package s0.b.h;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import com.karumi.dexter.R;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicInteger;
import s0.h.j.l;
import s0.h.j.p;

public class y0 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static y0 o;
    public static y0 p;
    public final View f;
    public final CharSequence g;
    public final int h;
    public final Runnable i = new a();
    public final Runnable j = new b();
    public int k;
    public int l;
    public z0 m;
    public boolean n;

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            y0.this.d(false);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        public void run() {
            y0.this.b();
        }
    }

    public y0(View view, CharSequence charSequence) {
        this.f = view;
        this.g = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = p.a;
        this.h = Build.VERSION.SDK_INT >= 28 ? viewConfiguration.getScaledHoverSlop() : viewConfiguration.getScaledTouchSlop() / 2;
        a();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void c(y0 y0Var) {
        y0 y0Var2 = o;
        if (y0Var2 != null) {
            y0Var2.f.removeCallbacks(y0Var2.i);
        }
        o = y0Var;
        if (y0Var != null) {
            y0Var.f.postDelayed(y0Var.i, (long) ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        this.k = Integer.MAX_VALUE;
        this.l = Integer.MAX_VALUE;
    }

    public void b() {
        if (p == this) {
            p = null;
            z0 z0Var = this.m;
            if (z0Var != null) {
                z0Var.a();
                this.m = null;
                a();
                this.f.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (o == this) {
            c(null);
        }
        this.f.removeCallbacks(this.j);
    }

    public void d(boolean z) {
        int i2;
        int i3;
        long j2;
        View view = this.f;
        AtomicInteger atomicInteger = l.a;
        if (view.isAttachedToWindow()) {
            c(null);
            y0 y0Var = p;
            if (y0Var != null) {
                y0Var.b();
            }
            p = this;
            this.n = z;
            z0 z0Var = new z0(this.f.getContext());
            this.m = z0Var;
            View view2 = this.f;
            int i4 = this.k;
            int i5 = this.l;
            boolean z2 = this.n;
            CharSequence charSequence = this.g;
            if (z0Var.b.getParent() != null) {
                z0Var.a();
            }
            z0Var.c.setText(charSequence);
            WindowManager.LayoutParams layoutParams = z0Var.d;
            layoutParams.token = view2.getApplicationWindowToken();
            int dimensionPixelOffset = z0Var.a.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view2.getWidth() < dimensionPixelOffset) {
                i4 = view2.getWidth() / 2;
            }
            if (view2.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = z0Var.a.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                i2 = i5 + dimensionPixelOffset2;
                i3 = i5 - dimensionPixelOffset2;
            } else {
                i2 = view2.getHeight();
                i3 = 0;
            }
            layoutParams.gravity = 49;
            int dimensionPixelOffset3 = z0Var.a.getResources().getDimensionPixelOffset(z2 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view2.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                Context context = view2.getContext();
                while (true) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else if (context instanceof Activity) {
                        rootView = ((Activity) context).getWindow().getDecorView();
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
            } else {
                rootView.getWindowVisibleDisplayFrame(z0Var.e);
                Rect rect = z0Var.e;
                if (rect.left < 0 && rect.top < 0) {
                    Resources resources = z0Var.a.getResources();
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    z0Var.e.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                rootView.getLocationOnScreen(z0Var.g);
                view2.getLocationOnScreen(z0Var.f);
                int[] iArr = z0Var.f;
                int i6 = iArr[0];
                int[] iArr2 = z0Var.g;
                iArr[0] = i6 - iArr2[0];
                iArr[1] = iArr[1] - iArr2[1];
                layoutParams.x = (iArr[0] + i4) - (rootView.getWidth() / 2);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                z0Var.b.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredHeight = z0Var.b.getMeasuredHeight();
                int[] iArr3 = z0Var.f;
                int i7 = ((iArr3[1] + i3) - dimensionPixelOffset3) - measuredHeight;
                int i8 = iArr3[1] + i2 + dimensionPixelOffset3;
                if (!z2 ? measuredHeight + i8 > z0Var.e.height() : i7 >= 0) {
                    layoutParams.y = i7;
                } else {
                    layoutParams.y = i8;
                }
            }
            ((WindowManager) z0Var.a.getSystemService("window")).addView(z0Var.b, z0Var.d);
            this.f.addOnAttachStateChangeListener(this);
            if (this.n) {
                j2 = 2500;
            } else {
                j2 = ((this.f.getWindowSystemUiVisibility() & 1) == 1 ? 3000 : 15000) - ((long) ViewConfiguration.getLongPressTimeout());
            }
            this.f.removeCallbacks(this.j);
            this.f.postDelayed(this.j, j2);
        }
    }

    public boolean onHover(View view, MotionEvent motionEvent) {
        boolean z;
        if (this.m != null && this.n) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                a();
                b();
            }
        } else if (this.f.isEnabled() && this.m == null) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (Math.abs(x - this.k) > this.h || Math.abs(y - this.l) > this.h) {
                this.k = x;
                this.l = y;
                z = true;
            } else {
                z = false;
            }
            if (z) {
                c(this);
            }
        }
        return false;
    }

    public boolean onLongClick(View view) {
        this.k = view.getWidth() / 2;
        this.l = view.getHeight() / 2;
        d(true);
        return true;
    }

    public void onViewAttachedToWindow(View view) {
    }

    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
