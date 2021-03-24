package p0.a.a.a.u0.e;

import p0.a.a.a.u0.h.i;

public enum x implements i.a {
    INTERNAL(0),
    PRIVATE(1),
    PROTECTED(2),
    PUBLIC(3),
    PRIVATE_TO_THIS(4),
    LOCAL(5);
    
    public final int f;

    /* access modifiers changed from: public */
    x(int i) {
        this.f = i;
    }

    @Override // p0.a.a.a.u0.h.i.a
    public final int g() {
        return this.f;
    }
}
