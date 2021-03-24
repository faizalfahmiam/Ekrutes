package m0.h.b.h.e.k;

import android.content.Context;
import com.karumi.dexter.BuildConfig;
import m0.h.b.h.e.q.b;
import m0.h.b.h.e.q.d.a;
import m0.h.b.h.e.q.d.c;
import m0.h.b.h.e.q.d.d;

public class d0 implements b.AbstractC0086b {
    public final /* synthetic */ t a;

    public d0(t tVar) {
        this.a = tVar;
    }

    public b a(m0.h.b.h.e.s.i.b bVar) {
        String str = bVar.c;
        String str2 = bVar.d;
        String str3 = bVar.e;
        t tVar = this.a;
        Context context = tVar.a;
        int m = g.m(context, "com.crashlytics.ApiEndpoint", "string");
        String string = m > 0 ? context.getString(m) : BuildConfig.FLAVOR;
        a aVar = new a(new c(string, str, tVar.f, "17.1.0"), new d(string, str2, tVar.f, "17.1.0"));
        String str4 = this.a.i.a;
        n0 f = n0.f(bVar);
        t tVar2 = this.a;
        return new b(str3, str4, f, tVar2.m, aVar, tVar2.n);
    }
}
