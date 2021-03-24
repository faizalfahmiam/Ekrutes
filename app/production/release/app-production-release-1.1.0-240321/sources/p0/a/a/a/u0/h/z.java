package p0.a.a.a.u0.h;

import com.karumi.dexter.BuildConfig;

public enum z {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(BuildConfig.FLAVOR),
    BYTE_STRING(c.f),
    ENUM(null),
    MESSAGE(null);
    
    public final Object f;

    /* access modifiers changed from: public */
    z(Object obj) {
        this.f = obj;
    }
}
