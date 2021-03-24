package o0.h.a.b.e.e;

public final class i8 implements f8 {
    public static final z1<Boolean> a;

    static {
        g2 g2Var = new g2(a2.a("com.google.android.gms.measurement"));
        a = g2Var.c("measurement.sdk.dynamite.allow_remote_dynamite2", false);
        g2Var.c("measurement.collection.init_params_control_enabled", true);
        g2Var.c("measurement.sdk.dynamite.use_dynamite3", true);
        g2Var.a("measurement.id.sdk.dynamite.use_dynamite", 0);
    }

    @Override // o0.h.a.b.e.e.f8
    public final boolean a() {
        return a.d().booleanValue();
    }
}
