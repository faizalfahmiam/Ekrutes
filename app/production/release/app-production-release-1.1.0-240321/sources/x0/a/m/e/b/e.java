package x0.a.m.e.b;

import x0.a.d;
import x0.a.f;

public final class e<T> extends d<T> implements Object<T> {
    public final T f;

    public e(T t) {
        this.f = t;
    }

    @Override // x0.a.d
    public void c(f<? super T> fVar) {
        h hVar = new h(fVar, this.f);
        fVar.b(hVar);
        hVar.run();
    }

    public T call() {
        return this.f;
    }
}
