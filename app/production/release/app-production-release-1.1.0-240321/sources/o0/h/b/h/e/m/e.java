package o0.h.b.h.e.m;

import java.util.Arrays;
import o0.h.b.h.e.m.v;

public final class e extends v.c.a {
    public final String a;
    public final byte[] b;

    public e(String str, byte[] bArr, a aVar) {
        this.a = str;
        this.b = bArr;
    }

    @Override // o0.h.b.h.e.m.v.c.a
    public byte[] a() {
        return this.b;
    }

    @Override // o0.h.b.h.e.m.v.c.a
    public String b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.c.a)) {
            return false;
        }
        v.c.a aVar = (v.c.a) obj;
        if (this.a.equals(aVar.b())) {
            if (Arrays.equals(this.b, aVar instanceof e ? ((e) aVar).b : aVar.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("File{filename=");
        s.append(this.a);
        s.append(", contents=");
        s.append(Arrays.toString(this.b));
        s.append("}");
        return s.toString();
    }
}
