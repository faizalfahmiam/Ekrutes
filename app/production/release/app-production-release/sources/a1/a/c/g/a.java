package a1.a.c.g;

import a1.a.c.e;
import a1.a.c.i.d;

public final class a implements b {
    public a1.a.c.a a;

    @Override // a1.a.c.g.b
    public void a(e eVar) {
        synchronized (this) {
            if (this.a == null) {
                this.a = eVar.a;
            } else {
                throw new d("A Koin Application has already been started");
            }
        }
    }

    @Override // a1.a.c.g.b
    public a1.a.c.a get() {
        a1.a.c.a aVar = this.a;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("KoinApplication has not been started".toString());
    }
}
