package o0.h.a.b.f.b;

import android.os.Bundle;
import java.util.Objects;
import o0.g.a.a.c;

public final class r6 implements Runnable {
    public final /* synthetic */ Bundle f;
    public final /* synthetic */ f6 g;

    public r6(f6 f6Var, Bundle bundle) {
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
        if (!f6Var.a.d()) {
            f6Var.j().n.a("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            f6Var.q().A(new fa(bundle.getString("app_id"), bundle.getString("origin"), new r9(bundle.getString("name"), 0, null, null), bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), f6Var.e().A(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), bundle.getString("origin"), bundle.getLong("creation_timestamp"))));
        } catch (IllegalArgumentException unused) {
        }
    }
}
