package o0.h.a.a.j;

import java.util.HashMap;
import java.util.Objects;
import o0.h.a.a.b;
import o0.h.a.a.c;
import o0.h.a.a.d;
import o0.h.a.a.e;
import o0.h.a.a.f;
import o0.h.a.a.h;
import o0.h.a.a.j.a;
import o0.h.a.a.j.b;
import o0.h.a.a.j.i;

public final class l<T> implements f<T> {
    public final i a;
    public final String b;
    public final b c;
    public final e<T, byte[]> d;
    public final m e;

    public l(i iVar, String str, b bVar, e<T, byte[]> eVar, m mVar) {
        this.a = iVar;
        this.b = str;
        this.c = bVar;
        this.d = eVar;
        this.e = mVar;
    }

    @Override // o0.h.a.a.f
    public void a(c<T> cVar) {
        b(cVar, k.a);
    }

    @Override // o0.h.a.a.f
    public void b(c<T> cVar, h hVar) {
        m mVar = this.e;
        i iVar = this.a;
        Objects.requireNonNull(iVar, "Null transportContext");
        Objects.requireNonNull(cVar, "Null event");
        String str = this.b;
        Objects.requireNonNull(str, "Null transportName");
        e<T, byte[]> eVar = this.d;
        Objects.requireNonNull(eVar, "Null transformer");
        b bVar = this.c;
        Objects.requireNonNull(bVar, "Null encoding");
        n nVar = (n) mVar;
        o0.h.a.a.j.s.e eVar2 = nVar.c;
        d c2 = cVar.c();
        i.a a2 = i.a();
        a2.b(iVar.b());
        a2.c(c2);
        b.C0068b bVar2 = (b.C0068b) a2;
        bVar2.b = iVar.c();
        i a3 = bVar2.a();
        a.b bVar3 = new a.b();
        bVar3.f = new HashMap();
        bVar3.e(nVar.a.a());
        bVar3.g(nVar.b.a());
        bVar3.f(str);
        bVar3.d(new e(bVar, eVar.a(cVar.b())));
        bVar3.b = cVar.a();
        eVar2.a(a3, bVar3.b(), hVar);
    }
}
