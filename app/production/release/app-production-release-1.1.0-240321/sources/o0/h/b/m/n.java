package o0.h.b.m;

import android.os.Bundle;

public final class n extends q<Void> {
    public n(int i, Bundle bundle) {
        super(i, 2, bundle);
    }

    @Override // o0.h.b.m.q
    public final void a(Bundle bundle) {
        if (bundle.getBoolean("ack", false)) {
            c(null);
        } else {
            b(new p(4, "Invalid response to one way request"));
        }
    }

    @Override // o0.h.b.m.q
    public final boolean d() {
        return true;
    }
}
