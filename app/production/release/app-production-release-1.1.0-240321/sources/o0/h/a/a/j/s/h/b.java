package o0.h.a.a.j.s.h;

import java.util.Map;
import java.util.Objects;
import o0.h.a.a.d;
import o0.h.a.a.j.s.h.f;
import o0.h.a.a.j.u.a;

public final class b extends f {
    public final a a;
    public final Map<d, f.a> b;

    public b(a aVar, Map<d, f.a> map) {
        Objects.requireNonNull(aVar, "Null clock");
        this.a = aVar;
        Objects.requireNonNull(map, "Null values");
        this.b = map;
    }

    @Override // o0.h.a.a.j.s.h.f
    public a a() {
        return this.a;
    }

    @Override // o0.h.a.a.j.s.h.f
    public Map<d, f.a> c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.a.equals(fVar.a()) && this.b.equals(fVar.c());
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("SchedulerConfig{clock=");
        s.append(this.a);
        s.append(", values=");
        s.append(this.b);
        s.append("}");
        return s.toString();
    }
}
