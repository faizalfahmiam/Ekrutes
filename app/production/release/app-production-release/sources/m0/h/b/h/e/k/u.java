package m0.h.b.h.e.k;

import android.os.Build;
import m0.h.b.h.e.k.t;
import m0.h.b.h.e.p.a;
import m0.h.b.h.e.p.c;
import m0.h.b.h.e.p.d;

public class u implements t.g {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ int f;

    public u(t tVar, int i, String str, int i2, long j, long j2, boolean z, int i3, String str2, String str3) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
        this.e = z;
        this.f = i3;
    }

    @Override // m0.h.b.h.e.k.t.g
    public void a(c cVar) {
        int i = this.a;
        String str = Build.MODEL;
        int i2 = this.b;
        long j = this.c;
        long j2 = this.d;
        boolean z = this.e;
        int i3 = this.f;
        String str2 = Build.MANUFACTURER;
        String str3 = Build.PRODUCT;
        a j3 = d.j(str);
        a j4 = d.j(str3);
        a j5 = d.j(str2);
        cVar.x(9, 2);
        int f2 = c.f(3, i) + 0;
        int b2 = j3 == null ? 0 : c.b(4, j3);
        int i4 = c.i(5, i2);
        cVar.v(c.i(12, i3) + c.a(10, z) + c.j(7, j2) + c.j(6, j) + i4 + f2 + b2 + (j5 == null ? 0 : c.b(13, j5)) + (j4 == null ? 0 : c.b(14, j4)));
        cVar.t(3, i);
        cVar.r(4, j3);
        cVar.z(5, i2);
        cVar.A(6, j);
        cVar.A(7, j2);
        cVar.p(10, z);
        cVar.z(12, i3);
        if (j5 != null) {
            cVar.r(13, j5);
        }
        if (j4 != null) {
            cVar.r(14, j4);
        }
    }
}
