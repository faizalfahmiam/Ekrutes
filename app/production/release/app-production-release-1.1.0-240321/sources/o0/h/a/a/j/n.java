package o0.h.a.a.j;

import android.content.Context;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import o0.h.a.a.b;
import o0.h.a.a.g;
import o0.h.a.a.j.b;
import o0.h.a.a.j.i;
import o0.h.a.a.j.s.e;
import o0.h.a.a.j.s.h.l;
import o0.h.a.a.j.s.h.p;
import o0.h.a.a.j.u.a;

public class n implements m {
    public static volatile o e;
    public final a a;
    public final a b;
    public final e c;
    public final l d;

    public n(a aVar, a aVar2, e eVar, l lVar, p pVar) {
        this.a = aVar;
        this.b = aVar2;
        this.c = eVar;
        this.d = lVar;
        pVar.a.execute(new o0.h.a.a.j.s.h.n(pVar));
    }

    public static n a() {
        o oVar = e;
        if (oVar != null) {
            return ((c) oVar).q.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (n.class) {
                if (e == null) {
                    Objects.requireNonNull(context);
                    e = new c(context, null);
                }
            }
        }
    }

    public g c(d dVar) {
        Set set;
        if (dVar instanceof d) {
            Objects.requireNonNull((o0.h.a.a.i.a) dVar);
            set = Collections.unmodifiableSet(o0.h.a.a.i.a.f);
        } else {
            set = Collections.singleton(new b("proto"));
        }
        i.a a2 = i.a();
        Objects.requireNonNull(dVar);
        a2.b("cct");
        b.C0068b bVar = (b.C0068b) a2;
        bVar.b = ((o0.h.a.a.i.a) dVar).b();
        return new j(set, bVar.a(), this);
    }
}
