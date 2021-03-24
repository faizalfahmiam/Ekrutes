package m0.h.a.b.e.e;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class j2<T> extends k2<T> {
    public static final j2<Object> f = new j2<>();

    @Override // m0.h.a.b.e.e.k2
    public final boolean b() {
        return false;
    }

    @Override // m0.h.a.b.e.e.k2
    public final T c() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    public final boolean equals(@NullableDecl Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }
}
