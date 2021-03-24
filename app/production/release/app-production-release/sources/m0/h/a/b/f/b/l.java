package m0.h.a.b.f.b;

import java.util.Iterator;

public final class l implements Iterator<String> {
    public Iterator<String> f;
    public final /* synthetic */ m g;

    public l(m mVar) {
        this.g = mVar;
        this.f = mVar.f.keySet().iterator();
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
        throw new UnsupportedOperationException("Remove not supported");
    }
}
