package p0.a.a.a.u0.c.a;

import java.io.Serializable;
import p0.z.c.f;

public final class e implements Serializable {
    public static final e h = new e(-1, -1);
    public static final a i = new a(null);
    public final int f;
    public final int g;

    public static final class a {
        public a(f fVar) {
        }
    }

    public e(int i2, int i3) {
        this.f = i2;
        this.g = i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f == eVar.f && this.g == eVar.g;
    }

    public int hashCode() {
        return (this.f * 31) + this.g;
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("Position(line=");
        s.append(this.f);
        s.append(", column=");
        return o0.b.a.a.a.k(s, this.g, ")");
    }
}
