package m0.h.a.b.e.e;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class m2<T> extends k2<T> {
    public final T f;

    public m2(T t) {
        this.f = t;
    }

    @Override // m0.h.a.b.e.e.k2
    public final boolean b() {
        return true;
    }

    @Override // m0.h.a.b.e.e.k2
    public final T c() {
        return this.f;
    }

    public final boolean equals(@NullableDecl Object obj) {
        if (obj instanceof m2) {
            return this.f.equals(((m2) obj).f);
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode() + 1502476572;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f);
        StringBuilder sb = new StringBuilder(valueOf.length() + 13);
        sb.append("Optional.of(");
        sb.append(valueOf);
        sb.append(")");
        return sb.toString();
    }
}
