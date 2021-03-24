package p0.a.a.a.u0.b.d1.b;

import java.util.Collection;
import p0.a.a.a.u0.d.a.d0.a;
import p0.a.a.a.u0.d.a.d0.g;
import p0.a.a.a.u0.d.a.d0.t;
import p0.a.a.a.u0.f.b;
import p0.a.a.a.u0.f.d;
import p0.z.b.l;
import p0.z.c.i;

public final class b0 extends u implements t {
    public final b a;

    public b0(b bVar) {
        this.a = bVar;
    }

    @Override // p0.a.a.a.u0.d.a.d0.t
    public Collection<g> B(l<? super d, Boolean> lVar) {
        return p0.v.l.f;
    }

    public boolean equals(Object obj) {
        return (obj instanceof b0) && i.a(this.a, ((b0) obj).a);
    }

    @Override // p0.a.a.a.u0.d.a.d0.t
    public b f() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // p0.a.a.a.u0.d.a.d0.d
    public a k(b bVar) {
        if (bVar != null) {
            return null;
        }
        i.f("fqName");
        throw null;
    }

    @Override // p0.a.a.a.u0.d.a.d0.t
    public Collection<t> o() {
        return p0.v.l.f;
    }

    @Override // p0.a.a.a.u0.d.a.d0.d
    public /* bridge */ /* synthetic */ Collection r() {
        return p0.v.l.f;
    }

    @Override // p0.a.a.a.u0.d.a.d0.d
    public boolean s() {
        return false;
    }

    public String toString() {
        return b0.class.getName() + ": " + this.a;
    }
}
