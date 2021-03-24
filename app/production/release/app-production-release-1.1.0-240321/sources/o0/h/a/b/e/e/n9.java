package o0.h.a.b.e.e;

public final class n9 implements o9 {
    public static final z1<Boolean> a;

    static {
        g2 g2Var = new g2(a2.a("com.google.android.gms.measurement"));
        a = g2Var.c("measurement.client.sessions.check_on_reset_and_enable2", true);
        g2Var.c("measurement.client.sessions.check_on_startup", true);
        g2Var.c("measurement.client.sessions.start_session_before_view_screen", true);
    }

    @Override // o0.h.a.b.e.e.o9
    public final boolean a() {
        return true;
    }

    @Override // o0.h.a.b.e.e.o9
    public final boolean b() {
        return a.d().booleanValue();
    }
}
