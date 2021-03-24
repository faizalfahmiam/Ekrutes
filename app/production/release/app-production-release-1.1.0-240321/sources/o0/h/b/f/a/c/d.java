package o0.h.b.f.a.c;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import o0.h.a.b.e.e.a0;
import o0.h.a.b.e.e.h;
import o0.h.b.f.a.a;

public final class d {
    public Set<String> a = new HashSet();
    public a.b b;
    public o0.h.a.b.f.a.a c;
    public c d;

    public d(o0.h.a.b.f.a.a aVar, a.b bVar) {
        this.b = bVar;
        this.c = aVar;
        c cVar = new c(this);
        this.d = cVar;
        h hVar = aVar.a;
        Objects.requireNonNull(hVar);
        hVar.c.execute(new a0(hVar, cVar));
    }
}
