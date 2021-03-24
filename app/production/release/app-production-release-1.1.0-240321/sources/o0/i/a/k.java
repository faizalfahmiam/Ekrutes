package o0.i.a;

import android.content.Context;
import o0.i.a.t;
import o0.i.a.y;
import p0.a.a.a.u0.m.o1.c;
import u0.k.a.a;

public class k extends g {
    public k(Context context) {
        super(context);
    }

    @Override // o0.i.a.y, o0.i.a.g
    public boolean c(w wVar) {
        return "file".equals(wVar.c.getScheme());
    }

    @Override // o0.i.a.y, o0.i.a.g
    public y.a f(w wVar, int i) {
        return new y.a(null, c.l0(this.a.getContentResolver().openInputStream(wVar.c)), t.d.DISK, new a(wVar.c.getPath()).d("Orientation", 1));
    }
}
