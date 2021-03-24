package o0.a.a.d.g;

import android.content.Context;
import com.karumi.dexter.R;
import o0.a.a.b.c.a;
import o0.a.a.e.f;
import p0.z.c.i;
import u0.o.p;

public final class e<T> implements p<a> {
    public final /* synthetic */ a a;

    public e(a aVar) {
        this.a = aVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(a aVar) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            int ordinal = aVar2.ordinal();
            if (ordinal == 0) {
                Context h = this.a.h();
                if (h != null) {
                    i.b(h, "it1");
                    String w = this.a.w(R.string.str_menuunggu);
                    i.b(w, "getString(R.string.str_menuunggu)");
                    f.f(h, w);
                }
            } else if (ordinal == 1 || ordinal == 2 || ordinal == 4) {
                f.c();
            }
        }
    }
}
