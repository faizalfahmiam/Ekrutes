package p0.a.a.a.u0.b.d1.a;

import java.util.List;
import o0.b.a.a.a;
import p0.a.a.a.u0.b.c1.b;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.k.b.p;
import p0.z.c.i;

public final class h implements p {
    public static final h b = new h();

    @Override // p0.a.a.a.u0.k.b.p
    public void a(e eVar, List<String> list) {
        if (eVar != null) {
            StringBuilder s = a.s("Incomplete hierarchy for class ");
            s.append(((b) eVar).d());
            s.append(", unresolved classes ");
            s.append(list);
            throw new IllegalStateException(s.toString());
        }
        i.f("descriptor");
        throw null;
    }

    @Override // p0.a.a.a.u0.k.b.p
    public void b(p0.a.a.a.u0.b.b bVar) {
        if (bVar != null) {
            throw new IllegalStateException("Cannot infer visibility for " + bVar);
        }
        i.f("descriptor");
        throw null;
    }
}
