package o0.i.a;

import android.content.Context;
import o0.i.a.t;
import o0.i.a.y;
import p0.a.a.a.u0.m.o1.c;

public class g extends y {
    public final Context a;

    public g(Context context) {
        this.a = context;
    }

    @Override // o0.i.a.y
    public boolean c(w wVar) {
        return "content".equals(wVar.c.getScheme());
    }

    @Override // o0.i.a.y
    public y.a f(w wVar, int i) {
        return new y.a(c.l0(this.a.getContentResolver().openInputStream(wVar.c)), t.d.DISK);
    }
}
