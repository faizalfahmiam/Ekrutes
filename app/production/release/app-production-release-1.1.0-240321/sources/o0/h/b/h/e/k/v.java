package o0.h.b.h.e.k;

import com.karumi.dexter.BuildConfig;
import o0.h.b.h.e.k.t;
import o0.h.b.h.e.p.a;
import o0.h.b.h.e.p.c;
import o0.h.b.h.e.p.d;

public class v implements t.g {
    public final /* synthetic */ z0 a;

    public v(t tVar, z0 z0Var) {
        this.a = z0Var;
    }

    @Override // o0.h.b.h.e.k.t.g
    public void a(c cVar) {
        String str = this.a.a;
        a aVar = d.a;
        if (str == null) {
            str = BuildConfig.FLAVOR;
        }
        a a2 = a.a(str);
        d.j(null);
        d.j(null);
        cVar.x(6, 2);
        cVar.v(c.b(1, a2) + 0);
        cVar.r(1, a2);
    }
}
