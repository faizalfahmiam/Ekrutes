package u0.j.b;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import u0.e.i;
import u0.h.j.l;

public abstract class a extends u0.h.j.a {
    public static final Rect n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, RecyclerView.UNDEFINED_DURATION, RecyclerView.UNDEFINED_DURATION);
    public static final b<u0.h.j.v.b> o = new C0236a();
    public static final c<i<u0.h.j.v.b>, u0.h.j.v.b> p = new b();
    public final Rect d = new Rect();
    public final Rect e = new Rect();
    public final Rect f = new Rect();
    public final int[] g = new int[2];
    public final AccessibilityManager h;
    public final View i;
    public c j;
    public int k = RecyclerView.UNDEFINED_DURATION;
    public int l = RecyclerView.UNDEFINED_DURATION;
    private int m = RecyclerView.UNDEFINED_DURATION;

    /* renamed from: u0.j.b.a$a  reason: collision with other inner class name */
    public class C0236a implements b<u0.h.j.v.b> {
        public void a(Object obj, Rect rect) {
            ((u0.h.j.v.b) obj).a.getBoundsInParent(rect);
        }
    }

    public class b implements c<i<u0.h.j.v.b>, u0.h.j.v.b> {
    }

    public class c extends u0.h.j.v.c {
        public c() {
        }

        @Override // u0.h.j.v.c
        public u0.h.j.v.b a(int i) {
            return new u0.h.j.v.b(AccessibilityNodeInfo.obtain(a.this.q(i).a));
        }

        @Override // u0.h.j.v.c
        public u0.h.j.v.b b(int i) {
            int i2 = i == 2 ? a.this.k : a.this.l;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return new u0.h.j.v.b(AccessibilityNodeInfo.obtain(a.this.q(i2).a));
        }

        @Override // u0.h.j.v.c
        public boolean c(int i, int i2, Bundle bundle) {
            int i3;
            a aVar = a.this;
            if (i != -1) {
                boolean z = true;
                if (i2 == 1) {
                    return aVar.v(i);
                }
                if (i2 == 2) {
                    return aVar.k(i);
                }
                if (i2 != 64) {
                    return i2 != 128 ? aVar.r(i, i2, bundle) : aVar.j(i);
                }
                if (!aVar.h.isEnabled() || !aVar.h.isTouchExplorationEnabled() || (i3 = aVar.k) == i) {
                    z = false;
                } else {
                    if (i3 != Integer.MIN_VALUE) {
                        aVar.j(i3);
                    }
                    aVar.k = i;
                    aVar.i.invalidate();
                    aVar.w(i, 32768);
                }
                return z;
            }
            View view = aVar.i;
            AtomicInteger atomicInteger = l.a;
            return view.performAccessibilityAction(i2, bundle);
        }
    }

    public a(View view) {
        if (view != null) {
            this.i = view;
            this.h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
            view.setFocusable(true);
            AtomicInteger atomicInteger = l.a;
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("View may not be null");
    }

    @Override // u0.h.j.a
    public u0.h.j.v.c b(View view) {
        if (this.j == null) {
            this.j = new c();
        }
        return this.j;
    }

    @Override // u0.h.j.a
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // u0.h.j.a
    public void d(View view, u0.h.j.v.b bVar) {
        this.a.onInitializeAccessibilityNodeInfo(view, bVar.a);
        s(bVar);
    }

    public final boolean j(int i2) {
        if (this.k != i2) {
            return false;
        }
        this.k = RecyclerView.UNDEFINED_DURATION;
        this.i.invalidate();
        w(i2, 65536);
        return true;
    }

    public final boolean k(int i2) {
        if (this.l != i2) {
            return false;
        }
        this.l = RecyclerView.UNDEFINED_DURATION;
        u(i2, false);
        w(i2, 8);
        return true;
    }

    public final u0.h.j.v.b l(int i2) {
        AccessibilityNodeInfo accessibilityNodeInfo;
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
        u0.h.j.v.b bVar = new u0.h.j.v.b(obtain);
        obtain.setEnabled(true);
        bVar.a.setFocusable(true);
        bVar.a.setClassName("android.view.View");
        Rect rect = n;
        bVar.a.setBoundsInParent(rect);
        bVar.a.setBoundsInScreen(rect);
        View view = this.i;
        bVar.b = -1;
        bVar.a.setParent(view);
        t(i2, bVar);
        if (bVar.g() == null && bVar.e() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        bVar.a.getBoundsInParent(this.e);
        if (!this.e.equals(rect)) {
            int actions = bVar.a.getActions();
            if ((actions & 64) == 0) {
                int i3 = 128;
                if ((actions & 128) == 0) {
                    bVar.a.setPackageName(this.i.getContext().getPackageName());
                    View view2 = this.i;
                    bVar.c = i2;
                    bVar.a.setSource(view2, i2);
                    boolean z = false;
                    if (this.k == i2) {
                        bVar.a.setAccessibilityFocused(true);
                        accessibilityNodeInfo = bVar.a;
                    } else {
                        bVar.a.setAccessibilityFocused(false);
                        accessibilityNodeInfo = bVar.a;
                        i3 = 64;
                    }
                    accessibilityNodeInfo.addAction(i3);
                    boolean z2 = this.l == i2;
                    if (z2) {
                        bVar.a.addAction(2);
                    } else if (bVar.a.isFocusable()) {
                        bVar.a.addAction(1);
                    }
                    bVar.a.setFocused(z2);
                    this.i.getLocationOnScreen(this.g);
                    bVar.a.getBoundsInScreen(this.d);
                    if (this.d.equals(rect)) {
                        bVar.a.getBoundsInParent(this.d);
                        if (bVar.b != -1) {
                            u0.h.j.v.b bVar2 = new u0.h.j.v.b(AccessibilityNodeInfo.obtain());
                            for (int i4 = bVar.b; i4 != -1; i4 = bVar2.b) {
                                View view3 = this.i;
                                bVar2.b = -1;
                                bVar2.a.setParent(view3, -1);
                                bVar2.a.setBoundsInParent(n);
                                t(i4, bVar2);
                                bVar2.a.getBoundsInParent(this.e);
                                Rect rect2 = this.d;
                                Rect rect3 = this.e;
                                rect2.offset(rect3.left, rect3.top);
                            }
                            bVar2.a.recycle();
                        }
                        this.d.offset(this.g[0] - this.i.getScrollX(), this.g[1] - this.i.getScrollY());
                    }
                    if (this.i.getLocalVisibleRect(this.f)) {
                        this.f.offset(this.g[0] - this.i.getScrollX(), this.g[1] - this.i.getScrollY());
                        if (this.d.intersect(this.f)) {
                            bVar.a.setBoundsInScreen(this.d);
                            Rect rect4 = this.d;
                            if (rect4 != null && !rect4.isEmpty() && this.i.getWindowVisibility() == 0) {
                                View view4 = this.i;
                                while (true) {
                                    ViewParent parent = view4.getParent();
                                    if (parent instanceof View) {
                                        view4 = (View) parent;
                                        if (view4.getAlpha() > 0.0f) {
                                            if (view4.getVisibility() != 0) {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else if (parent != null) {
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                bVar.a.setVisibleToUser(true);
                            }
                        }
                    }
                    return bVar;
                }
                throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            }
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
    }

    public final boolean m(MotionEvent motionEvent) {
        int i2;
        if (this.h.isEnabled() && this.h.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                int n2 = n(motionEvent.getX(), motionEvent.getY());
                int i3 = this.m;
                if (i3 != n2) {
                    this.m = n2;
                    w(n2, 128);
                    w(i3, 256);
                }
                if (n2 != Integer.MIN_VALUE) {
                    return true;
                }
            } else if (action != 10 || (i2 = this.m) == Integer.MIN_VALUE) {
                return false;
            } else {
                if (i2 != Integer.MIN_VALUE) {
                    this.m = RecyclerView.UNDEFINED_DURATION;
                    w(RecyclerView.UNDEFINED_DURATION, 128);
                    w(i2, 256);
                }
                return true;
            }
        }
        return false;
    }

    public abstract int n(float f2, float f3);

    public abstract void o(List<Integer> list);

    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0146, code lost:
        if (r13 < ((r17 * r17) + ((r12 * 13) * r12))) goto L_0x0148;
     */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0152 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x014d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean p(int r20, android.graphics.Rect r21) {
        /*
        // Method dump skipped, instructions count: 496
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.j.b.a.p(int, android.graphics.Rect):boolean");
    }

    public u0.h.j.v.b q(int i2) {
        if (i2 != -1) {
            return l(i2);
        }
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(this.i);
        u0.h.j.v.b bVar = new u0.h.j.v.b(obtain);
        View view = this.i;
        AtomicInteger atomicInteger = l.a;
        view.onInitializeAccessibilityNodeInfo(obtain);
        ArrayList arrayList = new ArrayList();
        o(arrayList);
        if (bVar.a.getChildCount() <= 0 || arrayList.size() <= 0) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                bVar.a.addChild(this.i, ((Integer) arrayList.get(i3)).intValue());
            }
            return bVar;
        }
        throw new RuntimeException("Views cannot have both real and virtual children");
    }

    public abstract boolean r(int i2, int i3, Bundle bundle);

    public void s(u0.h.j.v.b bVar) {
    }

    public abstract void t(int i2, u0.h.j.v.b bVar);

    public void u(int i2, boolean z) {
    }

    public final boolean v(int i2) {
        int i3;
        if ((!this.i.isFocused() && !this.i.requestFocus()) || (i3 = this.l) == i2) {
            return false;
        }
        if (i3 != Integer.MIN_VALUE) {
            k(i3);
        }
        if (i2 == Integer.MIN_VALUE) {
            return false;
        }
        this.l = i2;
        u(i2, true);
        w(i2, 8);
        return true;
    }

    public final boolean w(int i2, int i3) {
        ViewParent parent;
        AccessibilityEvent accessibilityEvent;
        if (i2 == Integer.MIN_VALUE || !this.h.isEnabled() || (parent = this.i.getParent()) == null) {
            return false;
        }
        if (i2 != -1) {
            accessibilityEvent = AccessibilityEvent.obtain(i3);
            u0.h.j.v.b q = q(i2);
            accessibilityEvent.getText().add(q.g());
            accessibilityEvent.setContentDescription(q.e());
            accessibilityEvent.setScrollable(q.a.isScrollable());
            accessibilityEvent.setPassword(q.a.isPassword());
            accessibilityEvent.setEnabled(q.a.isEnabled());
            accessibilityEvent.setChecked(q.a.isChecked());
            if (!accessibilityEvent.getText().isEmpty() || accessibilityEvent.getContentDescription() != null) {
                accessibilityEvent.setClassName(q.a.getClassName());
                accessibilityEvent.setSource(this.i, i2);
                accessibilityEvent.setPackageName(this.i.getContext().getPackageName());
            } else {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
        } else {
            accessibilityEvent = AccessibilityEvent.obtain(i3);
            this.i.onInitializeAccessibilityEvent(accessibilityEvent);
        }
        return parent.requestSendAccessibilityEvent(this.i, accessibilityEvent);
    }

    public final void x(int i2) {
        int i3 = this.m;
        if (i3 != i2) {
            this.m = i2;
            w(i2, 128);
            w(i3, 256);
        }
    }
}
