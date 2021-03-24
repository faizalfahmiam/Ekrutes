package n0.z.c;

import m0.b.a.a.a;
import n0.a.b;
import n0.a.f;

public class h extends b implements g, f {
    public final int i;

    public h(int i2) {
        this.i = i2;
    }

    public h(int i2, Object obj) {
        super(obj);
        this.i = i2;
    }

    @Override // n0.z.c.g
    public int b() {
        return this.i;
    }

    @Override // n0.z.c.b
    public b c() {
        return u.a.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (f() != null ? f().equals(hVar.f()) : hVar.f() == null) {
                if (!d().equals(hVar.d()) || !j().equals(hVar.j()) || !i.a(this.g, hVar.g)) {
                    return false;
                }
                return true;
            }
            return false;
        } else if (obj instanceof f) {
            return obj.equals(a());
        } else {
            return false;
        }
    }

    public int hashCode() {
        return j().hashCode() + ((d().hashCode() + (f() == null ? 0 : f().hashCode() * 31)) * 31);
    }

    public String toString() {
        b a = a();
        if (a != this) {
            return a.toString();
        }
        if ("<init>".equals(d())) {
            return "constructor (Kotlin reflection is not available)";
        }
        StringBuilder s = a.s("function ");
        s.append(d());
        s.append(" (Kotlin reflection is not available)");
        return s.toString();
    }
}
