package p0.v;

import java.util.Iterator;
import p0.c0.h;

public final class i implements h<T> {
    public final /* synthetic */ Iterable a;

    public i(Iterable iterable) {
        this.a = iterable;
    }

    @Override // p0.c0.h
    public Iterator<T> iterator() {
        return this.a.iterator();
    }
}
