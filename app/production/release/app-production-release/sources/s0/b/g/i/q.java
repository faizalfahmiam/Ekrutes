package s0.b.g.i;

import android.content.Context;
import android.content.res.Resources;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.PopupWindow;
import com.karumi.dexter.R;
import s0.b.g.i.m;
import s0.b.h.k0;

public final class q extends k implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, m, View.OnKeyListener {
    public final Context g;
    public final g h;
    public final f i;
    public final boolean j;
    public final int k;
    public final int l;
    public final int m;
    public final k0 n;
    public final ViewTreeObserver.OnGlobalLayoutListener o = new a();
    public final View.OnAttachStateChangeListener p = new b();
    public PopupWindow.OnDismissListener q;
    public View r;
    public View s;
    public m.a t;
    public ViewTreeObserver u;
    public boolean v;
    public boolean w;
    public int x;
    public int y = 0;
    public boolean z;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        public void onGlobalLayout() {
            if (q.this.c()) {
                q qVar = q.this;
                if (!qVar.n.D) {
                    View view = qVar.s;
                    if (view == null || !view.isShown()) {
                        q.this.dismiss();
                    } else {
                        q.this.n.a();
                    }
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
            ViewTreeObserver viewTreeObserver = q.this.u;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    q.this.u = view.getViewTreeObserver();
                }
                q qVar = q.this;
                qVar.u.removeGlobalOnLayoutListener(qVar.o);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public q(Context context, g gVar, View view, int i2, int i3, boolean z2) {
        this.g = context;
        this.h = gVar;
        this.j = z2;
        this.i = new f(gVar, LayoutInflater.from(context), z2, R.layout.abc_popup_menu_item_layout);
        this.l = i2;
        this.m = i3;
        Resources resources = context.getResources();
        this.k = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.r = view;
        this.n = new k0(context, null, i2, i3);
        gVar.b(this, context);
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x00c9 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00ca  */
    @Override // s0.b.g.i.p
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a() {
        /*
        // Method dump skipped, instructions count: 210
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.b.g.i.q.a():void");
    }

    @Override // s0.b.g.i.m
    public void b(g gVar, boolean z2) {
        if (gVar == this.h) {
            dismiss();
            m.a aVar = this.t;
            if (aVar != null) {
                aVar.b(gVar, z2);
            }
        }
    }

    @Override // s0.b.g.i.p
    public boolean c() {
        return !this.v && this.n.c();
    }

    @Override // s0.b.g.i.p
    public void dismiss() {
        if (c()) {
            this.n.dismiss();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0070  */
    @Override // s0.b.g.i.m
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean e(s0.b.g.i.r r10) {
        /*
        // Method dump skipped, instructions count: 121
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.b.g.i.q.e(s0.b.g.i.r):boolean");
    }

    @Override // s0.b.g.i.m
    public void f(boolean z2) {
        this.w = false;
        f fVar = this.i;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }

    @Override // s0.b.g.i.p
    public ListView g() {
        return this.n.h;
    }

    @Override // s0.b.g.i.m
    public boolean h() {
        return false;
    }

    @Override // s0.b.g.i.m
    public void k(m.a aVar) {
        this.t = aVar;
    }

    @Override // s0.b.g.i.k
    public void l(g gVar) {
    }

    @Override // s0.b.g.i.k
    public void o(View view) {
        this.r = view;
    }

    public void onDismiss() {
        this.v = true;
        this.h.c(true);
        ViewTreeObserver viewTreeObserver = this.u;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.u = this.s.getViewTreeObserver();
            }
            this.u.removeGlobalOnLayoutListener(this.o);
            this.u = null;
        }
        this.s.removeOnAttachStateChangeListener(this.p);
        PopupWindow.OnDismissListener onDismissListener = this.q;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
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
        this.i.h = z2;
    }

    @Override // s0.b.g.i.k
    public void q(int i2) {
        this.y = i2;
    }

    @Override // s0.b.g.i.k
    public void r(int i2) {
        this.n.k = i2;
    }

    @Override // s0.b.g.i.k
    public void s(PopupWindow.OnDismissListener onDismissListener) {
        this.q = onDismissListener;
    }

    @Override // s0.b.g.i.k
    public void t(boolean z2) {
        this.z = z2;
    }

    @Override // s0.b.g.i.k
    public void u(int i2) {
        k0 k0Var = this.n;
        k0Var.l = i2;
        k0Var.n = true;
    }
}
