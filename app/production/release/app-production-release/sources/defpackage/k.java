package defpackage;

import android.view.View;
import m0.g.a.a.e.a;
import s0.b.c.g;

/* renamed from: k  reason: default package */
/* compiled from: java-style lambda group */
public final class k implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public k(int i, Object obj, Object obj2) {
        this.f = i;
        this.g = obj;
        this.h = obj2;
    }

    public final void onClick(View view) {
        int i = this.f;
        if (i == 0) {
            ((a) this.g).a(m0.g.a.a.d.a.CAMERA);
            ((g) this.h).dismiss();
        } else if (i == 1) {
            ((a) this.g).a(m0.g.a.a.d.a.GALLERY);
            ((g) this.h).dismiss();
        } else {
            throw null;
        }
    }
}
