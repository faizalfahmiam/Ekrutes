package m0.h.c;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class k extends n implements Iterable<n> {
    public final List<n> f = new ArrayList();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof k) && ((k) obj).f.equals(this.f));
    }

    public int hashCode() {
        return this.f.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<n> iterator() {
        return this.f.iterator();
    }
}
