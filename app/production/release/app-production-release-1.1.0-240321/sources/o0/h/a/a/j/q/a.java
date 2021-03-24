package o0.h.a.a.j.q;

import java.util.Arrays;
import o0.h.a.a.j.f;

public final class a extends f {
    public final Iterable<f> a;
    public final byte[] b;

    public a(Iterable iterable, byte[] bArr, C0069a aVar) {
        this.a = iterable;
        this.b = bArr;
    }

    @Override // o0.h.a.a.j.q.f
    public Iterable<f> a() {
        return this.a;
    }

    @Override // o0.h.a.a.j.q.f
    public byte[] b() {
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
        if (this.a.equals(fVar.a())) {
            if (Arrays.equals(this.b, fVar instanceof a ? ((a) fVar).b : fVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("BackendRequest{events=");
        s.append(this.a);
        s.append(", extras=");
        s.append(Arrays.toString(this.b));
        s.append("}");
        return s.toString();
    }
}
