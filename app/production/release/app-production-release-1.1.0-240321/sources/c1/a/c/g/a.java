package c1.a.c.g;

import c1.a.c.e;
import c1.a.c.i.d;

public final class a implements b {
    public c1.a.c.a a;

    @Override // c1.a.c.g.b
    public void a(e eVar) {
        synchronized (this) {
            if (this.a == null) {
                this.a = eVar.a;
            } else {
                throw new d("A Koin Application has already been started");
            }
        }
    }

    @Override // c1.a.c.g.b
    public c1.a.c.a get() {
        c1.a.c.a aVar = this.a;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("KoinApplication has not been started".toString());
    }
}
