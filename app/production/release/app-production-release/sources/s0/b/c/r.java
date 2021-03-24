package s0.b.c;

import android.content.Context;
import android.content.res.Configuration;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import s0.b.c.a;
import s0.b.g.h;
import s0.b.g.i.g;
import s0.b.g.i.m;
import s0.b.h.b0;
import s0.b.h.x0;
import s0.h.j.l;

public class r extends a {
    public b0 a;
    public boolean b;
    public Window.Callback c;
    public boolean d;
    public boolean e;
    public ArrayList<a.b> f = new ArrayList<>();
    public final Runnable g = new a();
    public final Toolbar.f h;

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            r rVar = r.this;
            Menu s = rVar.s();
            g gVar = s instanceof g ? (g) s : null;
            if (gVar != null) {
                gVar.z();
            }
            try {
                s.clear();
                if (!rVar.c.onCreatePanelMenu(0, s) || !rVar.c.onPreparePanel(0, null, s)) {
                    s.clear();
                }
            } finally {
                if (gVar != null) {
                    gVar.y();
                }
            }
        }
    }

    public class b implements Toolbar.f {
        public b() {
        }
    }

    public final class c implements m.a {
        public boolean f;

        public c() {
        }

        @Override // s0.b.g.i.m.a
        public void b(g gVar, boolean z) {
            if (!this.f) {
                this.f = true;
                r.this.a.i();
                Window.Callback callback = r.this.c;
                if (callback != null) {
                    callback.onPanelClosed(R.styleable.AppCompatTheme_textColorAlertDialogListItem, gVar);
                }
                this.f = false;
            }
        }

        @Override // s0.b.g.i.m.a
        public boolean c(g gVar) {
            Window.Callback callback = r.this.c;
            if (callback == null) {
                return false;
            }
            callback.onMenuOpened(R.styleable.AppCompatTheme_textColorAlertDialogListItem, gVar);
            return true;
        }
    }

    public final class d implements g.a {
        public d() {
        }

        @Override // s0.b.g.i.g.a
        public boolean a(g gVar, MenuItem menuItem) {
            return false;
        }

        @Override // s0.b.g.i.g.a
        public void b(g gVar) {
            r rVar = r.this;
            if (rVar.c == null) {
                return;
            }
            if (rVar.a.b()) {
                r.this.c.onPanelClosed(R.styleable.AppCompatTheme_textColorAlertDialogListItem, gVar);
            } else if (r.this.c.onPreparePanel(0, null, gVar)) {
                r.this.c.onMenuOpened(R.styleable.AppCompatTheme_textColorAlertDialogListItem, gVar);
            }
        }
    }

    public class e extends h {
        public e(Window.Callback callback) {
            super(callback);
        }

        @Override // s0.b.g.h
        public View onCreatePanelView(int i) {
            return i == 0 ? new View(r.this.a.c()) : this.f.onCreatePanelView(i);
        }

        public boolean onPreparePanel(int i, View view, Menu menu) {
            boolean onPreparePanel = this.f.onPreparePanel(i, view, menu);
            if (onPreparePanel) {
                r rVar = r.this;
                if (!rVar.b) {
                    rVar.a.d();
                    r.this.b = true;
                }
            }
            return onPreparePanel;
        }
    }

    public r(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        this.h = bVar;
        this.a = new x0(toolbar, false);
        e eVar = new e(callback);
        this.c = eVar;
        this.a.setWindowCallback(eVar);
        toolbar.setOnMenuItemClickListener(bVar);
        this.a.setWindowTitle(charSequence);
    }

    @Override // s0.b.c.a
    public boolean a() {
        return this.a.f();
    }

    @Override // s0.b.c.a
    public boolean b() {
        if (!this.a.o()) {
            return false;
        }
        this.a.collapseActionView();
        return true;
    }

    @Override // s0.b.c.a
    public void c(boolean z) {
        if (z != this.e) {
            this.e = z;
            int size = this.f.size();
            for (int i = 0; i < size; i++) {
                this.f.get(i).a(z);
            }
        }
    }

    @Override // s0.b.c.a
    public int d() {
        return this.a.q();
    }

    @Override // s0.b.c.a
    public Context e() {
        return this.a.c();
    }

    @Override // s0.b.c.a
    public boolean f() {
        this.a.m().removeCallbacks(this.g);
        ViewGroup m = this.a.m();
        Runnable runnable = this.g;
        AtomicInteger atomicInteger = l.a;
        m.postOnAnimation(runnable);
        return true;
    }

    @Override // s0.b.c.a
    public void g(Configuration configuration) {
    }

    @Override // s0.b.c.a
    public void h() {
        this.a.m().removeCallbacks(this.g);
    }

    @Override // s0.b.c.a
    public boolean i(int i, KeyEvent keyEvent) {
        Menu s = s();
        if (s == null) {
            return false;
        }
        boolean z = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z = false;
        }
        s.setQwertyMode(z);
        return s.performShortcut(i, keyEvent, 0);
    }

    @Override // s0.b.c.a
    public boolean j(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            this.a.g();
        }
        return true;
    }

    @Override // s0.b.c.a
    public boolean k() {
        return this.a.g();
    }

    @Override // s0.b.c.a
    public void l(boolean z) {
    }

    @Override // s0.b.c.a
    public void m(boolean z) {
        t(z ? 4 : 0, 4);
    }

    @Override // s0.b.c.a
    public void n(boolean z) {
        t(z ? 2 : 0, 2);
    }

    @Override // s0.b.c.a
    public void o(boolean z) {
        t(z ? 8 : 0, 8);
    }

    @Override // s0.b.c.a
    public void p(boolean z) {
    }

    @Override // s0.b.c.a
    public void q(CharSequence charSequence) {
        this.a.setWindowTitle(charSequence);
    }

    public final Menu s() {
        if (!this.d) {
            this.a.j(new c(), new d());
            this.d = true;
        }
        return this.a.r();
    }

    public void t(int i, int i2) {
        this.a.p((i & i2) | ((~i2) & this.a.q()));
    }
}
