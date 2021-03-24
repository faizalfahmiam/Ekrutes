package s0.e;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import s0.e.g;

public class a<K, V> extends h<K, V> implements Map<K, V> {
    public g<K, V> m;

    /* renamed from: s0.e.a$a  reason: collision with other inner class name */
    public class C0209a extends g<K, V> {
        public C0209a() {
        }

        @Override // s0.e.g
        public void a() {
            a.this.clear();
        }

        @Override // s0.e.g
        public Object b(int i, int i2) {
            return a.this.g[(i << 1) + i2];
        }

        @Override // s0.e.g
        public Map<K, V> c() {
            return a.this;
        }

        @Override // s0.e.g
        public int d() {
            return a.this.h;
        }

        @Override // s0.e.g
        public int e(Object obj) {
            return a.this.e(obj);
        }

        @Override // s0.e.g
        public int f(Object obj) {
            return a.this.g(obj);
        }

        @Override // s0.e.g
        public void g(K k, V v) {
            a.this.put(k, v);
        }

        @Override // s0.e.g
        public void h(int i) {
            a.this.k(i);
        }

        @Override // s0.e.g
        public V i(int i, V v) {
            return (V) a.this.l(i, v);
        }
    }

    public a() {
    }

    public a(int i) {
        super(i);
    }

    public a(h hVar) {
        if (hVar != null) {
            i(hVar);
        }
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        g<K, V> n = n();
        if (n.a == null) {
            n.a = new g.b();
        }
        return n.a;
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        g<K, V> n = n();
        if (n.b == null) {
            n.b = new g.c();
        }
        return n.b;
    }

    public final g<K, V> n() {
        if (this.m == null) {
            this.m = new C0209a();
        }
        return this.m;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: s0.e.a<K, V> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        b(map.size() + this.h);
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        g<K, V> n = n();
        if (n.c == null) {
            n.c = new g.e();
        }
        return n.c;
    }
}
