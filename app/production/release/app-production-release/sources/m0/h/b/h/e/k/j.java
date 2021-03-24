package m0.h.b.h.e.k;

import java.util.concurrent.Callable;
import m0.h.a.b.h.a;
import m0.h.a.b.h.h;

public class j implements a<Void, T> {
    public final /* synthetic */ Callable a;

    public j(h hVar, Callable callable) {
        this.a = callable;
    }

    @Override // m0.h.a.b.h.a
    public T a(h<Void> hVar) {
        return (T) this.a.call();
    }
}
