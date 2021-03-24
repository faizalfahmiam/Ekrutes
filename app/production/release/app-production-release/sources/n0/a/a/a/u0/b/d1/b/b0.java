package n0.a.a.a.u0.b.d1.b;

import java.util.Collection;
import n0.a.a.a.u0.d.a.d0.a;
import n0.a.a.a.u0.d.a.d0.g;
import n0.a.a.a.u0.d.a.d0.t;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.f.d;
import n0.z.b.l;
import n0.z.c.i;

public final class b0 extends u implements t {
    public final b a;

    public b0(b bVar) {
        this.a = bVar;
    }

    @Override // n0.a.a.a.u0.d.a.d0.t
    public Collection<g> B(l<? super d, Boolean> lVar) {
        return n0.v.l.f;
    }

    public boolean equals(Object obj) {
        return (obj instanceof b0) && i.a(this.a, ((b0) obj).a);
    }

    @Override // n0.a.a.a.u0.d.a.d0.t
    public b f() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // n0.a.a.a.u0.d.a.d0.d
    public a k(b bVar) {
        if (bVar != null) {
            return null;
        }
        i.f("fqName");
        throw null;
    }

    @Override // n0.a.a.a.u0.d.a.d0.t
    public Collection<t> o() {
        return n0.v.l.f;
    }

    @Override // n0.a.a.a.u0.d.a.d0.d
    public /* bridge */ /* synthetic */ Collection r() {
        return n0.v.l.f;
    }

    @Override // n0.a.a.a.u0.d.a.d0.d
    public boolean s() {
        return false;
    }

    public String toString() {
        return b0.class.getName() + ": " + this.a;
    }
}
