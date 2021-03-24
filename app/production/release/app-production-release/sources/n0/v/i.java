package n0.v;

import java.util.Iterator;
import n0.c0.h;

public final class i implements h<T> {
    public final /* synthetic */ Iterable a;

    public i(Iterable iterable) {
        this.a = iterable;
    }

    @Override // n0.c0.h
    public Iterator<T> iterator() {
        return this.a.iterator();
    }
}
