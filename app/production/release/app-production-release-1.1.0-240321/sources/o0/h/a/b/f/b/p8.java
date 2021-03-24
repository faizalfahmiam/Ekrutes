package o0.h.a.b.f.b;

import android.content.Context;
import android.content.Intent;
import o0.h.a.b.f.b.t8;

public final class p8<T extends Context & t8> {
    public final T a;

    public p8(T t) {
        this.a = t;
    }

    public final boolean a(Intent intent) {
        if (intent == null) {
            b().f.a("onUnbind called with null intent");
            return true;
        }
        b().n.b("onUnbind called for intent. action", intent.getAction());
        return true;
    }

    public final w3 b() {
        return a5.a(this.a, null, null).j();
    }

    public final void c(Intent intent) {
        if (intent == null) {
            b().f.a("onRebind called with null intent");
            return;
        }
        b().n.b("onRebind called. action", intent.getAction());
    }
}
