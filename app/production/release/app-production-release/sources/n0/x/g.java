package n0.x;

import java.io.Serializable;
import n0.x.e;
import n0.z.b.p;
import n0.z.c.i;

public final class g implements e, Serializable {
    public static final g f = new g();

    @Override // n0.x.e
    public <R> R fold(R r, p<? super R, ? super e.a, ? extends R> pVar) {
        return r;
    }

    @Override // n0.x.e
    public <E extends e.a> E get(e.b<E> bVar) {
        if (bVar != null) {
            return null;
        }
        i.f("key");
        throw null;
    }

    public int hashCode() {
        return 0;
    }

    @Override // n0.x.e
    public e minusKey(e.b<?> bVar) {
        if (bVar != null) {
            return this;
        }
        i.f("key");
        throw null;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }
}
