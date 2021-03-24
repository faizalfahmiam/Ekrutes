package m0.h.a.a.i.b;

import m0.b.a.a.a;

public final class h extends n {
    public final long a;

    public h(long j) {
        this.a = j;
    }

    @Override // m0.h.a.a.i.b.n
    public long a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof n) && this.a == ((n) obj).a();
    }

    public int hashCode() {
        long j = this.a;
        return 1000003 ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder s = a.s("LogResponse{nextRequestWaitMillis=");
        s.append(this.a);
        s.append("}");
        return s.toString();
    }
}
