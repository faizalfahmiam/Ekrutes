package m0.h.a.b.f.b;

import android.os.Bundle;
import java.util.Objects;

public final class m7 implements Runnable {
    public final /* synthetic */ Bundle f;
    public final /* synthetic */ k7 g;
    public final /* synthetic */ k7 h;
    public final /* synthetic */ long i;
    public final /* synthetic */ j7 j;

    public m7(j7 j7Var, Bundle bundle, k7 k7Var, k7 k7Var2, long j2) {
        this.j = j7Var;
        this.f = bundle;
        this.g = k7Var;
        this.h = k7Var2;
        this.i = j2;
    }

    public final void run() {
        j7 j7Var = this.j;
        Bundle bundle = this.f;
        k7 k7Var = this.g;
        k7 k7Var2 = this.h;
        long j2 = this.i;
        Objects.requireNonNull(j7Var);
        if (bundle != null) {
            bundle.remove("screen_name");
            bundle.remove("screen_class");
        }
        j7Var.C(k7Var, k7Var2, j2, true, j7Var.e().y(null, "screen_view", bundle, null, true, true));
    }
}
