package o0.h.a.b.f.b;

import android.os.Bundle;
import java.util.Objects;
import o0.g.a.a.c;

public final class o6 implements Runnable {
    public final /* synthetic */ Bundle f;
    public final /* synthetic */ f6 g;

    public o6(f6 f6Var, Bundle bundle) {
        this.g = f6Var;
        this.f = bundle;
    }

    public final void run() {
        f6 f6Var = this.g;
        Bundle bundle = this.f;
        f6Var.b();
        f6Var.u();
        Objects.requireNonNull(bundle, "null reference");
        c.e(bundle.getString("name"));
        c.e(bundle.getString("origin"));
        Objects.requireNonNull(bundle.get("value"), "null reference");
        if (!f6Var.a.d()) {
            f6Var.j().n.a("Conditional property not set since app measurement is disabled");
            return;
        }
        r9 r9Var = new r9(bundle.getString("name"), bundle.getLong("triggered_timestamp"), bundle.get("value"), bundle.getString("origin"));
        try {
            n A = f6Var.e().A(bundle.getString("app_id"), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), bundle.getString("origin"), 0);
            f6Var.q().A(new fa(bundle.getString("app_id"), bundle.getString("origin"), r9Var, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), f6Var.e().A(bundle.getString("app_id"), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), bundle.getString("origin"), 0), bundle.getLong("trigger_timeout"), A, bundle.getLong("time_to_live"), f6Var.e().A(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), bundle.getString("origin"), 0)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
