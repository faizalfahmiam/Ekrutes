package org.koin.androidx.scope;

import c1.a.c.a;
import c1.a.c.f;
import c1.a.c.g.b;
import c1.a.c.g.c;
import java.util.Objects;
import u0.o.e;
import u0.o.i;
import u0.o.q;

public final class ScopeObserver implements i, f {
    @Override // c1.a.c.f
    public a g() {
        b bVar = c.a;
        if (bVar != null) {
            return bVar.get();
        }
        throw new IllegalStateException("No Koin Context configured. Please use startKoin or koinApplication DSL. ".toString());
    }

    @q(e.a.ON_DESTROY)
    public final void onDestroy() {
        Objects.requireNonNull(e.a.ON_DESTROY);
    }

    @q(e.a.ON_STOP)
    public final void onStop() {
        Objects.requireNonNull(e.a.ON_STOP);
    }
}
