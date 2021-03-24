package u0.b.c;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import com.karumi.dexter.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import u0.b.c.a;
import u0.b.g.a;
import u0.b.g.f;
import u0.b.g.g;
import u0.b.g.i.g;
import u0.b.h.b0;
import u0.h.j.l;
import u0.h.j.q;
import u0.h.j.r;
import u0.h.j.s;
import u0.h.j.t;

public class u extends a implements ActionBarOverlayLayout.d {
    public static final Interpolator A = new DecelerateInterpolator();
    public static final Interpolator z = new AccelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public b0 e;
    public ActionBarContextView f;
    public View g;
    public boolean h;
    public d i;
    public u0.b.g.a j;
    public a.AbstractC0217a k;
    public boolean l;
    public ArrayList<a.b> m = new ArrayList<>();
    public boolean n;
    public int o = 0;
    public boolean p = true;
    public boolean q;
    public boolean r;
    public boolean s = true;
    public g t;
    public boolean u;
    public boolean v;
    public final r w = new a();
    public final r x = new b();
    public final t y = new c();

    public class a extends s {
        public a() {
        }

        @Override // u0.h.j.r
        public void b(View view) {
            View view2;
            u uVar = u.this;
            if (uVar.p && (view2 = uVar.g) != null) {
                view2.setTranslationY(0.0f);
                u.this.d.setTranslationY(0.0f);
            }
            u.this.d.setVisibility(8);
            u.this.d.setTransitioning(false);
            u uVar2 = u.this;
            uVar2.t = null;
            a.AbstractC0217a aVar = uVar2.k;
            if (aVar != null) {
                aVar.b(uVar2.j);
                uVar2.j = null;
                uVar2.k = null;
            }
            ActionBarOverlayLayout actionBarOverlayLayout = u.this.c;
            if (actionBarOverlayLayout != null) {
                AtomicInteger atomicInteger = l.a;
                actionBarOverlayLayout.requestApplyInsets();
            }
        }
    }

    public class b extends s {
        public b() {
        }

        @Override // u0.h.j.r
        public void b(View view) {
            u uVar = u.this;
            uVar.t = null;
            uVar.d.requestLayout();
        }
    }

    public class c implements t {
        public c() {
        }
    }

    public class d extends u0.b.g.a implements g.a {
        public final Context h;
        public final u0.b.g.i.g i;
        public a.AbstractC0217a j;
        public WeakReference<View> k;

        public d(Context context, a.AbstractC0217a aVar) {
            this.h = context;
            this.j = aVar;
            u0.b.g.i.g gVar = new u0.b.g.i.g(context);
            gVar.l = 1;
            this.i = gVar;
            gVar.e = this;
        }

        @Override // u0.b.g.i.g.a
        public boolean a(u0.b.g.i.g gVar, MenuItem menuItem) {
            a.AbstractC0217a aVar = this.j;
            if (aVar != null) {
                return aVar.c(this, menuItem);
            }
            return false;
        }

        @Override // u0.b.g.i.g.a
        public void b(u0.b.g.i.g gVar) {
            if (this.j != null) {
                i();
                u0.b.h.c cVar = u.this.f.i;
                if (cVar != null) {
                    cVar.n();
                }
            }
        }

        @Override // u0.b.g.a
        public void c() {
            u uVar = u.this;
            if (uVar.i == this) {
                if (!(!uVar.q)) {
                    uVar.j = this;
                    uVar.k = this.j;
                } else {
                    this.j.b(this);
                }
                this.j = null;
                u.this.s(false);
                ActionBarContextView actionBarContextView = u.this.f;
                if (actionBarContextView.p == null) {
                    actionBarContextView.h();
                }
                u.this.e.m().sendAccessibilityEvent(32);
                u uVar2 = u.this;
                uVar2.c.setHideOnContentScrollEnabled(uVar2.v);
                u.this.i = null;
            }
        }

        @Override // u0.b.g.a
        public View d() {
            WeakReference<View> weakReference = this.k;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // u0.b.g.a
        public Menu e() {
            return this.i;
        }

        @Override // u0.b.g.a
        public MenuInflater f() {
            return new f(this.h);
        }

        @Override // u0.b.g.a
        public CharSequence g() {
            return u.this.f.getSubtitle();
        }

        @Override // u0.b.g.a
        public CharSequence h() {
            return u.this.f.getTitle();
        }

        @Override // u0.b.g.a
        public void i() {
            if (u.this.i == this) {
                this.i.z();
                try {
                    this.j.a(this, this.i);
                } finally {
                    this.i.y();
                }
            }
        }

        @Override // u0.b.g.a
        public boolean j() {
            return u.this.f.w;
        }

        @Override // u0.b.g.a
        public void k(View view) {
            u.this.f.setCustomView(view);
            this.k = new WeakReference<>(view);
        }

        @Override // u0.b.g.a
        public void l(int i2) {
            u.this.f.setSubtitle(u.this.a.getResources().getString(i2));
        }

        @Override // u0.b.g.a
        public void m(CharSequence charSequence) {
            u.this.f.setSubtitle(charSequence);
        }

        @Override // u0.b.g.a
        public void n(int i2) {
            u.this.f.setTitle(u.this.a.getResources().getString(i2));
        }

        @Override // u0.b.g.a
        public void o(CharSequence charSequence) {
            u.this.f.setTitle(charSequence);
        }

        @Override // u0.b.g.a
        public void p(boolean z) {
            this.g = z;
            u.this.f.setTitleOptional(z);
        }
    }

    public u(Activity activity, boolean z2) {
        new ArrayList();
        View decorView = activity.getWindow().getDecorView();
        t(decorView);
        if (!z2) {
            this.g = decorView.findViewById(16908290);
        }
    }

    public u(Dialog dialog) {
        new ArrayList();
        t(dialog.getWindow().getDecorView());
    }

    @Override // u0.b.c.a
    public boolean b() {
        b0 b0Var = this.e;
        if (b0Var == null || !b0Var.o()) {
            return false;
        }
        this.e.collapseActionView();
        return true;
    }

    @Override // u0.b.c.a
    public void c(boolean z2) {
        if (z2 != this.l) {
            this.l = z2;
            int size = this.m.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.m.get(i2).a(z2);
            }
        }
    }

    @Override // u0.b.c.a
    public int d() {
        return this.e.q();
    }

    @Override // u0.b.c.a
    public Context e() {
        if (this.b == null) {
            TypedValue typedValue = new TypedValue();
            this.a.getTheme().resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 != 0) {
                this.b = new ContextThemeWrapper(this.a, i2);
            } else {
                this.b = this.a;
            }
        }
        return this.b;
    }

    @Override // u0.b.c.a
    public void g(Configuration configuration) {
        v(this.a.getResources().getBoolean(R.bool.abc_action_bar_embed_tabs));
    }

    @Override // u0.b.c.a
    public boolean i(int i2, KeyEvent keyEvent) {
        u0.b.g.i.g gVar;
        d dVar = this.i;
        if (dVar == null || (gVar = dVar.i) == null) {
            return false;
        }
        boolean z2 = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z2 = false;
        }
        gVar.setQwertyMode(z2);
        return gVar.performShortcut(i2, keyEvent, 0);
    }

    @Override // u0.b.c.a
    public void l(boolean z2) {
        if (!this.h) {
            u(z2 ? 4 : 0, 4);
        }
    }

    @Override // u0.b.c.a
    public void m(boolean z2) {
        u(z2 ? 4 : 0, 4);
    }

    @Override // u0.b.c.a
    public void n(boolean z2) {
        u(z2 ? 2 : 0, 2);
    }

    @Override // u0.b.c.a
    public void o(boolean z2) {
        u(z2 ? 8 : 0, 8);
    }

    @Override // u0.b.c.a
    public void p(boolean z2) {
        u0.b.g.g gVar;
        this.u = z2;
        if (!z2 && (gVar = this.t) != null) {
            gVar.a();
        }
    }

    @Override // u0.b.c.a
    public void q(CharSequence charSequence) {
        this.e.setWindowTitle(charSequence);
    }

    @Override // u0.b.c.a
    public u0.b.g.a r(a.AbstractC0217a aVar) {
        d dVar = this.i;
        if (dVar != null) {
            dVar.c();
        }
        this.c.setHideOnContentScrollEnabled(false);
        this.f.h();
        d dVar2 = new d(this.f.getContext(), aVar);
        dVar2.i.z();
        try {
            if (!dVar2.j.d(dVar2, dVar2.i)) {
                return null;
            }
            this.i = dVar2;
            dVar2.i();
            this.f.f(dVar2);
            s(true);
            this.f.sendAccessibilityEvent(32);
            return dVar2;
        } finally {
            dVar2.i.y();
        }
    }

    public void s(boolean z2) {
        q qVar;
        q qVar2;
        if (z2) {
            if (!this.r) {
                this.r = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                w(false);
            }
        } else if (this.r) {
            this.r = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            w(false);
        }
        ActionBarContainer actionBarContainer = this.d;
        AtomicInteger atomicInteger = l.a;
        if (actionBarContainer.isLaidOut()) {
            if (z2) {
                qVar = this.e.u(4, 100);
                qVar2 = this.f.e(0, 200);
            } else {
                qVar2 = this.e.u(0, 200);
                qVar = this.f.e(8, 100);
            }
            u0.b.g.g gVar = new u0.b.g.g();
            gVar.a.add(qVar);
            View view = qVar.a.get();
            long duration = view != null ? view.animate().getDuration() : 0;
            View view2 = qVar2.a.get();
            if (view2 != null) {
                view2.animate().setStartDelay(duration);
            }
            gVar.a.add(qVar2);
            gVar.b();
        } else if (z2) {
            this.e.k(4);
            this.f.setVisibility(0);
        } else {
            this.e.k(0);
            this.f.setVisibility(8);
        }
    }

    public final void t(View view) {
        b0 b0Var;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        View findViewById = view.findViewById(R.id.action_bar);
        if (findViewById instanceof b0) {
            b0Var = (b0) findViewById;
        } else if (findViewById instanceof Toolbar) {
            b0Var = ((Toolbar) findViewById).getWrapper();
        } else {
            StringBuilder s2 = o0.b.a.a.a.s("Can't make a decor toolbar out of ");
            s2.append(findViewById != null ? findViewById.getClass().getSimpleName() : "null");
            throw new IllegalStateException(s2.toString());
        }
        this.e = b0Var;
        this.f = (ActionBarContextView) view.findViewById(R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(R.id.action_bar_container);
        this.d = actionBarContainer;
        b0 b0Var2 = this.e;
        if (b0Var2 == null || this.f == null || actionBarContainer == null) {
            throw new IllegalStateException(u.class.getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.a = b0Var2.c();
        boolean z2 = (this.e.q() & 4) != 0;
        if (z2) {
            this.h = true;
        }
        Context context = this.a;
        this.e.n((context.getApplicationInfo().targetSdkVersion < 14) || z2);
        v(context.getResources().getBoolean(R.bool.abc_action_bar_embed_tabs));
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, u0.b.b.a, R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2.m) {
                this.v = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            } else {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            AtomicInteger atomicInteger = l.a;
            actionBarContainer2.setElevation((float) dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public void u(int i2, int i3) {
        int q2 = this.e.q();
        if ((i3 & 4) != 0) {
            this.h = true;
        }
        this.e.p((i2 & i3) | ((~i3) & q2));
    }

    public final void v(boolean z2) {
        this.n = z2;
        if (!z2) {
            this.e.l(null);
            this.d.setTabContainer(null);
        } else {
            this.d.setTabContainer(null);
            this.e.l(null);
        }
        boolean z3 = true;
        boolean z4 = this.e.t() == 2;
        this.e.x(!this.n && z4);
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (this.n || !z4) {
            z3 = false;
        }
        actionBarOverlayLayout.setHasNonEmbeddedTabs(z3);
    }

    public final void w(boolean z2) {
        View view;
        View view2;
        View view3;
        if (this.r || !this.q) {
            if (!this.s) {
                this.s = true;
                u0.b.g.g gVar = this.t;
                if (gVar != null) {
                    gVar.a();
                }
                this.d.setVisibility(0);
                if (this.o != 0 || (!this.u && !z2)) {
                    this.d.setAlpha(1.0f);
                    this.d.setTranslationY(0.0f);
                    if (this.p && (view2 = this.g) != null) {
                        view2.setTranslationY(0.0f);
                    }
                    this.x.b(null);
                } else {
                    this.d.setTranslationY(0.0f);
                    float f2 = (float) (-this.d.getHeight());
                    if (z2) {
                        int[] iArr = {0, 0};
                        this.d.getLocationInWindow(iArr);
                        f2 -= (float) iArr[1];
                    }
                    this.d.setTranslationY(f2);
                    u0.b.g.g gVar2 = new u0.b.g.g();
                    q a2 = l.a(this.d);
                    a2.g(0.0f);
                    a2.f(this.y);
                    if (!gVar2.e) {
                        gVar2.a.add(a2);
                    }
                    if (this.p && (view3 = this.g) != null) {
                        view3.setTranslationY(f2);
                        q a3 = l.a(this.g);
                        a3.g(0.0f);
                        if (!gVar2.e) {
                            gVar2.a.add(a3);
                        }
                    }
                    Interpolator interpolator = A;
                    boolean z3 = gVar2.e;
                    if (!z3) {
                        gVar2.c = interpolator;
                    }
                    if (!z3) {
                        gVar2.b = 250;
                    }
                    r rVar = this.x;
                    if (!z3) {
                        gVar2.d = rVar;
                    }
                    this.t = gVar2;
                    gVar2.b();
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    AtomicInteger atomicInteger = l.a;
                    actionBarOverlayLayout.requestApplyInsets();
                }
            }
        } else if (this.s) {
            this.s = false;
            u0.b.g.g gVar3 = this.t;
            if (gVar3 != null) {
                gVar3.a();
            }
            if (this.o != 0 || (!this.u && !z2)) {
                this.w.b(null);
                return;
            }
            this.d.setAlpha(1.0f);
            this.d.setTransitioning(true);
            u0.b.g.g gVar4 = new u0.b.g.g();
            float f3 = (float) (-this.d.getHeight());
            if (z2) {
                int[] iArr2 = {0, 0};
                this.d.getLocationInWindow(iArr2);
                f3 -= (float) iArr2[1];
            }
            q a4 = l.a(this.d);
            a4.g(f3);
            a4.f(this.y);
            if (!gVar4.e) {
                gVar4.a.add(a4);
            }
            if (this.p && (view = this.g) != null) {
                q a5 = l.a(view);
                a5.g(f3);
                if (!gVar4.e) {
                    gVar4.a.add(a5);
                }
            }
            Interpolator interpolator2 = z;
            boolean z4 = gVar4.e;
            if (!z4) {
                gVar4.c = interpolator2;
            }
            if (!z4) {
                gVar4.b = 250;
            }
            r rVar2 = this.w;
            if (!z4) {
                gVar4.d = rVar2;
            }
            this.t = gVar4;
            gVar4.b();
        }
    }
}
