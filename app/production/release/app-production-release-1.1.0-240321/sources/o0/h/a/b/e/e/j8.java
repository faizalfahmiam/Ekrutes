package o0.h.a.b.e.e;

public final class j8 implements k8 {
    public static final z1<Boolean> a;
    public static final z1<Boolean> b;
    public static final z1<Boolean> c;
    public static final z1<Boolean> d;
    public static final z1<Boolean> e;
    public static final z1<Boolean> f;

    static {
        g2 g2Var = new g2(a2.a("com.google.android.gms.measurement"));
        a = g2Var.c("measurement.gold.enhanced_ecommerce.format_logs", true);
        b = g2Var.c("measurement.gold.enhanced_ecommerce.log_nested_complex_events", true);
        c = g2Var.c("measurement.gold.enhanced_ecommerce.nested_param_daily_event_count", true);
        d = g2Var.c("measurement.gold.enhanced_ecommerce.updated_schema.client", true);
        e = g2Var.c("measurement.gold.enhanced_ecommerce.updated_schema.service", true);
        f = g2Var.c("measurement.gold.enhanced_ecommerce.upload_nested_complex_events", true);
    }

    @Override // o0.h.a.b.e.e.k8
    public final boolean a() {
        return true;
    }

    @Override // o0.h.a.b.e.e.k8
    public final boolean b() {
        return a.d().booleanValue();
    }

    @Override // o0.h.a.b.e.e.k8
    public final boolean c() {
        return b.d().booleanValue();
    }

    @Override // o0.h.a.b.e.e.k8
    public final boolean d() {
        return c.d().booleanValue();
    }

    @Override // o0.h.a.b.e.e.k8
    public final boolean e() {
        return d.d().booleanValue();
    }

    @Override // o0.h.a.b.e.e.k8
    public final boolean l() {
        return e.d().booleanValue();
    }

    @Override // o0.h.a.b.e.e.k8
    public final boolean m() {
        return f.d().booleanValue();
    }
}
