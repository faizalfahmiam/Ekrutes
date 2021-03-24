package n0;

import java.io.Serializable;

public final class d<T> implements g<T>, Serializable {
    public final T f;

    public d(T t) {
        this.f = t;
    }

    @Override // n0.g
    public T getValue() {
        return this.f;
    }

    public String toString() {
        return String.valueOf(this.f);
    }
}
