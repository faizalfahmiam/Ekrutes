package m0.h.a.b.e.e;

import java.io.Serializable;
import java.util.Objects;

public abstract class k2<T> implements Serializable {
    public static <T> k2<T> a(T t) {
        Objects.requireNonNull(t);
        return new m2(t);
    }

    public abstract boolean b();

    public abstract T c();
}
