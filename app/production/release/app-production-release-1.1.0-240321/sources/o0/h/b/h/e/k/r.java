package o0.h.b.h.e.k;

import o0.h.b.h.e.k.t;
import o0.h.b.h.e.p.a;
import o0.h.b.h.e.p.c;
import o0.h.b.h.e.p.d;

public class r implements t.g {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ int e;
    public final /* synthetic */ t f;

    public r(t tVar, String str, String str2, String str3, String str4, int i) {
        this.f = tVar;
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
    }

    @Override // o0.h.b.h.e.k.t.g
    public void a(c cVar) {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        String str4 = this.d;
        int i = this.e;
        String str5 = this.f.q;
        a aVar = d.a;
        a a2 = a.a(str);
        a a3 = a.a(str2);
        a a4 = a.a(str3);
        a a5 = a.a(str4);
        a a6 = str5 != null ? a.a(str5) : null;
        cVar.x(7, 2);
        int b2 = c.b(2, a3);
        int b3 = c.b(6, a5) + c.b(3, a4) + b2 + c.b(1, a2) + 0;
        if (a6 != null) {
            b3 = c.b(9, a6) + c.b(8, d.b) + b3;
        }
        cVar.v(c.f(10, i) + b3);
        cVar.r(1, a2);
        cVar.r(2, a3);
        cVar.r(3, a4);
        cVar.r(6, a5);
        if (a6 != null) {
            cVar.r(8, d.b);
            cVar.r(9, a6);
        }
        cVar.t(10, i);
    }
}
