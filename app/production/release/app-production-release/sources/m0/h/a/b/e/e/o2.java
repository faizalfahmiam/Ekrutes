package m0.h.a.b.e.e;

import java.io.Serializable;
import java.util.Arrays;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class o2<T> implements l2<T>, Serializable {
    @NullableDecl
    public final T f;

    public o2(@NullableDecl T t) {
        this.f = t;
    }

    @Override // m0.h.a.b.e.e.l2
    public final T a() {
        return this.f;
    }

    public final boolean equals(@NullableDecl Object obj) {
        if (!(obj instanceof o2)) {
            return false;
        }
        T t = this.f;
        T t2 = ((o2) obj).f;
        if (t != t2) {
            return t != null && t.equals(t2);
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f);
        StringBuilder sb = new StringBuilder(valueOf.length() + 22);
        sb.append("Suppliers.ofInstance(");
        sb.append(valueOf);
        sb.append(")");
        return sb.toString();
    }
}
