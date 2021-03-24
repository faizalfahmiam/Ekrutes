package m0.h.b.h.e.k;

import android.util.Log;
import java.util.Objects;
import m0.h.a.b.h.a;
import m0.h.a.b.h.h;
import m0.h.b.h.e.b;

public final /* synthetic */ class v0 implements a {
    public final x0 a;

    public v0(x0 x0Var) {
        this.a = x0Var;
    }

    @Override // m0.h.a.b.h.a
    public Object a(h hVar) {
        boolean z;
        x0 x0Var = this.a;
        Objects.requireNonNull(x0Var);
        b bVar = b.a;
        if (hVar.m()) {
            k0 k0Var = (k0) hVar.i();
            StringBuilder s = m0.b.a.a.a.s("Crashlytics report successfully enqueued to DataTransport: ");
            s.append(k0Var.b());
            bVar.b(s.toString());
            x0Var.b.c(k0Var.b());
            z = true;
        } else {
            Exception h = hVar.h();
            if (bVar.a(3)) {
                Log.d("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", h);
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
