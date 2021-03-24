package m0.h.a.b.e.e;

public final class la implements ma {
    public static final z1<Boolean> a;
    public static final z1<Boolean> b;
    public static final z1<Boolean> c;

    static {
        g2 g2Var = new g2(a2.a("com.google.android.gms.measurement"));
        g2Var.a("measurement.id.lifecycle.app_in_background_parameter", 0);
        a = g2Var.c("measurement.lifecycle.app_backgrounded_engagement", false);
        b = g2Var.c("measurement.lifecycle.app_backgrounded_tracking", true);
        c = g2Var.c("measurement.lifecycle.app_in_background_parameter", false);
        g2Var.a("measurement.id.lifecycle.app_backgrounded_tracking", 0);
    }

    @Override // m0.h.a.b.e.e.ma
    public final boolean a() {
        return a.d().booleanValue();
    }

    @Override // m0.h.a.b.e.e.ma
    public final boolean b() {
        return b.d().booleanValue();
    }

    @Override // m0.h.a.b.e.e.ma
    public final boolean c() {
        return c.d().booleanValue();
    }
}
