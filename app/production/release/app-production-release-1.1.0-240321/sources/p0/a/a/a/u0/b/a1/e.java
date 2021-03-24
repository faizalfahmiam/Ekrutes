package p0.a.a.a.u0.b.a1;

import p0.q;
import p0.z.c.i;

public enum e {
    FIELD(null),
    FILE(null),
    PROPERTY(null),
    PROPERTY_GETTER("get"),
    PROPERTY_SETTER("set"),
    RECEIVER(null),
    CONSTRUCTOR_PARAMETER("param"),
    SETTER_PARAMETER("setparam"),
    PROPERTY_DELEGATE_FIELD("delegate");
    
    public final String f;

    /* access modifiers changed from: public */
    e(String str) {
        if (str == null) {
            String name = name();
            if (name != null) {
                str = name.toLowerCase();
                i.b(str, "(this as java.lang.String).toLowerCase()");
            } else {
                throw new q("null cannot be cast to non-null type java.lang.String");
            }
        }
        this.f = str;
    }
}
