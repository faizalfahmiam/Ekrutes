package m0.h.a.b.e.e;

import java.util.Iterator;

public final class w6 implements Iterator<String> {
    public Iterator<String> f;
    public final /* synthetic */ u6 g;

    public w6(u6 u6Var) {
        this.g = u6Var;
        this.f = u6Var.f.iterator();
    }

    public final boolean hasNext() {
        return this.f.hasNext();
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.f.next();
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
