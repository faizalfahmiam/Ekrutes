package o0.h.a.b.e.e;

import java.nio.charset.Charset;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public final class c6 {
    public static final c6 c = new c6();
    public final e6 a = new f5();
    public final ConcurrentMap<Class<?>, f6<?>> b = new ConcurrentHashMap();

    public final <T> f6<T> a(Class<T> cls) {
        f6<T> f6Var;
        l5 l5Var;
        v3<?> v3Var;
        t6<?, ?> t6Var;
        y4 y4Var;
        v5 v5Var;
        u5 u5Var;
        Class<?> cls2;
        Charset charset = j4.a;
        Objects.requireNonNull(cls, "messageType");
        f6<T> f6Var2 = (f6<T>) this.b.get(cls);
        if (f6Var2 != null) {
            return f6Var2;
        }
        f5 f5Var = (f5) this.a;
        Objects.requireNonNull(f5Var);
        Class<?> cls3 = h6.a;
        if (g4.class.isAssignableFrom(cls) || (cls2 = h6.a) == null || cls2.isAssignableFrom(cls)) {
            m5 b2 = f5Var.a.b(cls);
            boolean b3 = b2.b();
            boolean isAssignableFrom = g4.class.isAssignableFrom(cls);
            if (b3) {
                if (isAssignableFrom) {
                    t6<?, ?> t6Var2 = h6.d;
                    v3<?> v3Var2 = x3.a;
                    u5Var = new u5(t6Var2, x3.a, b2.c());
                } else {
                    t6<?, ?> t6Var3 = h6.b;
                    v3<?> v3Var3 = x3.b;
                    if (v3Var3 != null) {
                        u5Var = new u5(t6Var3, v3Var3, b2.c());
                    } else {
                        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                    }
                }
                f6Var = u5Var;
            } else {
                boolean z = false;
                if (isAssignableFrom) {
                    if (b2.a() == 1) {
                        z = true;
                    }
                    if (z) {
                        v5Var = x5.b;
                        y4Var = y4.b;
                        t6Var = h6.d;
                        v3<?> v3Var4 = x3.a;
                        v3Var = x3.a;
                    } else {
                        v5Var = x5.b;
                        y4Var = y4.b;
                        t6Var = h6.d;
                        v3Var = null;
                    }
                    l5Var = n5.b;
                } else {
                    if (b2.a() == 1) {
                        z = true;
                    }
                    if (z) {
                        v5 v5Var2 = x5.a;
                        y4Var = y4.a;
                        t6Var = h6.b;
                        v3Var = x3.b;
                        if (v3Var != null) {
                            l5Var = n5.a;
                            v5Var = v5Var2;
                        } else {
                            throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                        }
                    } else {
                        v5Var = x5.a;
                        y4Var = y4.a;
                        t6Var = h6.c;
                        v3Var = null;
                        l5Var = n5.a;
                    }
                }
                f6Var = t5.n(b2, v5Var, y4Var, t6Var, v3Var, l5Var);
            }
            f6<T> f6Var3 = (f6<T>) this.b.putIfAbsent(cls, f6Var);
            return f6Var3 != null ? f6Var3 : f6Var;
        }
        throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
    }

    public final <T> f6<T> b(T t) {
        return a(t.getClass());
    }
}
