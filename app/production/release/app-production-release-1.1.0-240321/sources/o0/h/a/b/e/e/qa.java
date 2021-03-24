package o0.h.a.b.e.e;

public final class qa implements na {
    public static final z1<Boolean> a;
    public static final z1<Boolean> b;

    static {
        g2 g2Var = new g2(a2.a("com.google.android.gms.measurement"));
        a = g2Var.c("measurement.sdk.screen.manual_screen_view_logging", true);
        b = g2Var.c("measurement.sdk.screen.disabling_automatic_reporting", true);
    }

    @Override // o0.h.a.b.e.e.na
    public final boolean a() {
        return true;
    }

    @Override // o0.h.a.b.e.e.na
    public final boolean b() {
        return a.d().booleanValue();
    }

    @Override // o0.h.a.b.e.e.na
    public final boolean c() {
        return b.d().booleanValue();
    }
}
