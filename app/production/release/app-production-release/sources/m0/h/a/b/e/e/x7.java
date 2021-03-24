package m0.h.a.b.e.e;

public final class x7 implements y7 {
    public static final z1<Boolean> a;
    public static final z1<Long> b;

    static {
        g2 g2Var = new g2(a2.a("com.google.android.gms.measurement"));
        a = g2Var.c("measurement.sdk.attribution.cache", true);
        b = g2Var.a("measurement.sdk.attribution.cache.ttl", 604800000);
    }

    @Override // m0.h.a.b.e.e.y7
    public final boolean a() {
        return a.d().booleanValue();
    }

    @Override // m0.h.a.b.e.e.y7
    public final long b() {
        return b.d().longValue();
    }
}
