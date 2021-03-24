package o0.h.a.b.e.e;

import java.util.Iterator;
import java.util.Map;

public final class u4<K> implements Iterator<Map.Entry<K, Object>> {
    public Iterator<Map.Entry<K, Object>> f;

    public u4(Iterator<Map.Entry<K, Object>> it) {
        this.f = it;
    }

    public final boolean hasNext() {
        return this.f.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Map.Entry<K, Object> next = this.f.next();
        return next.getValue() instanceof t4 ? new v4(next, null) : next;
    }

    public final void remove() {
        this.f.remove();
    }
}
