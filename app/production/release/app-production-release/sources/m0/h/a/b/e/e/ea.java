package m0.h.a.b.e.e;

public final class ea implements ba {
    public static final z1<Boolean> a;
    public static final z1<Boolean> b;
    public static final z1<Boolean> c;

    static {
        g2 g2Var = new g2(a2.a("com.google.android.gms.measurement"));
        a = g2Var.c("measurement.client.global_params.dev", false);
        b = g2Var.c("measurement.service.global_params_in_payload", true);
        c = g2Var.c("measurement.service.global_params", false);
    }

    @Override // m0.h.a.b.e.e.ba
    public final boolean a() {
        return true;
    }

    @Override // m0.h.a.b.e.e.ba
    public final boolean b() {
        return a.d().booleanValue();
    }

    @Override // m0.h.a.b.e.e.ba
    public final boolean c() {
        return b.d().booleanValue();
    }

    @Override // m0.h.a.b.e.e.ba
    public final boolean d() {
        return c.d().booleanValue();
    }
}
