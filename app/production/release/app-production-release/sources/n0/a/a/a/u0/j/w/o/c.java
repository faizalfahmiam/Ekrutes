package n0.a.a.a.u0.j.w.o;

import m0.b.a.a.a;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.k0;
import n0.z.c.i;

public class c implements d, f {
    public final e a;
    public final e b;

    public c(e eVar, c cVar) {
        if (eVar != null) {
            this.b = eVar;
            this.a = eVar;
            return;
        }
        i.f("classDescriptor");
        throw null;
    }

    @Override // n0.a.a.a.u0.j.w.o.d
    public d0 b() {
        k0 p = this.b.p();
        i.b(p, "classDescriptor.defaultType");
        return p;
    }

    public boolean equals(Object obj) {
        e eVar = this.b;
        e eVar2 = null;
        if (!(obj instanceof c)) {
            obj = null;
        }
        c cVar = (c) obj;
        if (cVar != null) {
            eVar2 = cVar.b;
        }
        return i.a(eVar, eVar2);
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    @Override // n0.a.a.a.u0.j.w.o.f
    public final e k() {
        return this.b;
    }

    public String toString() {
        StringBuilder s = a.s("Class{");
        k0 p = this.b.p();
        i.b(p, "classDescriptor.defaultType");
        s.append(p);
        s.append('}');
        return s.toString();
    }
}
