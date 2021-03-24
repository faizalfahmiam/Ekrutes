package org.koin.androidx.scope;

import a1.a.c.a;
import a1.a.c.f;
import a1.a.c.g.b;
import a1.a.c.g.c;
import java.util.Objects;
import s0.o.e;
import s0.o.i;
import s0.o.q;

public final class ScopeObserver implements i, f {
    @Override // a1.a.c.f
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
