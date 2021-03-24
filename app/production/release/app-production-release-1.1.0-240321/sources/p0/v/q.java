package p0.v;

import java.util.Iterator;
import p0.z.c.i;
import p0.z.c.y.a;

public final class q<T> implements Iterator<o<? extends T>>, a {
    public int f;
    public final Iterator<T> g;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Iterator<? extends T> */
    /* JADX WARN: Multi-variable type inference failed */
    public q(Iterator<? extends T> it) {
        if (it != 0) {
            this.g = it;
        } else {
            i.f("iterator");
            throw null;
        }
    }

    public final boolean hasNext() {
        return this.g.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        int i = this.f;
        this.f = i + 1;
        if (i >= 0) {
            return new o(i, this.g.next());
        }
        f.T();
        throw null;
    }

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
