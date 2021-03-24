package o0.d.a.q;

import java.security.MessageDigest;
import java.util.Objects;
import o0.b.a.a.a;
import o0.d.a.l.m;

public final class d implements m {
    public final Object b;

    public d(Object obj) {
        Objects.requireNonNull(obj, "Argument must not be null");
        this.b = obj;
    }

    @Override // o0.d.a.l.m
    public void b(MessageDigest messageDigest) {
        messageDigest.update(this.b.toString().getBytes(m.a));
    }

    @Override // o0.d.a.l.m
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.b.equals(((d) obj).b);
        }
        return false;
    }

    @Override // o0.d.a.l.m
    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        StringBuilder s = a.s("ObjectKey{object=");
        s.append(this.b);
        s.append('}');
        return s.toString();
    }
}
