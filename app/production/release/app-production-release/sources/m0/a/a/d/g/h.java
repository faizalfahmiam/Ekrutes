package m0.a.a.d.g;

import android.content.Context;
import m0.a.a.b.c.a;
import m0.a.a.e.f;
import n0.z.c.i;
import s0.o.p;

public final class h<T> implements p<a> {
    public final /* synthetic */ a a;

    public h(a aVar) {
        this.a = aVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(a aVar) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            int ordinal = aVar2.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal == 2 || ordinal == 4) {
                        a aVar3 = this.a;
                        aVar3.Y = 0;
                        aVar3.a0 = 0;
                        aVar3.Z = 0;
                    } else {
                        return;
                    }
                }
                f.c();
                return;
            }
            Context h = this.a.h();
            if (h != null) {
                i.b(h, "it1");
                String w = this.a.w(2131886296);
                i.b(w, "getString(R.string.str_menuunggu)");
                f.f(h, w);
            }
        }
    }
}
