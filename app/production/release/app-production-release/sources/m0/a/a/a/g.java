package m0.a.a.a;

import a1.a.c.p.a;
import b1.c0;
import b1.x;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import n0.z.b.p;
import n0.z.c.i;
import n0.z.c.j;
import n0.z.c.u;
import y0.a0;
import y0.w;

public final class g extends j implements p<a, a1.a.c.m.a, c0> {
    public static final g g = new g();

    public g() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public c0 h(a aVar, a1.a.c.m.a aVar2) {
        a aVar3 = aVar;
        a1.a.c.m.a aVar4 = aVar2;
        if (aVar3 == null) {
            i.f("$receiver");
            throw null;
        } else if (aVar4 != null) {
            x xVar = x.a;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            w.a aVar5 = new w.a();
            aVar5.e(null, "https://api.ekrutes.id/api/v2/");
            w b = aVar5.b();
            List<String> list = b.g;
            if (BuildConfig.FLAVOR.equals(list.get(list.size() - 1))) {
                a0 a0Var = (a0) aVar3.a(u.a(a0.class), null, null);
                Objects.requireNonNull(a0Var, "client == null");
                v0.a.g gVar = v0.a.o.a.b;
                Objects.requireNonNull(gVar, "scheduler == null");
                arrayList2.add(new b1.h0.a.g(gVar, false));
                arrayList.add(new b1.i0.a.a(new m0.h.c.i()));
                Executor b2 = xVar.b();
                ArrayList arrayList3 = new ArrayList(arrayList2);
                arrayList3.addAll(xVar.a(b2));
                ArrayList arrayList4 = new ArrayList(xVar.d() + arrayList.size() + 1);
                arrayList4.add(new b1.a());
                arrayList4.addAll(arrayList);
                arrayList4.addAll(xVar.c());
                return new c0(a0Var, b, Collections.unmodifiableList(arrayList4), Collections.unmodifiableList(arrayList3), b2, false);
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + b);
        } else {
            i.f("it");
            throw null;
        }
    }
}
