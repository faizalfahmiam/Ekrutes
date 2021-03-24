package o0.h.a.a.j.q;

import java.util.Objects;
import o0.b.a.a.a;
import o0.h.a.a.j.q.g;

public final class b extends g {
    public final g.a a;
    public final long b;

    public b(g.a aVar, long j) {
        Objects.requireNonNull(aVar, "Null status");
        this.a = aVar;
        this.b = j;
    }

    @Override // o0.h.a.a.j.q.g
    public long b() {
        return this.b;
    }

    @Override // o0.h.a.a.j.q.g
    public g.a c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.a.equals(gVar.c()) && this.b == gVar.b();
    }

    public int hashCode() {
        long j = this.b;
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder s = a.s("BackendResponse{status=");
        s.append(this.a);
        s.append(", nextRequestWaitMillis=");
        s.append(this.b);
        s.append("}");
        return s.toString();
    }
}
