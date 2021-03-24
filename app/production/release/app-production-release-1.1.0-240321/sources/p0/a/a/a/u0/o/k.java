package p0.a.a.a.u0.o;

public enum k {
    IGNORE("ignore"),
    WARN("warn"),
    STRICT("strict");
    
    public final String f;

    /* access modifiers changed from: public */
    k(String str) {
        this.f = str;
    }

    public final boolean f() {
        return this == WARN;
    }
}
