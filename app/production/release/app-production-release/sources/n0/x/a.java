package n0.x;

import n0.x.e;
import n0.z.b.p;
import n0.z.c.i;

public abstract class a implements e.a {
    private final e.b<?> key;

    public a(e.b<?> bVar) {
        if (bVar != null) {
            this.key = bVar;
        } else {
            i.f("key");
            throw null;
        }
    }

    @Override // n0.x.e
    public <R> R fold(R r, p<? super R, ? super e.a, ? extends R> pVar) {
        if (pVar != null) {
            return (R) e.a.C0193a.a(this, r, pVar);
        }
        i.f("operation");
        throw null;
    }

    @Override // n0.x.e, n0.x.e.a
    public <E extends e.a> E get(e.b<E> bVar) {
        if (bVar != null) {
            return (E) e.a.C0193a.b(this, bVar);
        }
        i.f("key");
        throw null;
    }

    @Override // n0.x.e.a
    public e.b<?> getKey() {
        return this.key;
    }

    @Override // n0.x.e
    public e minusKey(e.b<?> bVar) {
        if (bVar != null) {
            return e.a.C0193a.c(this, bVar);
        }
        i.f("key");
        throw null;
    }

    public e plus(e eVar) {
        if (eVar != null) {
            return e.a.C0193a.d(this, eVar);
        }
        i.f("context");
        throw null;
    }
}
