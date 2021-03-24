package m0.h.a.b.e.e;

import java.util.Objects;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class p2<T> implements l2<T> {
    public volatile l2<T> f;
    public volatile boolean g;
    @NullableDecl
    public T h;

    public p2(l2<T> l2Var) {
        Objects.requireNonNull(l2Var);
        this.f = l2Var;
    }

    @Override // m0.h.a.b.e.e.l2
    public final T a() {
        if (!this.g) {
            synchronized (this) {
                if (!this.g) {
                    T a = this.f.a();
                    this.h = a;
                    this.g = true;
                    this.f = null;
                    return a;
                }
            }
        }
        return this.h;
    }

    public final String toString() {
        Object obj = this.f;
        if (obj == null) {
            String valueOf = String.valueOf(this.h);
            StringBuilder sb = new StringBuilder(valueOf.length() + 25);
            sb.append("<supplier that returned ");
            sb.append(valueOf);
            sb.append(">");
            obj = sb.toString();
        }
        String valueOf2 = String.valueOf(obj);
        StringBuilder sb2 = new StringBuilder(valueOf2.length() + 19);
        sb2.append("Suppliers.memoize(");
        sb2.append(valueOf2);
        sb2.append(")");
        return sb2.toString();
    }
}
