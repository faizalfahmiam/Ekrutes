package o0.h.a.a.j.s.i;

import java.util.Objects;
import o0.b.a.a.a;
import o0.h.a.a.j.f;
import o0.h.a.a.j.i;

public final class b extends h {
    public final long a;
    public final i b;
    public final f c;

    public b(long j, i iVar, f fVar) {
        this.a = j;
        Objects.requireNonNull(iVar, "Null transportContext");
        this.b = iVar;
        Objects.requireNonNull(fVar, "Null event");
        this.c = fVar;
    }

    @Override // o0.h.a.a.j.s.i.h
    public f a() {
        return this.c;
    }

    @Override // o0.h.a.a.j.s.i.h
    public long b() {
        return this.a;
    }

    @Override // o0.h.a.a.j.s.i.h
    public i c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.a == hVar.b() && this.b.equals(hVar.c()) && this.c.equals(hVar.a());
    }

    public int hashCode() {
        long j = this.a;
        return this.c.hashCode() ^ ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public String toString() {
        StringBuilder s = a.s("PersistedEvent{id=");
        s.append(this.a);
        s.append(", transportContext=");
        s.append(this.b);
        s.append(", event=");
        s.append(this.c);
        s.append("}");
        return s.toString();
    }
}
