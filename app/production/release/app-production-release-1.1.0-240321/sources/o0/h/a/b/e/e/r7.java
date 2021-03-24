package o0.h.a.b.e.e;

public final class r7 implements s7 {
    public static final z1<Boolean> a;

    static {
        g2 g2Var = new g2(a2.a("com.google.android.gms.measurement"));
        a = g2Var.c("measurement.androidId.delete_feature", true);
        g2Var.c("measurement.log_androidId_enabled", false);
    }

    @Override // o0.h.a.b.e.e.s7
    public final boolean a() {
        return a.d().booleanValue();
    }
}
