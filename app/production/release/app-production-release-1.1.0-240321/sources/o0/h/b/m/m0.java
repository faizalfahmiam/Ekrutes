package o0.h.b.m;

import android.content.Context;
import android.content.Intent;
import o0.h.a.b.b.p.d;
import o0.h.a.b.h.a;
import o0.h.a.b.h.h;

public final /* synthetic */ class m0 implements a {
    public final Context a;
    public final Intent b;

    public m0(Context context, Intent intent) {
        this.a = context;
        this.b = intent;
    }

    @Override // o0.h.a.b.h.a
    public final Object a(h hVar) {
        Context context = this.a;
        Intent intent = this.b;
        if (!d.e() || ((Integer) hVar.i()).intValue() != 402) {
            return hVar;
        }
        h<Integer> b2 = c.b(context, intent);
        int i = r0.a;
        return b2.f(q0.a, o0.a);
    }
}
