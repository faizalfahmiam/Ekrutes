package o0.h.a.b.e.e;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

public class g6<K extends Comparable<K>, V> extends AbstractMap<K, V> {
    public static final /* synthetic */ int l = 0;
    public final int f;
    public List<n6> g = Collections.emptyList();
    public Map<K, V> h = Collections.emptyMap();
    public boolean i;
    public volatile p6 j;
    public Map<K, V> k = Collections.emptyMap();

    public g6(int i2, i6 i6Var) {
        this.f = i2;
    }

    public final int a(K k2) {
        int size = this.g.size() - 1;
        if (size >= 0) {
            int compareTo = k2.compareTo(this.g.get(size).f);
            if (compareTo > 0) {
                return -(size + 2);
            }
            if (compareTo == 0) {
                return size;
            }
        }
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) / 2;
            int compareTo2 = k2.compareTo(this.g.get(i3).f);
            if (compareTo2 < 0) {
                size = i3 - 1;
            } else if (compareTo2 <= 0) {
                return i3;
            } else {
                i2 = i3 + 1;
            }
        }
        return -(i2 + 1);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, K] */
    /* renamed from: b */
    public final V put(K k2, V v) {
        h();
        int a = a(k2);
        if (a >= 0) {
            n6 n6Var = this.g.get(a);
            n6Var.h.h();
            V v2 = n6Var.g;
            n6Var.g = v;
            return v2;
        }
        h();
        if (this.g.isEmpty() && !(this.g instanceof ArrayList)) {
            this.g = new ArrayList(this.f);
        }
        int i2 = -(a + 1);
        if (i2 >= this.f) {
            return i().put(k2, v);
        }
        int size = this.g.size();
        int i3 = this.f;
        if (size == i3) {
            n6 remove = this.g.remove(i3 - 1);
            i().put(remove.f, remove.g);
        }
        this.g.add(i2, new n6(this, k2, v));
        return null;
    }

    public void c() {
        if (!this.i) {
            this.h = this.h.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.h);
            this.k = this.k.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.k);
            this.i = true;
        }
    }

    public void clear() {
        h();
        if (!this.g.isEmpty()) {
            this.g.clear();
        }
        if (!this.h.isEmpty()) {
            this.h.clear();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: o0.h.a.b.e.e.g6<K extends java.lang.Comparable<K>, V> */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.h.containsKey(comparable);
    }

    public final Map.Entry<K, V> d(int i2) {
        return this.g.get(i2);
    }

    public final int e() {
        return this.g.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.j == null) {
            this.j = new p6(this, null);
        }
        return this.j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g6)) {
            return super.equals(obj);
        }
        g6 g6Var = (g6) obj;
        int size = size();
        if (size != g6Var.size()) {
            return false;
        }
        int e = e();
        if (e != g6Var.e()) {
            return entrySet().equals(g6Var.entrySet());
        }
        for (int i2 = 0; i2 < e; i2++) {
            if (!d(i2).equals(g6Var.d(i2))) {
                return false;
            }
        }
        if (e != size) {
            return this.h.equals(g6Var.h);
        }
        return true;
    }

    public final V f(int i2) {
        h();
        V v = this.g.remove(i2).g;
        if (!this.h.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = i().entrySet().iterator();
            this.g.add(new n6(this, it.next()));
            it.remove();
        }
        return v;
    }

    public final Iterable<Map.Entry<K, V>> g() {
        return this.h.isEmpty() ? (Iterable<Map.Entry<K, V>>) j6.b : this.h.entrySet();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: o0.h.a.b.e.e.g6<K extends java.lang.Comparable<K>, V> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a = a(comparable);
        if (a >= 0) {
            return this.g.get(a).g;
        }
        return this.h.get(comparable);
    }

    public final void h() {
        if (this.i) {
            throw new UnsupportedOperationException();
        }
    }

    public int hashCode() {
        int e = e();
        int i2 = 0;
        for (int i3 = 0; i3 < e; i3++) {
            i2 += this.g.get(i3).hashCode();
        }
        return this.h.size() > 0 ? i2 + this.h.hashCode() : i2;
    }

    public final SortedMap<K, V> i() {
        h();
        if (this.h.isEmpty() && !(this.h instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.h = treeMap;
            this.k = treeMap.descendingMap();
        }
        return (SortedMap) this.h;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: o0.h.a.b.e.e.g6<K extends java.lang.Comparable<K>, V> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        h();
        Comparable comparable = (Comparable) obj;
        int a = a(comparable);
        if (a >= 0) {
            return (V) f(a);
        }
        if (this.h.isEmpty()) {
            return null;
        }
        return this.h.remove(comparable);
    }

    public int size() {
        return this.h.size() + this.g.size();
    }
}
