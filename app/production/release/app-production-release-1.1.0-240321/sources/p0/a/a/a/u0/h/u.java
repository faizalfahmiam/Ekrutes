package p0.a.a.a.u0.h;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

public class u<K extends Comparable<K>, V> extends AbstractMap<K, V> {
    public static final /* synthetic */ int k = 0;
    public final int f;
    public List<u<K, V>.b> g = Collections.emptyList();
    public Map<K, V> h = Collections.emptyMap();
    public boolean i;
    public volatile u<K, V>.d j;

    public static class a {
        public static final Iterator<Object> a = new C0182a();
        public static final Iterable<Object> b = new b();

        /* renamed from: p0.a.a.a.u0.h.u$a$a  reason: collision with other inner class name */
        public static class C0182a implements Iterator<Object> {
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        public static class b implements Iterable<Object> {
            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return a.a;
            }
        }
    }

    public class b implements Comparable<u<K, V>.b>, Map.Entry<K, V> {
        public final K f;
        public V g;

        public b(K k, V v) {
            this.f = k;
            this.g = v;
        }

        public b(u uVar, Map.Entry<K, V> entry) {
            V value = entry.getValue();
            u.this = uVar;
            this.f = entry.getKey();
            this.g = value;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.lang.Comparable
        public int compareTo(u<K, V>.b bVar) {
            return this.f.compareTo(bVar.f);
        }

        public boolean equals(Object obj) {
            boolean z;
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k = this.f;
            Object key = entry.getKey();
            if (k == null ? key == null : k.equals(key)) {
                V v = this.g;
                Object value = entry.getValue();
                if (v == null) {
                    z = value == null;
                } else {
                    z = v.equals(value);
                }
                if (z) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.g;
        }

        public int hashCode() {
            K k = this.f;
            int i = 0;
            int hashCode = k == null ? 0 : k.hashCode();
            V v = this.g;
            if (v != null) {
                i = v.hashCode();
            }
            return hashCode ^ i;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            u uVar = u.this;
            int i = u.k;
            uVar.b();
            V v2 = this.g;
            this.g = v;
            return v2;
        }

        public String toString() {
            String valueOf = String.valueOf(this.f);
            String valueOf2 = String.valueOf(this.g);
            StringBuilder sb = new StringBuilder(valueOf2.length() + valueOf.length() + 1);
            sb.append(valueOf);
            sb.append("=");
            sb.append(valueOf2);
            return sb.toString();
        }
    }

    public class c implements Iterator<Map.Entry<K, V>> {
        public int f = -1;
        public boolean g;
        public Iterator<Map.Entry<K, V>> h;

        public c(t tVar) {
        }

        /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: java.util.Iterator<java.util.Map$Entry<K, V>>, java.util.Iterator<java.util.Map$Entry<K extends java.lang.Comparable<K>, V>> */
        public final Iterator<Map.Entry<K, V>> b() {
            if (this.h == null) {
                this.h = u.this.h.entrySet().iterator();
            }
            return (Iterator<Map.Entry<K, V>>) this.h;
        }

        public boolean hasNext() {
            if (this.f + 1 < u.this.g.size() || b().hasNext()) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            this.g = true;
            int i2 = this.f + 1;
            this.f = i2;
            return i2 < u.this.g.size() ? u.this.g.get(this.f) : b().next();
        }

        public void remove() {
            if (this.g) {
                this.g = false;
                u uVar = u.this;
                int i2 = u.k;
                uVar.b();
                if (this.f < u.this.g.size()) {
                    u uVar2 = u.this;
                    int i3 = this.f;
                    this.f = i3 - 1;
                    uVar2.h(i3);
                    return;
                }
                b().remove();
                return;
            }
            throw new IllegalStateException("remove() was called before next()");
        }
    }

    public class d extends AbstractSet<Map.Entry<K, V>> {
        public d(t tVar) {
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: p0.a.a.a.u0.h.u */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (contains(entry)) {
                return false;
            }
            u.this.g((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        public void clear() {
            u.this.clear();
        }

        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = u.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj2 == value || (obj2 != null && obj2.equals(value));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return new c(null);
        }

        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            u.this.remove(entry.getKey());
            return true;
        }

        public int size() {
            return u.this.size();
        }
    }

    public u(int i2, t tVar) {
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

    public final void b() {
        if (this.i) {
            throw new UnsupportedOperationException();
        }
    }

    public Map.Entry<K, V> c(int i2) {
        return this.g.get(i2);
    }

    public void clear() {
        b();
        if (!this.g.isEmpty()) {
            this.g.clear();
        }
        if (!this.h.isEmpty()) {
            this.h.clear();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: p0.a.a.a.u0.h.u<K extends java.lang.Comparable<K>, V> */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.h.containsKey(comparable);
    }

    public int d() {
        return this.g.size();
    }

    public Iterable<Map.Entry<K, V>> e() {
        return this.h.isEmpty() ? (Iterable<Map.Entry<K, V>>) a.b : this.h.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.j == null) {
            this.j = new d(null);
        }
        return this.j;
    }

    public final SortedMap<K, V> f() {
        b();
        if (this.h.isEmpty() && !(this.h instanceof TreeMap)) {
            this.h = new TreeMap();
        }
        return (SortedMap) this.h;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, K] */
    public V g(K k2, V v) {
        b();
        int a2 = a(k2);
        if (a2 >= 0) {
            u<K, V>.b bVar = this.g.get(a2);
            u.this.b();
            V v2 = bVar.g;
            bVar.g = v;
            return v2;
        }
        b();
        if (this.g.isEmpty() && !(this.g instanceof ArrayList)) {
            this.g = new ArrayList(this.f);
        }
        int i2 = -(a2 + 1);
        if (i2 >= this.f) {
            return f().put(k2, v);
        }
        int size = this.g.size();
        int i3 = this.f;
        if (size == i3) {
            u<K, V>.b remove = this.g.remove(i3 - 1);
            f().put(remove.f, remove.g);
        }
        this.g.add(i2, new b(k2, v));
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: p0.a.a.a.u0.h.u<K extends java.lang.Comparable<K>, V> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a2 = a(comparable);
        if (a2 >= 0) {
            return this.g.get(a2).g;
        }
        return this.h.get(comparable);
    }

    public final V h(int i2) {
        b();
        V v = this.g.remove(i2).g;
        if (!this.h.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = f().entrySet().iterator();
            this.g.add(new b(this, it.next()));
            it.remove();
        }
        return v;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: p0.a.a.a.u0.h.u<K extends java.lang.Comparable<K>, V> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int a2 = a(comparable);
        if (a2 >= 0) {
            return (V) h(a2);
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
