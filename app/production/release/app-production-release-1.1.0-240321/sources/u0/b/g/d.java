package u0.b.g;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import u0.b.g.a;
import u0.b.g.i.g;
import u0.b.h.c;

public class d extends a implements g.a {
    public Context h;
    public ActionBarContextView i;
    public a.AbstractC0217a j;
    public WeakReference<View> k;
    public boolean l;
    public g m;

    public d(Context context, ActionBarContextView actionBarContextView, a.AbstractC0217a aVar, boolean z) {
        this.h = context;
        this.i = actionBarContextView;
        this.j = aVar;
        g gVar = new g(actionBarContextView.getContext());
        gVar.l = 1;
        this.m = gVar;
        gVar.e = this;
    }

    @Override // u0.b.g.i.g.a
    public boolean a(g gVar, MenuItem menuItem) {
        return this.j.c(this, menuItem);
    }

    @Override // u0.b.g.i.g.a
    public void b(g gVar) {
        i();
        c cVar = this.i.i;
        if (cVar != null) {
            cVar.n();
        }
    }

    @Override // u0.b.g.a
    public void c() {
        if (!this.l) {
            this.l = true;
            this.i.sendAccessibilityEvent(32);
            this.j.b(this);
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
        return this.m;
    }

    @Override // u0.b.g.a
    public MenuInflater f() {
        return new f(this.i.getContext());
    }

    @Override // u0.b.g.a
    public CharSequence g() {
        return this.i.getSubtitle();
    }

    @Override // u0.b.g.a
    public CharSequence h() {
        return this.i.getTitle();
    }

    @Override // u0.b.g.a
    public void i() {
        this.j.a(this, this.m);
    }

    @Override // u0.b.g.a
    public boolean j() {
        return this.i.w;
    }

    @Override // u0.b.g.a
    public void k(View view) {
        this.i.setCustomView(view);
        this.k = view != null ? new WeakReference<>(view) : null;
    }

    @Override // u0.b.g.a
    public void l(int i2) {
        this.i.setSubtitle(this.h.getString(i2));
    }

    @Override // u0.b.g.a
    public void m(CharSequence charSequence) {
        this.i.setSubtitle(charSequence);
    }

    @Override // u0.b.g.a
    public void n(int i2) {
        this.i.setTitle(this.h.getString(i2));
    }

    @Override // u0.b.g.a
    public void o(CharSequence charSequence) {
        this.i.setTitle(charSequence);
    }

    @Override // u0.b.g.a
    public void p(boolean z) {
        this.g = z;
        this.i.setTitleOptional(z);
    }
}
