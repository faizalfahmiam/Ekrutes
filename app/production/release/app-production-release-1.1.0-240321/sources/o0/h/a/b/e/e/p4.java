package o0.h.a.b.e.e;

import com.karumi.dexter.BuildConfig;

/* JADX WARN: Init of enum i can be incorrect */
/* JADX WARN: Init of enum p can be incorrect */
public enum p4 {
    VOID(Void.class, Void.class, null),
    INT(r1, Integer.class, 0),
    LONG(Long.TYPE, Long.class, 0L),
    FLOAT(Float.TYPE, Float.class, Float.valueOf(0.0f)),
    DOUBLE(Double.TYPE, Double.class, Double.valueOf(0.0d)),
    BOOLEAN(Boolean.TYPE, Boolean.class, Boolean.FALSE),
    STRING(String.class, String.class, BuildConfig.FLAVOR),
    BYTE_STRING(g3.class, g3.class, g3.g),
    ENUM(r1, Integer.class, null),
    MESSAGE(Object.class, Object.class, null);
    
    public final Class<?> f;
    public final Object g;

    /* access modifiers changed from: public */
    static {
        Class cls = Integer.TYPE;
    }

    /* access modifiers changed from: public */
    p4(Class cls, Class cls2, Object obj) {
        this.f = cls2;
        this.g = obj;
    }
}
