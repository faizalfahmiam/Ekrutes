package n0.v;

import java.util.Iterator;
import n0.z.c.y.a;

public final class p<T> implements Iterable<o<? extends T>>, a {
    public final n0.z.b.a<Iterator<T>> f;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: n0.z.b.a<? extends java.util.Iterator<? extends T>> */
    /* JADX WARN: Multi-variable type inference failed */
    public p(n0.z.b.a<? extends Iterator<? extends T>> aVar) {
        this.f = aVar;
    }

    @Override // java.lang.Iterable
    public Iterator<o<T>> iterator() {
        return new q(this.f.invoke());
    }
}
