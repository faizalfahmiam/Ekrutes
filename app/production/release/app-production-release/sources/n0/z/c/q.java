package n0.z.c;

import m0.b.a.a.a;
import n0.a.b;
import n0.a.j;

public abstract class q extends b implements j {
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (!f().equals(qVar.f()) || !d().equals(qVar.d()) || !j().equals(qVar.j()) || !i.a(this.g, qVar.g)) {
                return false;
            }
            return true;
        } else if (obj instanceof j) {
            return obj.equals(a());
        } else {
            return false;
        }
    }

    public int hashCode() {
        int hashCode = d().hashCode();
        return j().hashCode() + ((hashCode + (f().hashCode() * 31)) * 31);
    }

    public String toString() {
        b a = a();
        if (a != this) {
            return a.toString();
        }
        StringBuilder s = a.s("property ");
        s.append(d());
        s.append(" (Kotlin reflection is not available)");
        return s.toString();
    }
}
