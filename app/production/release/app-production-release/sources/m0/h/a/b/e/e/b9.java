package m0.h.a.b.e.e;

public final class b9 implements c9 {
    public static final z1<Boolean> a;

    static {
        g2 g2Var = new g2(a2.a("com.google.android.gms.measurement"));
        a = g2Var.c("measurement.sdk.referrer.delayed_install_referrer_api", false);
        g2Var.a("measurement.id.sdk.referrer.delayed_install_referrer_api", 0);
    }

    @Override // m0.h.a.b.e.e.c9
    public final boolean a() {
        return true;
    }

    @Override // m0.h.a.b.e.e.c9
    public final boolean b() {
        return a.d().booleanValue();
    }
}
