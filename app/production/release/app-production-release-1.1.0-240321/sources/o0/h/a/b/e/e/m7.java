package o0.h.a.b.e.e;

import com.karumi.dexter.BuildConfig;

public enum m7 {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(BuildConfig.FLAVOR),
    BYTE_STRING(g3.g),
    ENUM(null),
    MESSAGE(null);
    
    public final Object f;

    /* access modifiers changed from: public */
    m7(Object obj) {
        this.f = obj;
    }
}
