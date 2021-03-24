package androidx.activity;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import u0.h.b.f;
import u0.o.e;
import u0.o.h;
import u0.o.j;
import u0.o.k;
import u0.o.t;
import u0.o.x;
import u0.o.y;
import u0.v.c;

public class ComponentActivity extends f implements j, y, c, u0.a.c {
    public final k g;
    public final u0.v.b h;
    public x i;
    public final OnBackPressedDispatcher j;
    public int k;

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            ComponentActivity.super.onBackPressed();
        }
    }

    public static final class b {
        public x a;
    }

    public ComponentActivity() {
        k kVar = new k(this);
        this.g = kVar;
        this.h = new u0.v.b(this);
        this.j = new OnBackPressedDispatcher(new a());
        if (kVar != null) {
            int i2 = Build.VERSION.SDK_INT;
            kVar.a(new h() {
                /* class androidx.activity.ComponentActivity.AnonymousClass2 */

                @Override // u0.o.h
                public void d(j jVar, e.a aVar) {
                    if (aVar == e.a.ON_STOP) {
                        Window window = ComponentActivity.this.getWindow();
                        View peekDecorView = window != null ? window.peekDecorView() : null;
                        if (peekDecorView != null) {
                            peekDecorView.cancelPendingInputEvents();
                        }
                    }
                }
            });
            kVar.a(new h() {
                /* class androidx.activity.ComponentActivity.AnonymousClass3 */

                @Override // u0.o.h
                public void d(j jVar, e.a aVar) {
                    if (aVar == e.a.ON_DESTROY && !ComponentActivity.this.isChangingConfigurations()) {
                        ComponentActivity.this.i().a();
                    }
                }
            });
            if (i2 <= 23) {
                kVar.a(new ImmLeaksCleaner(this));
                return;
            }
            return;
        }
        throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
    }

    public ComponentActivity(int i2) {
        this();
        this.k = i2;
    }

    @Override // u0.o.j
    public e a() {
        return this.g;
    }

    @Override // u0.a.c
    public final OnBackPressedDispatcher c() {
        return this.j;
    }

    @Override // u0.v.c
    public final u0.v.a d() {
        return this.h.b;
    }

    @Override // u0.o.y
    public x i() {
        if (getApplication() != null) {
            if (this.i == null) {
                b bVar = (b) getLastNonConfigurationInstance();
                if (bVar != null) {
                    this.i = bVar.a;
                }
                if (this.i == null) {
                    this.i = new x();
                }
            }
            return this.i;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    public void onBackPressed() {
        this.j.b();
    }

    @Override // u0.h.b.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.h.a(bundle);
        t.c(this);
        int i2 = this.k;
        if (i2 != 0) {
            setContentView(i2);
        }
    }

    public final Object onRetainNonConfigurationInstance() {
        b bVar;
        x xVar = this.i;
        if (xVar == null && (bVar = (b) getLastNonConfigurationInstance()) != null) {
            xVar = bVar.a;
        }
        if (xVar == null) {
            return null;
        }
        b bVar2 = new b();
        bVar2.a = xVar;
        return bVar2;
    }

    @Override // u0.h.b.f
    public void onSaveInstanceState(Bundle bundle) {
        k kVar = this.g;
        if (kVar instanceof k) {
            kVar.f(e.b.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.h.b(bundle);
    }
}
