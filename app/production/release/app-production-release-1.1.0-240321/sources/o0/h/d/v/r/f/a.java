package o0.h.d.v.r.f;

import o0.h.d.v.r.b;
import o0.h.d.v.r.c;

public final class a {
    public final b a;
    public final b b;
    public final c c;

    public a(b bVar, b bVar2, c cVar, boolean z) {
        this.a = bVar;
        this.b = bVar2;
        this.c = cVar;
    }

    public static boolean a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static int b(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return a(this.a, aVar.a) && a(this.b, aVar.b) && a(this.c, aVar.c);
    }

    public int hashCode() {
        return (b(this.a) ^ b(this.b)) ^ b(this.c);
    }

    public String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("[ ");
        sb.append(this.a);
        sb.append(" , ");
        sb.append(this.b);
        sb.append(" : ");
        c cVar = this.c;
        if (cVar == null) {
            obj = "null";
        } else {
            obj = Integer.valueOf(cVar.a);
        }
        sb.append(obj);
        sb.append(" ]");
        return sb.toString();
    }
}
