package m0.a.a.d.f;

import android.content.Context;
import m0.a.a.b.c.a;
import m0.a.a.e.f;
import n0.z.c.i;
import s0.o.p;

public final class e<T> implements p<a> {
    public final /* synthetic */ a a;

    public e(a aVar) {
        this.a = aVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(a aVar) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            int ordinal = aVar2.ordinal();
            if (ordinal == 0) {
                Context h = this.a.h();
                if (h != null) {
                    i.b(h, "it1");
                    String w = this.a.w(2131886296);
                    i.b(w, "getString(R.string.str_menuunggu)");
                    f.f(h, w);
                }
            } else if (ordinal == 1 || ordinal == 2 || ordinal == 4) {
                f.c();
            }
        }
    }
}
