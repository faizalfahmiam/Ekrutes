package p0.a.a.a.u0.k.b;

import p0.a.a.a.u0.e.z.a;
import p0.z.c.i;

public final class r<T extends a> {
    public final T a;
    public final T b;
    public final String c;
    public final p0.a.a.a.u0.f.a d;

    public r(T t, T t2, String str, p0.a.a.a.u0.f.a aVar) {
        if (t == null) {
            i.f("actualVersion");
            throw null;
        } else if (t2 == null) {
            i.f("expectedVersion");
            throw null;
        } else if (str == null) {
            i.f("filePath");
            throw null;
        } else if (aVar != null) {
            this.a = t;
            this.b = t2;
            this.c = str;
            this.d = aVar;
        } else {
            i.f("classId");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return i.a(this.a, rVar.a) && i.a(this.b, rVar.b) && i.a(this.c, rVar.c) && i.a(this.d, rVar.d);
    }

    public int hashCode() {
        T t = this.a;
        int i = 0;
        int hashCode = (t != null ? t.hashCode() : 0) * 31;
        T t2 = this.b;
        int hashCode2 = (hashCode + (t2 != null ? t2.hashCode() : 0)) * 31;
        String str = this.c;
        int hashCode3 = (hashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        p0.a.a.a.u0.f.a aVar = this.d;
        if (aVar != null) {
            i = aVar.hashCode();
        }
        return hashCode3 + i;
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("IncompatibleVersionErrorData(actualVersion=");
        s.append(this.a);
        s.append(", expectedVersion=");
        s.append(this.b);
        s.append(", filePath=");
        s.append(this.c);
        s.append(", classId=");
        s.append(this.d);
        s.append(")");
        return s.toString();
    }
}
