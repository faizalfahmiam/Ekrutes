package p0.a.a.a.u0.d.a.e0;

import o0.b.a.a.a;
import p0.a.a.a.u0.b.a1.h;
import p0.z.c.i;

public final class c<T> {
    public final T a;
    public final h b;

    public c(T t, h hVar) {
        this.a = t;
        this.b = hVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return i.a(this.a, cVar.a) && i.a(this.b, cVar.b);
    }

    public int hashCode() {
        T t = this.a;
        int i = 0;
        int hashCode = (t != null ? t.hashCode() : 0) * 31;
        h hVar = this.b;
        if (hVar != null) {
            i = hVar.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder s = a.s("EnhancementResult(result=");
        s.append((Object) this.a);
        s.append(", enhancementAnnotations=");
        s.append(this.b);
        s.append(")");
        return s.toString();
    }
}
