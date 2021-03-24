package m0.i.a;

import android.content.Context;
import m0.i.a.t;
import m0.i.a.y;
import n0.a.a.a.u0.m.o1.c;
import s0.k.a.a;

public class k extends g {
    public k(Context context) {
        super(context);
    }

    @Override // m0.i.a.g, m0.i.a.y
    public boolean c(w wVar) {
        return "file".equals(wVar.c.getScheme());
    }

    @Override // m0.i.a.g, m0.i.a.y
    public y.a f(w wVar, int i) {
        return new y.a(null, c.l0(this.a.getContentResolver().openInputStream(wVar.c)), t.d.DISK, new a(wVar.c.getPath()).d("Orientation", 1));
    }
}
