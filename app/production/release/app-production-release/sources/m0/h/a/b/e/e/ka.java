package m0.h.a.b.e.e;

public final class ka implements ha {
    public static final z1<Boolean> a;
    public static final z1<Boolean> b;
    public static final z1<Boolean> c;
    public static final z1<Boolean> d;

    static {
        g2 g2Var = new g2(a2.a("com.google.android.gms.measurement"));
        a = g2Var.c("measurement.sdk.collection.enable_extend_user_property_size", true);
        b = g2Var.c("measurement.sdk.collection.last_deep_link_referrer2", true);
        c = g2Var.c("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        d = g2Var.c("measurement.sdk.collection.last_gclid_from_referrer2", false);
        g2Var.a("measurement.id.sdk.collection.last_deep_link_referrer2", 0);
    }

    @Override // m0.h.a.b.e.e.ha
    public final boolean a() {
        return a.d().booleanValue();
    }

    @Override // m0.h.a.b.e.e.ha
    public final boolean b() {
        return b.d().booleanValue();
    }

    @Override // m0.h.a.b.e.e.ha
    public final boolean c() {
        return c.d().booleanValue();
    }

    @Override // m0.h.a.b.e.e.ha
    public final boolean d() {
        return d.d().booleanValue();
    }
}
