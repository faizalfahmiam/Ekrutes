package o0.h.a.a.j;

import java.util.Set;
import o0.h.a.a.b;
import o0.h.a.a.e;
import o0.h.a.a.f;
import o0.h.a.a.g;

public final class j implements g {
    public final Set<b> a;
    public final i b;
    public final m c;

    public j(Set<b> set, i iVar, m mVar) {
        this.a = set;
        this.b = iVar;
        this.c = mVar;
    }

    @Override // o0.h.a.a.g
    public <T> f<T> a(String str, Class<T> cls, b bVar, e<T, byte[]> eVar) {
        if (this.a.contains(bVar)) {
            return new l(this.b, str, bVar, eVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", bVar, this.a));
    }
}
