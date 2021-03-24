package m0.h.b.h.e.k;

public enum o0 {
    DEVELOPER(1),
    USER_SIDELOAD(2),
    TEST_DISTRIBUTION(3),
    APP_STORE(4);
    
    public final int f;

    /* access modifiers changed from: public */
    o0(int i) {
        this.f = i;
    }

    public static o0 f(String str) {
        return str != null ? APP_STORE : DEVELOPER;
    }

    public String toString() {
        return Integer.toString(this.f);
    }
}
