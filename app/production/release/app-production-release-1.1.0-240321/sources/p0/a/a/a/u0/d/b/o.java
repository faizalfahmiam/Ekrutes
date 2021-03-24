package p0.a.a.a.u0.d.b;

import o0.b.a.a.a;
import p0.a.a.a.u0.e.a0.b.e;
import p0.j;
import p0.z.c.f;
import p0.z.c.i;

public final class o {
    public final String a;

    public o(String str, f fVar) {
        this.a = str;
    }

    public static final o a(String str, String str2) {
        if (str == null) {
            i.f("name");
            throw null;
        } else if (str2 != null) {
            return new o(a.L(str, '#', str2), null);
        } else {
            i.f("desc");
            throw null;
        }
    }

    public static final o b(e eVar) {
        if (eVar instanceof e.b) {
            return c(eVar.c(), eVar.b());
        }
        if (eVar instanceof e.a) {
            return a(eVar.c(), eVar.b());
        }
        throw new j();
    }

    public static final o c(String str, String str2) {
        if (str == null) {
            i.f("name");
            throw null;
        } else if (str2 != null) {
            return new o(a.h(str, str2), null);
        } else {
            i.f("desc");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof o) && i.a(this.a, ((o) obj).a);
        }
        return true;
    }

    public int hashCode() {
        String str = this.a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return a.l(a.s("MemberSignature(signature="), this.a, ")");
    }
}
