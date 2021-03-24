package o0.i.a;

public enum q {
    NO_CACHE(1),
    NO_STORE(2);
    
    public final int f;

    /* access modifiers changed from: public */
    q(int i2) {
        this.f = i2;
    }

    public static boolean f(int i2) {
        return (i2 & 1) == 0;
    }
}
