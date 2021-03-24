package p0.a.a.a;

import p0.z.b.a;

public class k0<T> extends l0<T> {
    public final a<T> b;
    public volatile Object c;

    public k0(a<T> aVar) {
        if (aVar != null) {
            this.c = null;
            this.b = aVar;
            return;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazyVal", "<init>"));
    }

    public T a() {
        Object obj = l0.a;
        T t = (T) this.c;
        if (t == null) {
            T invoke = this.b.invoke();
            if (invoke != null) {
                obj = invoke;
            }
            this.c = obj;
            return invoke;
        } else if (t == obj) {
            return null;
        } else {
            return t;
        }
    }
}
