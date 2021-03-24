package m0.h.a.b.e.e;

public final class t9 implements u9 {
    public static final z1<Boolean> a;
    public static final z1<Boolean> b;

    static {
        g2 g2Var = new g2(a2.a("com.google.android.gms.measurement"));
        a = g2Var.c("measurement.collection.efficient_engagement_reporting_enabled_2", true);
        b = g2Var.c("measurement.collection.redundant_engagement_removal_enabled", false);
        g2Var.a("measurement.id.collection.redundant_engagement_removal_enabled", 0);
    }

    @Override // m0.h.a.b.e.e.u9
    public final boolean a() {
        return a.d().booleanValue();
    }

    @Override // m0.h.a.b.e.e.u9
    public final boolean b() {
        return b.d().booleanValue();
    }
}
