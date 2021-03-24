package o0.h.a.b.f.b;

import android.content.SharedPreferences;
import java.util.Objects;

public final class w6 implements Runnable {
    public final /* synthetic */ boolean f;
    public final /* synthetic */ f6 g;

    public w6(f6 f6Var, boolean z) {
        this.g = f6Var;
        this.f = z;
    }

    public final void run() {
        f6 f6Var = this.g;
        boolean z = this.f;
        f6Var.b();
        Objects.requireNonNull(f6Var.a);
        f6Var.u();
        f6Var.j().m.b("Setting app measurement enabled (FE)", Boolean.valueOf(z));
        j4 l = f6Var.l();
        l.b();
        SharedPreferences.Editor edit = l.w().edit();
        edit.putBoolean("measurement_enabled", z);
        edit.apply();
        f6Var.L();
    }
}
