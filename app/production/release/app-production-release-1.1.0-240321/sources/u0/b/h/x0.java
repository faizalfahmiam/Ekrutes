package u0.b.h;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.karumi.dexter.R;
import java.util.Objects;
import u0.b.b;
import u0.b.g.i.g;
import u0.b.g.i.i;
import u0.b.g.i.m;
import u0.h.j.l;
import u0.h.j.q;
import u0.h.j.s;

public class x0 implements b0 {
    public Toolbar a;
    public int b;
    public View c;
    public View d;
    public Drawable e;
    public Drawable f;
    public Drawable g;
    public boolean h;
    public CharSequence i;
    public CharSequence j;
    public CharSequence k;
    public Window.Callback l;
    public boolean m;
    public c n;
    public int o = 0;
    public Drawable p;

    public class a extends s {
        public boolean a = false;
        public final /* synthetic */ int b;

        public a(int i) {
            this.b = i;
        }

        @Override // u0.h.j.s, u0.h.j.r
        public void a(View view) {
            this.a = true;
        }

        @Override // u0.h.j.r
        public void b(View view) {
            if (!this.a) {
                x0.this.a.setVisibility(this.b);
            }
        }

        @Override // u0.h.j.s, u0.h.j.r
        public void c(View view) {
            x0.this.a.setVisibility(0);
        }
    }

    public x0(Toolbar toolbar, boolean z) {
        Drawable drawable;
        this.a = toolbar;
        this.i = toolbar.getTitle();
        this.j = toolbar.getSubtitle();
        this.h = this.i != null;
        this.g = toolbar.getNavigationIcon();
        String str = null;
        v0 q = v0.q(toolbar.getContext(), null, b.a, R.attr.actionBarStyle, 0);
        int i2 = 15;
        this.p = q.g(15);
        if (z) {
            CharSequence n2 = q.n(27);
            if (!TextUtils.isEmpty(n2)) {
                this.h = true;
                this.i = n2;
                if ((this.b & 8) != 0) {
                    this.a.setTitle(n2);
                }
            }
            CharSequence n3 = q.n(25);
            if (!TextUtils.isEmpty(n3)) {
                this.j = n3;
                if ((this.b & 8) != 0) {
                    this.a.setSubtitle(n3);
                }
            }
            Drawable g2 = q.g(20);
            if (g2 != null) {
                this.f = g2;
                A();
            }
            Drawable g3 = q.g(17);
            if (g3 != null) {
                this.e = g3;
                A();
            }
            if (this.g == null && (drawable = this.p) != null) {
                this.g = drawable;
                z();
            }
            p(q.j(10, 0));
            int l2 = q.l(9, 0);
            if (l2 != 0) {
                View inflate = LayoutInflater.from(this.a.getContext()).inflate(l2, (ViewGroup) this.a, false);
                View view = this.d;
                if (!(view == null || (this.b & 16) == 0)) {
                    this.a.removeView(view);
                }
                this.d = inflate;
                if (!(inflate == null || (this.b & 16) == 0)) {
                    this.a.addView(inflate);
                }
                p(this.b | 16);
            }
            int k2 = q.k(13, 0);
            if (k2 > 0) {
                ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                layoutParams.height = k2;
                this.a.setLayoutParams(layoutParams);
            }
            int e2 = q.e(7, -1);
            int e3 = q.e(3, -1);
            if (e2 >= 0 || e3 >= 0) {
                Toolbar toolbar2 = this.a;
                int max = Math.max(e2, 0);
                int max2 = Math.max(e3, 0);
                toolbar2.d();
                toolbar2.y.a(max, max2);
            }
            int l3 = q.l(28, 0);
            if (l3 != 0) {
                Toolbar toolbar3 = this.a;
                Context context = toolbar3.getContext();
                toolbar3.q = l3;
                TextView textView = toolbar3.g;
                if (textView != null) {
                    textView.setTextAppearance(context, l3);
                }
            }
            int l4 = q.l(26, 0);
            if (l4 != 0) {
                Toolbar toolbar4 = this.a;
                Context context2 = toolbar4.getContext();
                toolbar4.r = l4;
                TextView textView2 = toolbar4.h;
                if (textView2 != null) {
                    textView2.setTextAppearance(context2, l4);
                }
            }
            int l5 = q.l(22, 0);
            if (l5 != 0) {
                this.a.setPopupTheme(l5);
            }
        } else {
            if (this.a.getNavigationIcon() != null) {
                this.p = this.a.getNavigationIcon();
            } else {
                i2 = 11;
            }
            this.b = i2;
        }
        q.b.recycle();
        if (R.string.abc_action_bar_up_description != this.o) {
            this.o = R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(this.a.getNavigationContentDescription())) {
                int i3 = this.o;
                this.k = i3 != 0 ? c().getString(i3) : str;
                y();
            }
        }
        this.k = this.a.getNavigationContentDescription();
        this.a.setNavigationOnClickListener(new w0(this));
    }

    public final void A() {
        Drawable drawable;
        int i2 = this.b;
        if ((i2 & 2) == 0) {
            drawable = null;
        } else if ((i2 & 1) == 0 || (drawable = this.f) == null) {
            drawable = this.e;
        }
        this.a.setLogo(drawable);
    }

    @Override // u0.b.h.b0
    public void a(Menu menu, m.a aVar) {
        i iVar;
        if (this.n == null) {
            c cVar = new c(this.a.getContext());
            this.n = cVar;
            Objects.requireNonNull(cVar);
        }
        c cVar2 = this.n;
        cVar2.j = aVar;
        Toolbar toolbar = this.a;
        g gVar = (g) menu;
        if (gVar != null || toolbar.f != null) {
            toolbar.f();
            g gVar2 = toolbar.f.u;
            if (gVar2 != gVar) {
                if (gVar2 != null) {
                    gVar2.u(toolbar.O);
                    gVar2.u(toolbar.P);
                }
                if (toolbar.P == null) {
                    toolbar.P = new Toolbar.d();
                }
                cVar2.v = true;
                if (gVar != null) {
                    gVar.b(cVar2, toolbar.o);
                    gVar.b(toolbar.P, toolbar.o);
                } else {
                    cVar2.d(toolbar.o, null);
                    Toolbar.d dVar = toolbar.P;
                    g gVar3 = dVar.f;
                    if (!(gVar3 == null || (iVar = dVar.g) == null)) {
                        gVar3.d(iVar);
                    }
                    dVar.f = null;
                    cVar2.f(true);
                    toolbar.P.f(true);
                }
                toolbar.f.setPopupTheme(toolbar.p);
                toolbar.f.setPresenter(cVar2);
                toolbar.O = cVar2;
            }
        }
    }

    @Override // u0.b.h.b0
    public boolean b() {
        return this.a.o();
    }

    @Override // u0.b.h.b0
    public Context c() {
        return this.a.getContext();
    }

    @Override // u0.b.h.b0
    public void collapseActionView() {
        Toolbar.d dVar = this.a.P;
        i iVar = dVar == null ? null : dVar.g;
        if (iVar != null) {
            iVar.collapseActionView();
        }
    }

    @Override // u0.b.h.b0
    public void d() {
        this.m = true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0021 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // u0.b.h.b0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean e() {
        /*
            r4 = this;
            androidx.appcompat.widget.Toolbar r0 = r4.a
            androidx.appcompat.widget.ActionMenuView r0 = r0.f
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0022
            u0.b.h.c r0 = r0.y
            if (r0 == 0) goto L_0x001e
            u0.b.h.c$c r3 = r0.A
            if (r3 != 0) goto L_0x0019
            boolean r0 = r0.m()
            if (r0 == 0) goto L_0x0017
            goto L_0x0019
        L_0x0017:
            r0 = 0
            goto L_0x001a
        L_0x0019:
            r0 = 1
        L_0x001a:
            if (r0 == 0) goto L_0x001e
            r0 = 1
            goto L_0x001f
        L_0x001e:
            r0 = 0
        L_0x001f:
            if (r0 == 0) goto L_0x0022
            r1 = 1
        L_0x0022:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.b.h.x0.e():boolean");
    }

    @Override // u0.b.h.b0
    public boolean f() {
        ActionMenuView actionMenuView = this.a.f;
        if (actionMenuView == null) {
            return false;
        }
        c cVar = actionMenuView.y;
        if (cVar != null && cVar.g()) {
            return true;
        }
        return false;
    }

    @Override // u0.b.h.b0
    public boolean g() {
        return this.a.u();
    }

    @Override // u0.b.h.b0
    public CharSequence getTitle() {
        return this.a.getTitle();
    }

    @Override // u0.b.h.b0
    public boolean h() {
        ActionMenuView actionMenuView;
        Toolbar toolbar = this.a;
        return toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f) != null && actionMenuView.x;
    }

    @Override // u0.b.h.b0
    public void i() {
        c cVar;
        ActionMenuView actionMenuView = this.a.f;
        if (actionMenuView != null && (cVar = actionMenuView.y) != null) {
            cVar.a();
        }
    }

    @Override // u0.b.h.b0
    public void j(m.a aVar, g.a aVar2) {
        Toolbar toolbar = this.a;
        toolbar.Q = aVar;
        toolbar.R = aVar2;
        ActionMenuView actionMenuView = toolbar.f;
        if (actionMenuView != null) {
            actionMenuView.z = aVar;
            actionMenuView.A = aVar2;
        }
    }

    @Override // u0.b.h.b0
    public void k(int i2) {
        this.a.setVisibility(i2);
    }

    @Override // u0.b.h.b0
    public void l(o0 o0Var) {
        Toolbar toolbar;
        View view = this.c;
        if (view != null && view.getParent() == (toolbar = this.a)) {
            toolbar.removeView(this.c);
        }
        this.c = null;
    }

    @Override // u0.b.h.b0
    public ViewGroup m() {
        return this.a;
    }

    @Override // u0.b.h.b0
    public void n(boolean z) {
    }

    @Override // u0.b.h.b0
    public boolean o() {
        Toolbar.d dVar = this.a.P;
        return (dVar == null || dVar.g == null) ? false : true;
    }

    @Override // u0.b.h.b0
    public void p(int i2) {
        View view;
        CharSequence charSequence;
        Toolbar toolbar;
        int i3 = this.b ^ i2;
        this.b = i2;
        if (i3 != 0) {
            if ((i3 & 4) != 0) {
                if ((i2 & 4) != 0) {
                    y();
                }
                z();
            }
            if ((i3 & 3) != 0) {
                A();
            }
            if ((i3 & 8) != 0) {
                if ((i2 & 8) != 0) {
                    this.a.setTitle(this.i);
                    toolbar = this.a;
                    charSequence = this.j;
                } else {
                    charSequence = null;
                    this.a.setTitle((CharSequence) null);
                    toolbar = this.a;
                }
                toolbar.setSubtitle(charSequence);
            }
            if ((i3 & 16) != 0 && (view = this.d) != null) {
                if ((i2 & 16) != 0) {
                    this.a.addView(view);
                } else {
                    this.a.removeView(view);
                }
            }
        }
    }

    @Override // u0.b.h.b0
    public int q() {
        return this.b;
    }

    @Override // u0.b.h.b0
    public Menu r() {
        return this.a.getMenu();
    }

    @Override // u0.b.h.b0
    public void s(int i2) {
        this.f = i2 != 0 ? u0.b.d.a.a.b(c(), i2) : null;
        A();
    }

    @Override // u0.b.h.b0
    public void setIcon(int i2) {
        this.e = i2 != 0 ? u0.b.d.a.a.b(c(), i2) : null;
        A();
    }

    @Override // u0.b.h.b0
    public void setIcon(Drawable drawable) {
        this.e = drawable;
        A();
    }

    @Override // u0.b.h.b0
    public void setWindowCallback(Window.Callback callback) {
        this.l = callback;
    }

    @Override // u0.b.h.b0
    public void setWindowTitle(CharSequence charSequence) {
        if (!this.h) {
            this.i = charSequence;
            if ((this.b & 8) != 0) {
                this.a.setTitle(charSequence);
            }
        }
    }

    @Override // u0.b.h.b0
    public int t() {
        return 0;
    }

    @Override // u0.b.h.b0
    public q u(int i2, long j2) {
        q a2 = l.a(this.a);
        a2.a(i2 == 0 ? 1.0f : 0.0f);
        a2.c(j2);
        a aVar = new a(i2);
        View view = a2.a.get();
        if (view != null) {
            a2.e(view, aVar);
        }
        return a2;
    }

    @Override // u0.b.h.b0
    public void v() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // u0.b.h.b0
    public void w() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // u0.b.h.b0
    public void x(boolean z) {
        this.a.setCollapsible(z);
    }

    public final void y() {
        if ((this.b & 4) == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.k)) {
            this.a.setNavigationContentDescription(this.o);
        } else {
            this.a.setNavigationContentDescription(this.k);
        }
    }

    public final void z() {
        Drawable drawable;
        Toolbar toolbar;
        if ((this.b & 4) != 0) {
            toolbar = this.a;
            drawable = this.g;
            if (drawable == null) {
                drawable = this.p;
            }
        } else {
            toolbar = this.a;
            drawable = null;
        }
        toolbar.setNavigationIcon(drawable);
    }
}
