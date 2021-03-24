package s0.b.c;

import android.app.Dialog;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import s0.b.g.a;
import s0.e.c;
import s0.h.j.d;

public class p extends Dialog implements i {
    public j f;
    public final d.a g;

    public class a implements d.a {
        public a() {
        }

        @Override // s0.h.j.d.a
        public boolean e(KeyEvent keyEvent) {
            return p.this.b(keyEvent);
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public p(android.content.Context r5, int r6) {
        /*
            r4 = this;
            r0 = 1
            r1 = 2130968862(0x7f04011e, float:1.754639E38)
            if (r6 != 0) goto L_0x0015
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            android.content.res.Resources$Theme r3 = r5.getTheme()
            r3.resolveAttribute(r1, r2, r0)
            int r2 = r2.resourceId
            goto L_0x0016
        L_0x0015:
            r2 = r6
        L_0x0016:
            r4.<init>(r5, r2)
            s0.b.c.p$a r2 = new s0.b.c.p$a
            r2.<init>()
            r4.g = r2
            s0.b.c.j r2 = r4.a()
            if (r6 != 0) goto L_0x0034
            android.util.TypedValue r6 = new android.util.TypedValue
            r6.<init>()
            android.content.res.Resources$Theme r5 = r5.getTheme()
            r5.resolveAttribute(r1, r6, r0)
            int r6 = r6.resourceId
        L_0x0034:
            r2.y(r6)
            r5 = 0
            r2.l(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.b.c.p.<init>(android.content.Context, int):void");
    }

    public j a() {
        if (this.f == null) {
            c<WeakReference<j>> cVar = j.f;
            this.f = new k(getContext(), getWindow(), this, this);
        }
        return this.f;
    }

    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        a().c(view, layoutParams);
    }

    public boolean b(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public void dismiss() {
        super.dismiss();
        a().m();
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return d.b(this.g, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // s0.b.c.i
    public void f(s0.b.g.a aVar) {
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i) {
        return (T) a().e(i);
    }

    @Override // s0.b.c.i
    public void h(s0.b.g.a aVar) {
    }

    public void invalidateOptionsMenu() {
        a().j();
    }

    @Override // s0.b.c.i
    public s0.b.g.a j(a.AbstractC0203a aVar) {
        return null;
    }

    public void onCreate(Bundle bundle) {
        a().i();
        super.onCreate(bundle);
        a().l(bundle);
    }

    public void onStop() {
        super.onStop();
        a().r();
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        a().u(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        a().v(view);
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        a().w(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        a().z(getContext().getString(i));
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        a().z(charSequence);
    }
}
