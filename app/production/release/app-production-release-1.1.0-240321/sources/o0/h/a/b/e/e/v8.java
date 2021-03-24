package o0.h.a.b.e.e;

public final class v8 implements w8 {
    public static final z1<Boolean> a;
    public static final z1<Boolean> b;
    public static final z1<Boolean> c;
    public static final z1<Boolean> d;

    static {
        g2 g2Var = new g2(a2.a("com.google.android.gms.measurement"));
        a = g2Var.c("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        b = g2Var.c("measurement.audience.refresh_event_count_filters_timestamp", false);
        c = g2Var.c("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        d = g2Var.c("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // o0.h.a.b.e.e.w8
    public final boolean a() {
        return true;
    }

    @Override // o0.h.a.b.e.e.w8
    public final boolean b() {
        return a.d().booleanValue();
    }

    @Override // o0.h.a.b.e.e.w8
    public final boolean c() {
        return b.d().booleanValue();
    }

    @Override // o0.h.a.b.e.e.w8
    public final boolean d() {
        return c.d().booleanValue();
    }

    @Override // o0.h.a.b.e.e.w8
    public final boolean e() {
        return d.d().booleanValue();
    }
}
