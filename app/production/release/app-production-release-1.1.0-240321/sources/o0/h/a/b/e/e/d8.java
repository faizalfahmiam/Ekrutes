package o0.h.a.b.e.e;

public final class d8 implements e8 {
    public static final z1<Boolean> a;
    public static final z1<Boolean> b;

    static {
        g2 g2Var = new g2(a2.a("com.google.android.gms.measurement"));
        a = g2Var.c("measurement.service.configurable_service_limits", false);
        b = g2Var.c("measurement.client.configurable_service_limits", false);
        g2Var.a("measurement.id.service.configurable_service_limits", 0);
    }

    @Override // o0.h.a.b.e.e.e8
    public final boolean a() {
        return true;
    }

    @Override // o0.h.a.b.e.e.e8
    public final boolean b() {
        return a.d().booleanValue();
    }

    @Override // o0.h.a.b.e.e.e8
    public final boolean c() {
        return b.d().booleanValue();
    }
}
