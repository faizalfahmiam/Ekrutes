package p0.a.a.a;

import java.lang.ref.SoftReference;
import p0.z.b.a;

public class j0<T> extends l0<T> {
    public final a<T> b;
    public volatile SoftReference<Object> c;

    public j0(T t, a<T> aVar) {
        if (aVar != null) {
            this.c = null;
            this.b = aVar;
            if (t != null) {
                this.c = new SoftReference<>(t);
                return;
            }
            return;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal", "<init>"));
    }

    public T a() {
        T t;
        Object obj = l0.a;
        SoftReference<Object> softReference = this.c;
        if (softReference == null || (t = (T) softReference.get()) == null) {
            T invoke = this.b.invoke();
            if (invoke != null) {
                obj = invoke;
            }
            this.c = new SoftReference<>(obj);
            return invoke;
        } else if (t == obj) {
            return null;
        } else {
            return t;
        }
    }
}
