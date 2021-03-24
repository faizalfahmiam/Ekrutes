package o0.h.c.b0;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;

public class a<T> {
    public final Class<? super T> a;
    public final Type b;
    public final int c;

    public a() {
        Type genericSuperclass = a.class.getGenericSuperclass();
        if (!(genericSuperclass instanceof Class)) {
            Type a2 = o0.h.c.a0.a.a(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
            this.b = a2;
            this.a = (Class<? super T>) o0.h.c.a0.a.e(a2);
            this.c = a2.hashCode();
            return;
        }
        throw new RuntimeException("Missing type parameter.");
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && o0.h.c.a0.a.c(this.b, ((a) obj).b);
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        return o0.h.c.a0.a.i(this.b);
    }

    public a(Type type) {
        Objects.requireNonNull(type);
        Type a2 = o0.h.c.a0.a.a(type);
        this.b = a2;
        this.a = (Class<? super T>) o0.h.c.a0.a.e(a2);
        this.c = a2.hashCode();
    }
}
