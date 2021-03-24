package o0.h.a.b.e.e;

public final class ra implements sa {
    public static final z1<Long> a;

    static {
        g2 g2Var = new g2(a2.a("com.google.android.gms.measurement"));
        g2Var.a("measurement.id.max_bundles_per_iteration", 0);
        a = g2Var.a("measurement.max_bundles_per_iteration", 2);
    }

    @Override // o0.h.a.b.e.e.sa
    public final long a() {
        return a.d().longValue();
    }
}
