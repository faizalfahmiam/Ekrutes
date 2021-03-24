package u0.b.c;

import android.app.Activity;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import com.karumi.dexter.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import u0.b.g.a;
import u0.b.g.i.g;
import u0.b.g.i.m;
import u0.b.h.a0;
import u0.b.h.b1;
import u0.b.h.l0;
import u0.b.h.v0;
import u0.h.j.l;
import u0.h.j.q;
import u0.h.j.s;
import u0.h.j.u;

public class k extends j implements g.a, LayoutInflater.Factory2 {
    public static final u0.e.h<String, Integer> d0 = new u0.e.h<>();
    public static final int[] e0 = {16842836};
    public static final boolean f0 = (!"robolectric".equals(Build.FINGERPRINT));
    public static final boolean g0 = true;
    public View A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public i[] J;
    public i K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public int Q = -100;
    public int R;
    public boolean S;
    public boolean T;
    public f U;
    public f V;
    public boolean W;
    public int X;
    public final Runnable Y = new a();
    public boolean Z;
    public Rect a0;
    public Rect b0;
    public q c0;
    public final Object h;
    public final Context i;
    public Window j;
    public d k;
    public final i l;
    public a m;
    public MenuInflater n;
    public CharSequence o;
    public a0 p;
    public b q;
    public j r;
    public u0.b.g.a s;
    public ActionBarContextView t;
    public PopupWindow u;
    public Runnable v;
    public q w = null;
    public boolean x;
    public ViewGroup y;
    public TextView z;

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            k kVar = k.this;
            if ((kVar.X & 1) != 0) {
                kVar.I(0);
            }
            k kVar2 = k.this;
            if ((kVar2.X & 4096) != 0) {
                kVar2.I(R.styleable.AppCompatTheme_textColorAlertDialogListItem);
            }
            k kVar3 = k.this;
            kVar3.W = false;
            kVar3.X = 0;
        }
    }

    public final class b implements m.a {
        public b() {
        }

        @Override // u0.b.g.i.m.a
        public void b(u0.b.g.i.g gVar, boolean z) {
            k.this.E(gVar);
        }

        @Override // u0.b.g.i.m.a
        public boolean c(u0.b.g.i.g gVar) {
            Window.Callback P = k.this.P();
            if (P == null) {
                return true;
            }
            P.onMenuOpened(R.styleable.AppCompatTheme_textColorAlertDialogListItem, gVar);
            return true;
        }
    }

    public class c implements a.AbstractC0217a {
        public a.AbstractC0217a a;

        public class a extends s {
            public a() {
            }

            @Override // u0.h.j.r
            public void b(View view) {
                k.this.t.setVisibility(8);
                k kVar = k.this;
                PopupWindow popupWindow = kVar.u;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (kVar.t.getParent() instanceof View) {
                    AtomicInteger atomicInteger = l.a;
                    ((View) k.this.t.getParent()).requestApplyInsets();
                }
                k.this.t.removeAllViews();
                k.this.w.d(null);
                k kVar2 = k.this;
                kVar2.w = null;
                ViewGroup viewGroup = kVar2.y;
                AtomicInteger atomicInteger2 = l.a;
                viewGroup.requestApplyInsets();
            }
        }

        public c(a.AbstractC0217a aVar) {
            this.a = aVar;
        }

        @Override // u0.b.g.a.AbstractC0217a
        public boolean a(u0.b.g.a aVar, Menu menu) {
            ViewGroup viewGroup = k.this.y;
            AtomicInteger atomicInteger = l.a;
            viewGroup.requestApplyInsets();
            return this.a.a(aVar, menu);
        }

        @Override // u0.b.g.a.AbstractC0217a
        public void b(u0.b.g.a aVar) {
            this.a.b(aVar);
            k kVar = k.this;
            if (kVar.u != null) {
                kVar.j.getDecorView().removeCallbacks(k.this.v);
            }
            k kVar2 = k.this;
            if (kVar2.t != null) {
                kVar2.J();
                k kVar3 = k.this;
                q a2 = l.a(kVar3.t);
                a2.a(0.0f);
                kVar3.w = a2;
                q qVar = k.this.w;
                a aVar2 = new a();
                View view = qVar.a.get();
                if (view != null) {
                    qVar.e(view, aVar2);
                }
            }
            k kVar4 = k.this;
            i iVar = kVar4.l;
            if (iVar != null) {
                iVar.h(kVar4.s);
            }
            k kVar5 = k.this;
            kVar5.s = null;
            ViewGroup viewGroup = kVar5.y;
            AtomicInteger atomicInteger = l.a;
            viewGroup.requestApplyInsets();
        }

        @Override // u0.b.g.a.AbstractC0217a
        public boolean c(u0.b.g.a aVar, MenuItem menuItem) {
            return this.a.c(aVar, menuItem);
        }

        @Override // u0.b.g.a.AbstractC0217a
        public boolean d(u0.b.g.a aVar, Menu menu) {
            return this.a.d(aVar, menu);
        }
    }

    public class e extends f {
        public final PowerManager c;

        public e(Context context) {
            super();
            this.c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // u0.b.c.k.f
        public IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // u0.b.c.k.f
        public int c() {
            return this.c.isPowerSaveMode() ? 2 : 1;
        }

        @Override // u0.b.c.k.f
        public void d() {
            k.this.A();
        }
    }

    public abstract class f {
        public BroadcastReceiver a;

        public class a extends BroadcastReceiver {
            public a() {
            }

            public void onReceive(Context context, Intent intent) {
                f.this.d();
            }
        }

        public f() {
        }

        public void a() {
            BroadcastReceiver broadcastReceiver = this.a;
            if (broadcastReceiver != null) {
                try {
                    k.this.i.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.a = null;
            }
        }

        public abstract IntentFilter b();

        public abstract int c();

        public abstract void d();

        public void e() {
            a();
            IntentFilter b2 = b();
            if (b2 != null && b2.countActions() != 0) {
                if (this.a == null) {
                    this.a = new a();
                }
                k.this.i.registerReceiver(this.a, b2);
            }
        }
    }

    public class g extends f {
        public final t c;

        public g(t tVar) {
            super();
            this.c = tVar;
        }

        @Override // u0.b.c.k.f
        public IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        /* JADX WARNING: Removed duplicated region for block: B:47:0x00ec A[ORIG_RETURN, RETURN, SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
        @Override // u0.b.c.k.f
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public int c() {
            /*
            // Method dump skipped, instructions count: 238
            */
            throw new UnsupportedOperationException("Method not decompiled: u0.b.c.k.g.c():int");
        }

        @Override // u0.b.c.k.f
        public void d() {
            k.this.A();
        }
    }

    public class h extends ContentFrameLayout {
        public h(Context context) {
            super(context, null);
        }

        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return k.this.H(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (x < -5 || y < -5 || x > getWidth() + 5 || y > getHeight() + 5) {
                    k kVar = k.this;
                    kVar.F(kVar.O(0), true);
                    return true;
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        public void setBackgroundResource(int i) {
            setBackgroundDrawable(u0.b.d.a.a.b(getContext(), i));
        }
    }

    public static final class i {
        public int a;
        public int b;
        public int c;
        public int d;
        public ViewGroup e;
        public View f;
        public View g;
        public u0.b.g.i.g h;
        public u0.b.g.i.e i;
        public Context j;
        public boolean k;
        public boolean l;
        public boolean m;
        public boolean n;
        public boolean o = false;
        public boolean p;
        public Bundle q;

        public i(int i2) {
            this.a = i2;
        }

        public void a(u0.b.g.i.g gVar) {
            u0.b.g.i.e eVar;
            u0.b.g.i.g gVar2 = this.h;
            if (gVar != gVar2) {
                if (gVar2 != null) {
                    gVar2.u(this.i);
                }
                this.h = gVar;
                if (gVar != null && (eVar = this.i) != null) {
                    gVar.b(eVar, gVar.a);
                }
            }
        }
    }

    public final class j implements m.a {
        public j() {
        }

        @Override // u0.b.g.i.m.a
        public void b(u0.b.g.i.g gVar, boolean z) {
            u0.b.g.i.g k = gVar.k();
            boolean z2 = k != gVar;
            k kVar = k.this;
            if (z2) {
                gVar = k;
            }
            i M = kVar.M(gVar);
            if (M == null) {
                return;
            }
            if (z2) {
                k.this.D(M.a, M, k);
                k.this.F(M, true);
                return;
            }
            k.this.F(M, z);
        }

        @Override // u0.b.g.i.m.a
        public boolean c(u0.b.g.i.g gVar) {
            Window.Callback P;
            if (gVar != gVar.k()) {
                return true;
            }
            k kVar = k.this;
            if (!kVar.D || (P = kVar.P()) == null || k.this.P) {
                return true;
            }
            P.onMenuOpened(R.styleable.AppCompatTheme_textColorAlertDialogListItem, gVar);
            return true;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002f, code lost:
        r4 = null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public k(android.content.Context r4, android.view.Window r5, u0.b.c.i r6, java.lang.Object r7) {
        /*
        // Method dump skipped, instructions count: 112
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.b.c.k.<init>(android.content.Context, android.view.Window, u0.b.c.i, java.lang.Object):void");
    }

    public boolean A() {
        return B(true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:138:0x01ef, code lost:
        if (r1 != false) goto L_0x01f6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x01f4, code lost:
        if (r13.O != false) goto L_0x01f6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00c6, code lost:
        if (u0.h.b.d.b(r14) == false) goto L_0x00c8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x01fd  */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x020a  */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x0214  */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x021e  */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x0231  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00d0 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean B(boolean r14) {
        /*
        // Method dump skipped, instructions count: 569
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.b.c.k.B(boolean):boolean");
    }

    public final void C(Window window) {
        if (this.j == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof d)) {
                d dVar = new d(callback);
                this.k = dVar;
                window.setCallback(dVar);
                v0 p2 = v0.p(this.i, null, e0);
                Drawable h2 = p2.h(0);
                if (h2 != null) {
                    window.setBackgroundDrawable(h2);
                }
                p2.b.recycle();
                this.j = window;
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    public void D(int i2, i iVar, Menu menu) {
        if (menu == null && iVar != null) {
            menu = iVar.h;
        }
        if ((iVar == null || iVar.m) && !this.P) {
            this.k.f.onPanelClosed(i2, menu);
        }
    }

    public void E(u0.b.g.i.g gVar) {
        if (!this.I) {
            this.I = true;
            this.p.l();
            Window.Callback P2 = P();
            if (P2 != null && !this.P) {
                P2.onPanelClosed(R.styleable.AppCompatTheme_textColorAlertDialogListItem, gVar);
            }
            this.I = false;
        }
    }

    public void F(i iVar, boolean z2) {
        ViewGroup viewGroup;
        a0 a0Var;
        if (!z2 || iVar.a != 0 || (a0Var = this.p) == null || !a0Var.b()) {
            WindowManager windowManager = (WindowManager) this.i.getSystemService("window");
            if (!(windowManager == null || !iVar.m || (viewGroup = iVar.e) == null)) {
                windowManager.removeView(viewGroup);
                if (z2) {
                    D(iVar.a, iVar, null);
                }
            }
            iVar.k = false;
            iVar.l = false;
            iVar.m = false;
            iVar.f = null;
            iVar.o = true;
            if (this.K == iVar) {
                this.K = null;
                return;
            }
            return;
        }
        E(iVar.h);
    }

    public final Configuration G(Context context, int i2, Configuration configuration) {
        int i3 = i2 != 1 ? i2 != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i3 | (configuration2.uiMode & -49);
        return configuration2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:65:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean H(android.view.KeyEvent r7) {
        /*
        // Method dump skipped, instructions count: 283
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.b.c.k.H(android.view.KeyEvent):boolean");
    }

    public void I(int i2) {
        i O2 = O(i2);
        if (O2.h != null) {
            Bundle bundle = new Bundle();
            O2.h.w(bundle);
            if (bundle.size() > 0) {
                O2.q = bundle;
            }
            O2.h.z();
            O2.h.clear();
        }
        O2.p = true;
        O2.o = true;
        if ((i2 == 108 || i2 == 0) && this.p != null) {
            i O3 = O(0);
            O3.k = false;
            V(O3, null);
        }
    }

    public void J() {
        q qVar = this.w;
        if (qVar != null) {
            qVar.b();
        }
    }

    public final void K() {
        ViewGroup viewGroup;
        int[] iArr = u0.b.b.j;
        if (!this.x) {
            TypedArray obtainStyledAttributes = this.i.obtainStyledAttributes(iArr);
            if (obtainStyledAttributes.hasValue(R.styleable.AppCompatTheme_windowActionBar)) {
                if (obtainStyledAttributes.getBoolean(R.styleable.AppCompatTheme_windowNoTitle, false)) {
                    t(1);
                } else if (obtainStyledAttributes.getBoolean(R.styleable.AppCompatTheme_windowActionBar, false)) {
                    t(R.styleable.AppCompatTheme_textColorAlertDialogListItem);
                }
                if (obtainStyledAttributes.getBoolean(R.styleable.AppCompatTheme_windowActionBarOverlay, false)) {
                    t(R.styleable.AppCompatTheme_textColorSearchUrl);
                }
                if (obtainStyledAttributes.getBoolean(R.styleable.AppCompatTheme_windowActionModeOverlay, false)) {
                    t(10);
                }
                this.G = obtainStyledAttributes.getBoolean(0, false);
                obtainStyledAttributes.recycle();
                L();
                this.j.getDecorView();
                LayoutInflater from = LayoutInflater.from(this.i);
                if (this.H) {
                    viewGroup = (ViewGroup) from.inflate(this.F ? R.layout.abc_screen_simple_overlay_action_mode : R.layout.abc_screen_simple, (ViewGroup) null);
                } else if (this.G) {
                    viewGroup = (ViewGroup) from.inflate(R.layout.abc_dialog_title_material, (ViewGroup) null);
                    this.E = false;
                    this.D = false;
                } else if (this.D) {
                    TypedValue typedValue = new TypedValue();
                    this.i.getTheme().resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new u0.b.g.c(this.i, typedValue.resourceId) : this.i).inflate(R.layout.abc_screen_toolbar, (ViewGroup) null);
                    a0 a0Var = (a0) viewGroup.findViewById(R.id.decor_content_parent);
                    this.p = a0Var;
                    a0Var.setWindowCallback(P());
                    if (this.E) {
                        this.p.k(R.styleable.AppCompatTheme_textColorSearchUrl);
                    }
                    if (this.B) {
                        this.p.k(2);
                    }
                    if (this.C) {
                        this.p.k(5);
                    }
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    l.r(viewGroup, new l(this));
                    if (this.p == null) {
                        this.z = (TextView) viewGroup.findViewById(R.id.title);
                    }
                    Method method = b1.a;
                    try {
                        Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
                        if (!method2.isAccessible()) {
                            method2.setAccessible(true);
                        }
                        method2.invoke(viewGroup, new Object[0]);
                    } catch (NoSuchMethodException unused) {
                        Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
                    } catch (IllegalAccessException | InvocationTargetException e2) {
                        Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
                    }
                    ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(R.id.action_bar_activity_content);
                    ViewGroup viewGroup2 = (ViewGroup) this.j.findViewById(16908290);
                    if (viewGroup2 != null) {
                        while (viewGroup2.getChildCount() > 0) {
                            View childAt = viewGroup2.getChildAt(0);
                            viewGroup2.removeViewAt(0);
                            contentFrameLayout.addView(childAt);
                        }
                        viewGroup2.setId(-1);
                        contentFrameLayout.setId(16908290);
                        if (viewGroup2 instanceof FrameLayout) {
                            ((FrameLayout) viewGroup2).setForeground(null);
                        }
                    }
                    this.j.setContentView(viewGroup);
                    contentFrameLayout.setAttachListener(new m(this));
                    this.y = viewGroup;
                    Object obj = this.h;
                    CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.o;
                    if (!TextUtils.isEmpty(title)) {
                        a0 a0Var2 = this.p;
                        if (a0Var2 != null) {
                            a0Var2.setWindowTitle(title);
                        } else {
                            a aVar = this.m;
                            if (aVar != null) {
                                aVar.q(title);
                            } else {
                                TextView textView = this.z;
                                if (textView != null) {
                                    textView.setText(title);
                                }
                            }
                        }
                    }
                    ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.y.findViewById(16908290);
                    View decorView = this.j.getDecorView();
                    contentFrameLayout2.l.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
                    AtomicInteger atomicInteger = l.a;
                    if (contentFrameLayout2.isLaidOut()) {
                        contentFrameLayout2.requestLayout();
                    }
                    TypedArray obtainStyledAttributes2 = this.i.obtainStyledAttributes(iArr);
                    obtainStyledAttributes2.getValue(R.styleable.AppCompatTheme_windowMinWidthMajor, contentFrameLayout2.getMinWidthMajor());
                    obtainStyledAttributes2.getValue(R.styleable.AppCompatTheme_windowMinWidthMinor, contentFrameLayout2.getMinWidthMinor());
                    if (obtainStyledAttributes2.hasValue(R.styleable.AppCompatTheme_windowFixedWidthMajor)) {
                        obtainStyledAttributes2.getValue(R.styleable.AppCompatTheme_windowFixedWidthMajor, contentFrameLayout2.getFixedWidthMajor());
                    }
                    if (obtainStyledAttributes2.hasValue(R.styleable.AppCompatTheme_windowFixedWidthMinor)) {
                        obtainStyledAttributes2.getValue(R.styleable.AppCompatTheme_windowFixedWidthMinor, contentFrameLayout2.getFixedWidthMinor());
                    }
                    if (obtainStyledAttributes2.hasValue(R.styleable.AppCompatTheme_windowFixedHeightMajor)) {
                        obtainStyledAttributes2.getValue(R.styleable.AppCompatTheme_windowFixedHeightMajor, contentFrameLayout2.getFixedHeightMajor());
                    }
                    if (obtainStyledAttributes2.hasValue(R.styleable.AppCompatTheme_windowFixedHeightMinor)) {
                        obtainStyledAttributes2.getValue(R.styleable.AppCompatTheme_windowFixedHeightMinor, contentFrameLayout2.getFixedHeightMinor());
                    }
                    obtainStyledAttributes2.recycle();
                    contentFrameLayout2.requestLayout();
                    this.x = true;
                    i O2 = O(0);
                    if (!this.P && O2.h == null) {
                        R(R.styleable.AppCompatTheme_textColorAlertDialogListItem);
                        return;
                    }
                    return;
                }
                StringBuilder s2 = o0.b.a.a.a.s("AppCompat does not support the current theme features: { windowActionBar: ");
                s2.append(this.D);
                s2.append(", windowActionBarOverlay: ");
                s2.append(this.E);
                s2.append(", android:windowIsFloating: ");
                s2.append(this.G);
                s2.append(", windowActionModeOverlay: ");
                s2.append(this.F);
                s2.append(", windowNoTitle: ");
                s2.append(this.H);
                s2.append(" }");
                throw new IllegalArgumentException(s2.toString());
            }
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
    }

    public final void L() {
        if (this.j == null) {
            Object obj = this.h;
            if (obj instanceof Activity) {
                C(((Activity) obj).getWindow());
            }
        }
        if (this.j == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public i M(Menu menu) {
        i[] iVarArr = this.J;
        int length = iVarArr != null ? iVarArr.length : 0;
        for (int i2 = 0; i2 < length; i2++) {
            i iVar = iVarArr[i2];
            if (iVar != null && iVar.h == menu) {
                return iVar;
            }
        }
        return null;
    }

    public final f N(Context context) {
        if (this.U == null) {
            if (t.d == null) {
                Context applicationContext = context.getApplicationContext();
                t.d = new t(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.U = new g(t.d);
        }
        return this.U;
    }

    public i O(int i2) {
        i[] iVarArr = this.J;
        if (iVarArr == null || iVarArr.length <= i2) {
            i[] iVarArr2 = new i[(i2 + 1)];
            if (iVarArr != null) {
                System.arraycopy(iVarArr, 0, iVarArr2, 0, iVarArr.length);
            }
            this.J = iVarArr2;
            iVarArr = iVarArr2;
        }
        i iVar = iVarArr[i2];
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i(i2);
        iVarArr[i2] = iVar2;
        return iVar2;
    }

    public final Window.Callback P() {
        return this.j.getCallback();
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Q() {
        /*
            r3 = this;
            r3.K()
            boolean r0 = r3.D
            if (r0 == 0) goto L_0x0037
            u0.b.c.a r0 = r3.m
            if (r0 == 0) goto L_0x000c
            goto L_0x0037
        L_0x000c:
            java.lang.Object r0 = r3.h
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L_0x0020
            u0.b.c.u r0 = new u0.b.c.u
            java.lang.Object r1 = r3.h
            android.app.Activity r1 = (android.app.Activity) r1
            boolean r2 = r3.E
            r0.<init>(r1, r2)
        L_0x001d:
            r3.m = r0
            goto L_0x002e
        L_0x0020:
            boolean r0 = r0 instanceof android.app.Dialog
            if (r0 == 0) goto L_0x002e
            u0.b.c.u r0 = new u0.b.c.u
            java.lang.Object r1 = r3.h
            android.app.Dialog r1 = (android.app.Dialog) r1
            r0.<init>(r1)
            goto L_0x001d
        L_0x002e:
            u0.b.c.a r0 = r3.m
            if (r0 == 0) goto L_0x0037
            boolean r1 = r3.Z
            r0.l(r1)
        L_0x0037:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.b.c.k.Q():void");
    }

    public final void R(int i2) {
        this.X = (1 << i2) | this.X;
        if (!this.W) {
            View decorView = this.j.getDecorView();
            Runnable runnable = this.Y;
            AtomicInteger atomicInteger = l.a;
            decorView.postOnAnimation(runnable);
            this.W = true;
        }
    }

    public int S(Context context, int i2) {
        f N2;
        if (i2 == -100) {
            return -1;
        }
        if (i2 != -1) {
            if (i2 != 0) {
                if (!(i2 == 1 || i2 == 2)) {
                    if (i2 == 3) {
                        if (this.V == null) {
                            this.V = new e(context);
                        }
                        N2 = this.V;
                    } else {
                        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    }
                }
            } else if (Build.VERSION.SDK_INT >= 23 && ((UiModeManager) context.getApplicationContext().getSystemService(UiModeManager.class)).getNightMode() == 0) {
                return -1;
            } else {
                N2 = N(context);
            }
            return N2.c();
        }
        return i2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0154, code lost:
        if (r14 != null) goto L_0x0156;
     */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x015b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void T(u0.b.c.k.i r13, android.view.KeyEvent r14) {
        /*
        // Method dump skipped, instructions count: 470
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.b.c.k.T(u0.b.c.k$i, android.view.KeyEvent):void");
    }

    public final boolean U(i iVar, int i2, KeyEvent keyEvent, int i3) {
        u0.b.g.i.g gVar;
        boolean z2 = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((iVar.k || V(iVar, keyEvent)) && (gVar = iVar.h) != null) {
            z2 = gVar.performShortcut(i2, keyEvent, i3);
        }
        if (z2 && (i3 & 1) == 0 && this.p == null) {
            F(iVar, true);
        }
        return z2;
    }

    public final boolean V(i iVar, KeyEvent keyEvent) {
        a0 a0Var;
        a0 a0Var2;
        a0 a0Var3;
        Resources.Theme theme;
        a0 a0Var4;
        if (this.P) {
            return false;
        }
        if (iVar.k) {
            return true;
        }
        i iVar2 = this.K;
        if (!(iVar2 == null || iVar2 == iVar)) {
            F(iVar2, false);
        }
        Window.Callback P2 = P();
        if (P2 != null) {
            iVar.g = P2.onCreatePanelView(iVar.a);
        }
        int i2 = iVar.a;
        boolean z2 = i2 == 0 || i2 == 108;
        if (z2 && (a0Var4 = this.p) != null) {
            a0Var4.d();
        }
        if (iVar.g == null && (!z2 || !(this.m instanceof r))) {
            u0.b.g.i.g gVar = iVar.h;
            if (gVar == null || iVar.p) {
                if (gVar == null) {
                    Context context = this.i;
                    int i3 = iVar.a;
                    if ((i3 == 0 || i3 == 108) && this.p != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme2 = context.getTheme();
                        theme2.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            theme = context.getResources().newTheme();
                            theme.setTo(theme2);
                            theme.applyStyle(typedValue.resourceId, true);
                            theme.resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme2.resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
                            theme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (theme == null) {
                                theme = context.getResources().newTheme();
                                theme.setTo(theme2);
                            }
                            theme.applyStyle(typedValue.resourceId, true);
                        }
                        if (theme != null) {
                            u0.b.g.c cVar = new u0.b.g.c(context, 0);
                            cVar.getTheme().setTo(theme);
                            context = cVar;
                        }
                    }
                    u0.b.g.i.g gVar2 = new u0.b.g.i.g(context);
                    gVar2.e = this;
                    iVar.a(gVar2);
                    if (iVar.h == null) {
                        return false;
                    }
                }
                if (z2 && (a0Var3 = this.p) != null) {
                    if (this.q == null) {
                        this.q = new b();
                    }
                    a0Var3.a(iVar.h, this.q);
                }
                iVar.h.z();
                if (!P2.onCreatePanelMenu(iVar.a, iVar.h)) {
                    iVar.a(null);
                    if (z2 && (a0Var2 = this.p) != null) {
                        a0Var2.a(null, this.q);
                    }
                    return false;
                }
                iVar.p = false;
            }
            iVar.h.z();
            Bundle bundle = iVar.q;
            if (bundle != null) {
                iVar.h.v(bundle);
                iVar.q = null;
            }
            if (!P2.onPreparePanel(0, iVar.g, iVar.h)) {
                if (z2 && (a0Var = this.p) != null) {
                    a0Var.a(null, this.q);
                }
                iVar.h.y();
                return false;
            }
            boolean z3 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            iVar.n = z3;
            iVar.h.setQwertyMode(z3);
            iVar.h.y();
        }
        iVar.k = true;
        iVar.l = false;
        this.K = iVar;
        return true;
    }

    public final boolean W() {
        ViewGroup viewGroup;
        if (this.x && (viewGroup = this.y) != null) {
            AtomicInteger atomicInteger = l.a;
            if (viewGroup.isLaidOut()) {
                return true;
            }
        }
        return false;
    }

    public final void X() {
        if (this.x) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final int Y(u uVar, Rect rect) {
        boolean z2;
        int i2;
        boolean z3;
        int i3;
        Context context;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i4;
        int d2 = uVar.d();
        ActionBarContextView actionBarContextView = this.t;
        int i5 = 8;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z2 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.t.getLayoutParams();
            boolean z4 = true;
            if (this.t.isShown()) {
                if (this.a0 == null) {
                    this.a0 = new Rect();
                    this.b0 = new Rect();
                }
                Rect rect2 = this.a0;
                Rect rect3 = this.b0;
                rect2.set(uVar.b(), uVar.d(), uVar.c(), uVar.a());
                b1.a(this.y, rect2, rect3);
                int i6 = rect2.top;
                int i7 = rect2.left;
                int i8 = rect2.right;
                ViewGroup viewGroup = this.y;
                AtomicInteger atomicInteger = l.a;
                u j2 = Build.VERSION.SDK_INT >= 23 ? u.j(viewGroup.getRootWindowInsets()) : null;
                if (j2 == null) {
                    i2 = 0;
                } else {
                    i2 = j2.b();
                }
                int c2 = j2 == null ? 0 : j2.c();
                if (marginLayoutParams2.topMargin == i6 && marginLayoutParams2.leftMargin == i7 && marginLayoutParams2.rightMargin == i8) {
                    z3 = false;
                } else {
                    marginLayoutParams2.topMargin = i6;
                    marginLayoutParams2.leftMargin = i7;
                    marginLayoutParams2.rightMargin = i8;
                    z3 = true;
                }
                if (i6 <= 0 || this.A != null) {
                    View view = this.A;
                    if (!(view == null || ((marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()).height == (i4 = marginLayoutParams2.topMargin) && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == c2))) {
                        marginLayoutParams.height = i4;
                        marginLayoutParams.leftMargin = i2;
                        marginLayoutParams.rightMargin = c2;
                        this.A.setLayoutParams(marginLayoutParams);
                    }
                } else {
                    View view2 = new View(this.i);
                    this.A = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams2.topMargin, 51);
                    layoutParams.leftMargin = i2;
                    layoutParams.rightMargin = c2;
                    this.y.addView(this.A, -1, layoutParams);
                }
                View view3 = this.A;
                z2 = view3 != null;
                if (z2 && view3.getVisibility() != 0) {
                    View view4 = this.A;
                    if ((view4.getWindowSystemUiVisibility() & 8192) == 0) {
                        z4 = false;
                    }
                    if (z4) {
                        context = this.i;
                        i3 = R.color.abc_decor_view_status_guard_light;
                    } else {
                        context = this.i;
                        i3 = R.color.abc_decor_view_status_guard;
                    }
                    view4.setBackgroundColor(u0.h.c.a.b(context, i3));
                }
                if (!this.F && z2) {
                    d2 = 0;
                }
                z4 = z3;
            } else {
                if (marginLayoutParams2.topMargin != 0) {
                    marginLayoutParams2.topMargin = 0;
                } else {
                    z4 = false;
                }
                z2 = false;
            }
            if (z4) {
                this.t.setLayoutParams(marginLayoutParams2);
            }
        }
        View view5 = this.A;
        if (view5 != null) {
            if (z2) {
                i5 = 0;
            }
            view5.setVisibility(i5);
        }
        return d2;
    }

    @Override // u0.b.g.i.g.a
    public boolean a(u0.b.g.i.g gVar, MenuItem menuItem) {
        i M2;
        Window.Callback P2 = P();
        if (P2 == null || this.P || (M2 = M(gVar.k())) == null) {
            return false;
        }
        return P2.onMenuItemSelected(M2.a, menuItem);
    }

    @Override // u0.b.g.i.g.a
    public void b(u0.b.g.i.g gVar) {
        a0 a0Var = this.p;
        if (a0Var == null || !a0Var.h() || (ViewConfiguration.get(this.i).hasPermanentMenuKey() && !this.p.e())) {
            i O2 = O(0);
            O2.o = true;
            F(O2, false);
            T(O2, null);
            return;
        }
        Window.Callback P2 = P();
        if (this.p.b()) {
            this.p.f();
            if (!this.P) {
                P2.onPanelClosed(R.styleable.AppCompatTheme_textColorAlertDialogListItem, O(0).h);
            }
        } else if (P2 != null && !this.P) {
            if (this.W && (1 & this.X) != 0) {
                this.j.getDecorView().removeCallbacks(this.Y);
                this.Y.run();
            }
            i O3 = O(0);
            u0.b.g.i.g gVar2 = O3.h;
            if (gVar2 != null && !O3.p && P2.onPreparePanel(0, O3.g, gVar2)) {
                P2.onMenuOpened(R.styleable.AppCompatTheme_textColorAlertDialogListItem, O3.h);
                this.p.g();
            }
        }
    }

    @Override // u0.b.c.j
    public void c(View view, ViewGroup.LayoutParams layoutParams) {
        K();
        ((ViewGroup) this.y.findViewById(16908290)).addView(view, layoutParams);
        this.k.f.onContentChanged();
    }

    /* JADX WARNING: Removed duplicated region for block: B:112:0x0197  */
    @Override // u0.b.c.j
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.content.Context d(android.content.Context r10) {
        /*
        // Method dump skipped, instructions count: 493
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.b.c.k.d(android.content.Context):android.content.Context");
    }

    @Override // u0.b.c.j
    public <T extends View> T e(int i2) {
        K();
        return (T) this.j.findViewById(i2);
    }

    @Override // u0.b.c.j
    public int f() {
        return this.Q;
    }

    @Override // u0.b.c.j
    public MenuInflater g() {
        if (this.n == null) {
            Q();
            a aVar = this.m;
            this.n = new u0.b.g.f(aVar != null ? aVar.e() : this.i);
        }
        return this.n;
    }

    @Override // u0.b.c.j
    public a h() {
        Q();
        return this.m;
    }

    @Override // u0.b.c.j
    public void i() {
        LayoutInflater from = LayoutInflater.from(this.i);
        if (from.getFactory() == null) {
            from.setFactory2(this);
        } else if (!(from.getFactory2() instanceof k)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // u0.b.c.j
    public void j() {
        Q();
        a aVar = this.m;
        if (aVar == null || !aVar.f()) {
            R(0);
        }
    }

    @Override // u0.b.c.j
    public void k(Configuration configuration) {
        if (this.D && this.x) {
            Q();
            a aVar = this.m;
            if (aVar != null) {
                aVar.g(configuration);
            }
        }
        u0.b.h.j a2 = u0.b.h.j.a();
        Context context = this.i;
        synchronized (a2) {
            l0 l0Var = a2.a;
            synchronized (l0Var) {
                u0.e.e<WeakReference<Drawable.ConstantState>> eVar = l0Var.d.get(context);
                if (eVar != null) {
                    eVar.c();
                }
            }
        }
        B(false);
    }

    @Override // u0.b.c.j
    public void l(Bundle bundle) {
        this.M = true;
        B(false);
        L();
        Object obj = this.h;
        if (obj instanceof Activity) {
            String str = null;
            try {
                Activity activity = (Activity) obj;
                try {
                    str = u0.h.b.c.C(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e2) {
                    throw new IllegalArgumentException(e2);
                }
            } catch (IllegalArgumentException unused) {
            }
            if (str != null) {
                a aVar = this.m;
                if (aVar == null) {
                    this.Z = true;
                } else {
                    aVar.l(true);
                }
            }
            synchronized (j.g) {
                j.s(this);
                j.f.add(new WeakReference<>(this));
            }
        }
        this.N = true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // u0.b.c.j
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void m() {
        /*
        // Method dump skipped, instructions count: 115
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.b.c.k.m():void");
    }

    @Override // u0.b.c.j
    public void n(Bundle bundle) {
        K();
    }

    @Override // u0.b.c.j
    public void o() {
        Q();
        a aVar = this.m;
        if (aVar != null) {
            aVar.p(true);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:82:0x019a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.util.AttributeSet] */
    /* JADX WARN: Type inference failed for: r7v2, types: [u0.b.c.q, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v71 */
    /* JADX WARN: Type inference failed for: r1v86 */
    /* JADX WARN: Type inference failed for: r1v87 */
    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x010e, code lost:
        if (r8.equals("ImageButton") == false) goto L_0x013d;
     */
    /* JADX WARNING: Unknown variable types count: 8 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View onCreateView(android.view.View r7, java.lang.String r8, android.content.Context r9, android.util.AttributeSet r10) {
        /*
        // Method dump skipped, instructions count: 634
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.b.c.k.onCreateView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // u0.b.c.j
    public void p(Bundle bundle) {
    }

    @Override // u0.b.c.j
    public void q() {
        this.O = true;
        A();
    }

    @Override // u0.b.c.j
    public void r() {
        this.O = false;
        Q();
        a aVar = this.m;
        if (aVar != null) {
            aVar.p(false);
        }
    }

    @Override // u0.b.c.j
    public boolean t(int i2) {
        if (i2 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i2 = R.styleable.AppCompatTheme_textColorAlertDialogListItem;
        } else if (i2 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i2 = R.styleable.AppCompatTheme_textColorSearchUrl;
        }
        if (this.H && i2 == 108) {
            return false;
        }
        if (this.D && i2 == 1) {
            this.D = false;
        }
        if (i2 == 1) {
            X();
            this.H = true;
            return true;
        } else if (i2 == 2) {
            X();
            this.B = true;
            return true;
        } else if (i2 == 5) {
            X();
            this.C = true;
            return true;
        } else if (i2 == 10) {
            X();
            this.F = true;
            return true;
        } else if (i2 == 108) {
            X();
            this.D = true;
            return true;
        } else if (i2 != 109) {
            return this.j.requestFeature(i2);
        } else {
            X();
            this.E = true;
            return true;
        }
    }

    @Override // u0.b.c.j
    public void u(int i2) {
        K();
        ViewGroup viewGroup = (ViewGroup) this.y.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.i).inflate(i2, viewGroup);
        this.k.f.onContentChanged();
    }

    @Override // u0.b.c.j
    public void v(View view) {
        K();
        ViewGroup viewGroup = (ViewGroup) this.y.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.k.f.onContentChanged();
    }

    @Override // u0.b.c.j
    public void w(View view, ViewGroup.LayoutParams layoutParams) {
        K();
        ViewGroup viewGroup = (ViewGroup) this.y.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.k.f.onContentChanged();
    }

    @Override // u0.b.c.j
    public void x(Toolbar toolbar) {
        Window window;
        Window.Callback callback;
        if (this.h instanceof Activity) {
            Q();
            a aVar = this.m;
            if (!(aVar instanceof u)) {
                this.n = null;
                if (aVar != null) {
                    aVar.h();
                }
                if (toolbar != null) {
                    Object obj = this.h;
                    r rVar = new r(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : this.o, this.k);
                    this.m = rVar;
                    window = this.j;
                    callback = rVar.c;
                } else {
                    this.m = null;
                    window = this.j;
                    callback = this.k;
                }
                window.setCallback(callback);
                j();
                return;
            }
            throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
        }
    }

    @Override // u0.b.c.j
    public void y(int i2) {
        this.R = i2;
    }

    @Override // u0.b.c.j
    public final void z(CharSequence charSequence) {
        this.o = charSequence;
        a0 a0Var = this.p;
        if (a0Var != null) {
            a0Var.setWindowTitle(charSequence);
            return;
        }
        a aVar = this.m;
        if (aVar != null) {
            aVar.q(charSequence);
            return;
        }
        TextView textView = this.z;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public class d extends u0.b.g.h {
        public d(Window.Callback callback) {
            super(callback);
        }

        /* JADX WARNING: Removed duplicated region for block: B:24:0x004f  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x0053  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final android.view.ActionMode a(android.view.ActionMode.Callback r10) {
            /*
            // Method dump skipped, instructions count: 447
            */
            throw new UnsupportedOperationException("Method not decompiled: u0.b.c.k.d.a(android.view.ActionMode$Callback):android.view.ActionMode");
        }

        @Override // u0.b.g.h
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return k.this.H(keyEvent) || this.f.dispatchKeyEvent(keyEvent);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0049, code lost:
            if (r6 != false) goto L_0x001d;
         */
        /* JADX WARNING: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
        @Override // u0.b.g.h
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean dispatchKeyShortcutEvent(android.view.KeyEvent r6) {
            /*
                r5 = this;
                android.view.Window$Callback r0 = r5.f
                boolean r0 = r0.dispatchKeyShortcutEvent(r6)
                r1 = 0
                r2 = 1
                if (r0 != 0) goto L_0x004f
                u0.b.c.k r0 = u0.b.c.k.this
                int r3 = r6.getKeyCode()
                r0.Q()
                u0.b.c.a r4 = r0.m
                if (r4 == 0) goto L_0x001f
                boolean r3 = r4.i(r3, r6)
                if (r3 == 0) goto L_0x001f
            L_0x001d:
                r6 = 1
                goto L_0x004d
            L_0x001f:
                u0.b.c.k$i r3 = r0.K
                if (r3 == 0) goto L_0x0034
                int r4 = r6.getKeyCode()
                boolean r3 = r0.U(r3, r4, r6, r2)
                if (r3 == 0) goto L_0x0034
                u0.b.c.k$i r6 = r0.K
                if (r6 == 0) goto L_0x001d
                r6.l = r2
                goto L_0x001d
            L_0x0034:
                u0.b.c.k$i r3 = r0.K
                if (r3 != 0) goto L_0x004c
                u0.b.c.k$i r3 = r0.O(r1)
                r0.V(r3, r6)
                int r4 = r6.getKeyCode()
                boolean r6 = r0.U(r3, r4, r6, r2)
                r3.k = r1
                if (r6 == 0) goto L_0x004c
                goto L_0x001d
            L_0x004c:
                r6 = 0
            L_0x004d:
                if (r6 == 0) goto L_0x0050
            L_0x004f:
                r1 = 1
            L_0x0050:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: u0.b.c.k.d.dispatchKeyShortcutEvent(android.view.KeyEvent):boolean");
        }

        @Override // u0.b.g.h
        public void onContentChanged() {
        }

        @Override // u0.b.g.h
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof u0.b.g.i.g)) {
                return this.f.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // u0.b.g.h
        public boolean onMenuOpened(int i, Menu menu) {
            this.f.onMenuOpened(i, menu);
            k kVar = k.this;
            Objects.requireNonNull(kVar);
            if (i == 108) {
                kVar.Q();
                a aVar = kVar.m;
                if (aVar != null) {
                    aVar.c(true);
                }
            }
            return true;
        }

        @Override // u0.b.g.h
        public void onPanelClosed(int i, Menu menu) {
            this.f.onPanelClosed(i, menu);
            k kVar = k.this;
            Objects.requireNonNull(kVar);
            if (i == 108) {
                kVar.Q();
                a aVar = kVar.m;
                if (aVar != null) {
                    aVar.c(false);
                }
            } else if (i == 0) {
                i O = kVar.O(i);
                if (O.m) {
                    kVar.F(O, false);
                }
            }
        }

        public boolean onPreparePanel(int i, View view, Menu menu) {
            u0.b.g.i.g gVar = menu instanceof u0.b.g.i.g ? (u0.b.g.i.g) menu : null;
            if (i == 0 && gVar == null) {
                return false;
            }
            if (gVar != null) {
                gVar.x = true;
            }
            boolean onPreparePanel = this.f.onPreparePanel(i, view, menu);
            if (gVar != null) {
                gVar.x = false;
            }
            return onPreparePanel;
        }

        @Override // u0.b.g.h, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            u0.b.g.i.g gVar = k.this.O(0).h;
            if (gVar != null) {
                this.f.onProvideKeyboardShortcuts(list, gVar, i);
            } else {
                this.f.onProvideKeyboardShortcuts(list, menu, i);
            }
        }

        @Override // u0.b.g.h
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            Objects.requireNonNull(k.this);
            return a(callback);
        }

        @Override // u0.b.g.h
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            Objects.requireNonNull(k.this);
            if (i != 0) {
                return this.f.onWindowStartingActionMode(callback, i);
            }
            return a(callback);
        }
    }
}
