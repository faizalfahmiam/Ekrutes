package u0.c.a.b;

import java.util.HashMap;
import u0.c.a.b.b;

public class a<K, V> extends b<K, V> {
    public HashMap<K, b.c<K, V>> j = new HashMap<>();

    public boolean contains(K k) {
        return this.j.containsKey(k);
    }

    @Override // u0.c.a.b.b
    public b.c<K, V> f(K k) {
        return this.j.get(k);
    }

    @Override // u0.c.a.b.b
    public V i(K k, V v) {
        b.c<K, V> cVar = this.j.get(k);
        if (cVar != null) {
            return cVar.g;
        }
        this.j.put(k, h(k, v));
        return null;
    }

    @Override // u0.c.a.b.b
    public V j(K k) {
        V v = (V) super.j(k);
        this.j.remove(k);
        return v;
    }
}
