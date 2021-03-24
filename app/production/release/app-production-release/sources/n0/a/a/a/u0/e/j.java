package n0.a.a.a.u0.e;

import n0.a.a.a.u0.h.i;

public enum j implements i.a {
    DECLARATION(0),
    FAKE_OVERRIDE(1),
    DELEGATION(2),
    SYNTHESIZED(3);
    
    public final int f;

    /* access modifiers changed from: public */
    j(int i) {
        this.f = i;
    }

    @Override // n0.a.a.a.u0.h.i.a
    public final int g() {
        return this.f;
    }
}
