package m0.h.b.h.e.k;

import android.os.Build;
import m0.h.b.h.e.k.t;
import m0.h.b.h.e.p.a;
import m0.h.b.h.e.p.c;
import m0.h.b.h.e.p.d;

public class s implements t.g {
    public final /* synthetic */ boolean a;

    public s(t tVar, String str, String str2, boolean z) {
        this.a = z;
    }

    @Override // m0.h.b.h.e.k.t.g
    public void a(c cVar) {
        String str = Build.VERSION.RELEASE;
        String str2 = Build.VERSION.CODENAME;
        boolean z = this.a;
        a aVar = d.a;
        a a2 = a.a(str);
        a a3 = a.a(str2);
        cVar.x(8, 2);
        int b = c.b(2, a2) + c.f(1, 3) + 0;
        cVar.v(c.a(4, z) + c.b(3, a3) + b);
        cVar.t(1, 3);
        cVar.r(2, a2);
        cVar.r(3, a3);
        cVar.p(4, z);
    }
}
