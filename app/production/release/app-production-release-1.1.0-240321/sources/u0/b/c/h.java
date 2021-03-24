package u0.b.c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import u0.b.g.a;
import u0.b.h.a1;
import u0.e.c;
import u0.l.b.e;

public class h extends e implements i {
    public j t;

    public h() {
    }

    public h(int i) {
        super(i);
    }

    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        r().c(view, layoutParams);
    }

    public void attachBaseContext(Context context) {
        super.attachBaseContext(r().d(context));
    }

    public void closeOptionsMenu() {
        a s = s();
        if (!getWindow().hasFeature(0)) {
            return;
        }
        if (s == null || !s.a()) {
            super.closeOptionsMenu();
        }
    }

    @Override // u0.h.b.f
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        a s = s();
        if (keyCode != 82 || s == null || !s.j(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // u0.b.c.i
    public void f(a aVar) {
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i) {
        return (T) r().e(i);
    }

    public MenuInflater getMenuInflater() {
        return r().g();
    }

    public Resources getResources() {
        boolean z = a1.a;
        return super.getResources();
    }

    @Override // u0.b.c.i
    public void h(a aVar) {
    }

    public void invalidateOptionsMenu() {
        r().j();
    }

    @Override // u0.b.c.i
    public a j(a.AbstractC0217a aVar) {
        return null;
    }

    @Override // u0.l.b.e
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        r().k(configuration);
    }

    public void onContentChanged() {
    }

    @Override // androidx.activity.ComponentActivity, u0.h.b.f, u0.l.b.e
    public void onCreate(Bundle bundle) {
        j r = r();
        r.i();
        r.l(bundle);
        super.onCreate(bundle);
    }

    @Override // u0.l.b.e
    public void onDestroy() {
        super.onDestroy();
        r().m();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        Window window;
        if (Build.VERSION.SDK_INT < 26 && !keyEvent.isCtrlPressed() && !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) && keyEvent.getRepeatCount() == 0 && !KeyEvent.isModifierKey(keyEvent.getKeyCode()) && (window = getWindow()) != null && window.getDecorView() != null && window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // u0.l.b.e
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        a s = s();
        if (menuItem.getItemId() != 16908332 || s == null || (s.d() & 4) == 0) {
            return false;
        }
        return w();
    }

    public boolean onMenuOpened(int i, Menu menu) {
        return super.onMenuOpened(i, menu);
    }

    @Override // u0.l.b.e
    public void onPanelClosed(int i, Menu menu) {
        super.onPanelClosed(i, menu);
    }

    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        r().n(bundle);
    }

    @Override // u0.l.b.e
    public void onPostResume() {
        super.onPostResume();
        r().o();
    }

    @Override // androidx.activity.ComponentActivity, u0.h.b.f, u0.l.b.e
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        r().p(bundle);
    }

    @Override // u0.l.b.e
    public void onStart() {
        super.onStart();
        r().q();
    }

    @Override // u0.l.b.e
    public void onStop() {
        super.onStop();
        r().r();
    }

    public void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        r().z(charSequence);
    }

    public void openOptionsMenu() {
        a s = s();
        if (!getWindow().hasFeature(0)) {
            return;
        }
        if (s == null || !s.k()) {
            super.openOptionsMenu();
        }
    }

    @Override // u0.l.b.e
    public void q() {
        r().j();
    }

    public j r() {
        if (this.t == null) {
            c<WeakReference<j>> cVar = j.f;
            this.t = new k(this, null, this, this);
        }
        return this.t;
    }

    public a s() {
        return r().h();
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        r().u(i);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        r().v(view);
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        r().w(view, layoutParams);
    }

    @Override // android.view.ContextThemeWrapper, android.app.Activity
    public void setTheme(int i) {
        super.setTheme(i);
        r().y(i);
    }

    public Intent t() {
        return u0.h.b.c.A(this);
    }

    public void u() {
    }

    public void v() {
    }

    public boolean w() {
        Intent A = u0.h.b.c.A(this);
        if (A == null) {
            return false;
        }
        if (shouldUpRecreateTask(A)) {
            ArrayList arrayList = new ArrayList();
            Intent t2 = t();
            if (t2 == null) {
                t2 = u0.h.b.c.A(this);
            }
            if (t2 != null) {
                ComponentName component = t2.getComponent();
                if (component == null) {
                    component = t2.resolveActivity(getPackageManager());
                }
                int size = arrayList.size();
                while (true) {
                    try {
                        Intent B = u0.h.b.c.B(this, component);
                        if (B == null) {
                            break;
                        }
                        arrayList.add(size, B);
                        component = B.getComponent();
                    } catch (PackageManager.NameNotFoundException e) {
                        Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                        throw new IllegalArgumentException(e);
                    }
                }
                arrayList.add(t2);
            }
            v();
            if (!arrayList.isEmpty()) {
                Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
                intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                Object obj = u0.h.c.a.a;
                startActivities(intentArr, null);
                try {
                    int i = u0.h.b.a.b;
                    finishAffinity();
                    return true;
                } catch (IllegalStateException unused) {
                    finish();
                    return true;
                }
            } else {
                throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
            }
        } else {
            navigateUpTo(A);
            return true;
        }
    }
}
