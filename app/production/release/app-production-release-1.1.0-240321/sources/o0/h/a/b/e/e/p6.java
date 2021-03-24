package o0.h.a.b.e.e;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

public class p6 extends AbstractSet<Map.Entry<K, V>> {
    public final /* synthetic */ g6 f;

    public p6(g6 g6Var, i6 i6Var) {
        this.f = g6Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public /* synthetic */ boolean add(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        if (contains(entry)) {
            return false;
        }
        this.f.put((Comparable) entry.getKey(), entry.getValue());
        return true;
    }

    public void clear() {
        this.f.clear();
    }

    public boolean contains(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.f.get(entry.getKey());
        Object value = entry.getValue();
        if (obj2 != value) {
            return obj2 != null && obj2.equals(value);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set, java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        return new m6(this.f, null);
    }

    public boolean remove(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        if (!contains(entry)) {
            return false;
        }
        this.f.remove(entry.getKey());
        return true;
    }

    public int size() {
        return this.f.size();
    }
}
