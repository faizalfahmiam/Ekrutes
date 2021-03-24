package s0.b.g.i;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import s0.b.g.i.m;
import s0.b.h.j0;
import s0.b.h.k0;
import s0.h.j.l;

public final class d extends k implements m, View.OnKeyListener, PopupWindow.OnDismissListener {
    public boolean A;
    public boolean B;
    public m.a C;
    public ViewTreeObserver D;
    public PopupWindow.OnDismissListener E;
    public boolean F;
    public final Context g;
    public final int h;
    public final int i;
    public final int j;
    public final boolean k;
    public final Handler l;
    public final List<g> m = new ArrayList();
    public final List<C0204d> n = new ArrayList();
    public final ViewTreeObserver.OnGlobalLayoutListener o = new a();
    public final View.OnAttachStateChangeListener p = new b();
    public final j0 q = new c();
    public int r;
    public int s;
    public View t;
    public View u;
    public int v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        public void onGlobalLayout() {
            if (d.this.c() && d.this.n.size() > 0 && !d.this.n.get(0).a.D) {
                View view = d.this.u;
                if (view == null || !view.isShown()) {
                    d.this.dismiss();
                    return;
                }
                for (C0204d dVar : d.this.n) {
                    dVar.a.a();
                }
            }
        }
    }

    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        public void onViewAttachedToWindow(View view) {
        }

        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = d.this.D;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    d.this.D = view.getViewTreeObserver();
                }
                d dVar = d.this;
                dVar.D.removeGlobalOnLayoutListener(dVar.o);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public class c implements j0 {

        public class a implements Runnable {
            public final /* synthetic */ C0204d f;
            public final /* synthetic */ MenuItem g;
            public final /* synthetic */ g h;

            public a(C0204d dVar, MenuItem menuItem, g gVar) {
                this.f = dVar;
                this.g = menuItem;
                this.h = gVar;
            }

            public void run() {
                C0204d dVar = this.f;
                if (dVar != null) {
                    d.this.F = true;
                    dVar.b.c(false);
                    d.this.F = false;
                }
                if (this.g.isEnabled() && this.g.hasSubMenu()) {
                    this.h.r(this.g, 4);
                }
            }
        }

        public c() {
        }

        @Override // s0.b.h.j0
        public void d(g gVar, MenuItem menuItem) {
            C0204d dVar = null;
            d.this.l.removeCallbacksAndMessages(null);
            int size = d.this.n.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (gVar == d.this.n.get(i).b) {
                    break;
                } else {
                    i++;
                }
            }
            if (i != -1) {
                int i2 = i + 1;
                if (i2 < d.this.n.size()) {
                    dVar = d.this.n.get(i2);
                }
                d.this.l.postAtTime(new a(dVar, menuItem, gVar), gVar, SystemClock.uptimeMillis() + 200);
            }
        }

        @Override // s0.b.h.j0
        public void e(g gVar, MenuItem menuItem) {
            d.this.l.removeCallbacksAndMessages(gVar);
        }
    }

    /* renamed from: s0.b.g.i.d$d  reason: collision with other inner class name */
    public static class C0204d {
        public final k0 a;
        public final g b;
        public final int c;

        public C0204d(k0 k0Var, g gVar, int i) {
            this.a = k0Var;
            this.b = gVar;
            this.c = i;
        }
    }

    public d(Context context, View view, int i2, int i3, boolean z2) {
        int i4 = 0;
        this.r = 0;
        this.s = 0;
        this.g = context;
        this.t = view;
        this.i = i2;
        this.j = i3;
        this.k = z2;
        this.A = false;
        AtomicInteger atomicInteger = l.a;
        this.v = view.getLayoutDirection() != 1 ? 1 : i4;
        Resources resources = context.getResources();
        this.h = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.l = new Handler();
    }

    @Override // s0.b.g.i.p
    public void a() {
        if (!c()) {
            for (g gVar : this.m) {
                w(gVar);
            }
            this.m.clear();
            View view = this.t;
            this.u = view;
            if (view != null) {
                boolean z2 = this.D == null;
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.D = viewTreeObserver;
                if (z2) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.o);
                }
                this.u.addOnAttachStateChangeListener(this.p);
            }
        }
    }

    @Override // s0.b.g.i.m
    public void b(g gVar, boolean z2) {
        int i2;
        int size = this.n.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (gVar == this.n.get(i3).b) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            int i4 = i3 + 1;
            if (i4 < this.n.size()) {
                this.n.get(i4).b.c(false);
            }
            C0204d remove = this.n.remove(i3);
            remove.b.u(this);
            if (this.F) {
                k0 k0Var = remove.a;
                Objects.requireNonNull(k0Var);
                if (Build.VERSION.SDK_INT >= 23) {
                    k0Var.E.setExitTransition(null);
                }
                remove.a.E.setAnimationStyle(0);
            }
            remove.a.dismiss();
            int size2 = this.n.size();
            if (size2 > 0) {
                i2 = this.n.get(size2 - 1).c;
            } else {
                View view = this.t;
                AtomicInteger atomicInteger = l.a;
                i2 = view.getLayoutDirection() == 1 ? 0 : 1;
            }
            this.v = i2;
            if (size2 == 0) {
                dismiss();
                m.a aVar = this.C;
                if (aVar != null) {
                    aVar.b(gVar, true);
                }
                ViewTreeObserver viewTreeObserver = this.D;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.D.removeGlobalOnLayoutListener(this.o);
                    }
                    this.D = null;
                }
                this.u.removeOnAttachStateChangeListener(this.p);
                this.E.onDismiss();
            } else if (z2) {
                this.n.get(0).b.c(false);
            }
        }
    }

    @Override // s0.b.g.i.p
    public boolean c() {
        return this.n.size() > 0 && this.n.get(0).a.c();
    }

    @Override // s0.b.g.i.p
    public void dismiss() {
        int size = this.n.size();
        if (size > 0) {
            C0204d[] dVarArr = (C0204d[]) this.n.toArray(new C0204d[size]);
            for (int i2 = size - 1; i2 >= 0; i2--) {
                C0204d dVar = dVarArr[i2];
                if (dVar.a.c()) {
                    dVar.a.dismiss();
                }
            }
        }
    }

    @Override // s0.b.g.i.m
    public boolean e(r rVar) {
        for (C0204d dVar : this.n) {
            if (rVar == dVar.b) {
                dVar.a.h.requestFocus();
                return true;
            }
        }
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        rVar.b(this, this.g);
        if (c()) {
            w(rVar);
        } else {
            this.m.add(rVar);
        }
        m.a aVar = this.C;
        if (aVar != null) {
            aVar.c(rVar);
        }
        return true;
    }

    @Override // s0.b.g.i.m
    public void f(boolean z2) {
        for (C0204d dVar : this.n) {
            ListAdapter adapter = dVar.a.h.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((f) adapter).notifyDataSetChanged();
        }
    }

    @Override // s0.b.g.i.p
    public ListView g() {
        if (this.n.isEmpty()) {
            return null;
        }
        List<C0204d> list = this.n;
        return list.get(list.size() - 1).a.h;
    }

    @Override // s0.b.g.i.m
    public boolean h() {
        return false;
    }

    @Override // s0.b.g.i.m
    public void k(m.a aVar) {
        this.C = aVar;
    }

    @Override // s0.b.g.i.k
    public void l(g gVar) {
        gVar.b(this, this.g);
        if (c()) {
            w(gVar);
        } else {
            this.m.add(gVar);
        }
    }

    @Override // s0.b.g.i.k
    public boolean m() {
        return false;
    }

    @Override // s0.b.g.i.k
    public void o(View view) {
        if (this.t != view) {
            this.t = view;
            int i2 = this.r;
            AtomicInteger atomicInteger = l.a;
            this.s = Gravity.getAbsoluteGravity(i2, view.getLayoutDirection());
        }
    }

    public void onDismiss() {
        C0204d dVar;
        int size = this.n.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                dVar = null;
                break;
            }
            dVar = this.n.get(i2);
            if (!dVar.a.c()) {
                break;
            }
            i2++;
        }
        if (dVar != null) {
            dVar.b.c(false);
        }
    }

    public boolean onKey(View view, int i2, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i2 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // s0.b.g.i.k
    public void p(boolean z2) {
        this.A = z2;
    }

    @Override // s0.b.g.i.k
    public void q(int i2) {
        if (this.r != i2) {
            this.r = i2;
            View view = this.t;
            AtomicInteger atomicInteger = l.a;
            this.s = Gravity.getAbsoluteGravity(i2, view.getLayoutDirection());
        }
    }

    @Override // s0.b.g.i.k
    public void r(int i2) {
        this.w = true;
        this.y = i2;
    }

    @Override // s0.b.g.i.k
    public void s(PopupWindow.OnDismissListener onDismissListener) {
        this.E = onDismissListener;
    }

    @Override // s0.b.g.i.k
    public void t(boolean z2) {
        this.B = z2;
    }

    @Override // s0.b.g.i.k
    public void u(int i2) {
        this.x = true;
        this.z = i2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0147, code lost:
        if (((r9.getWidth() + r11[0]) + r5) > r10.right) goto L_0x0152;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x014e, code lost:
        if ((r11[0] - r5) < 0) goto L_0x0150;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0152, code lost:
        r9 = 0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x01b9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void w(s0.b.g.i.g r17) {
        /*
        // Method dump skipped, instructions count: 536
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.b.g.i.d.w(s0.b.g.i.g):void");
    }
}
