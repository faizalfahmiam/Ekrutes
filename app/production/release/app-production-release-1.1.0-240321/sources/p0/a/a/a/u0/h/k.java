package p0.a.a.a.u0.h;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

public class k extends l {

    public static class b<K> implements Map.Entry<K, Object> {
        public Map.Entry<K, k> f;

        public b(Map.Entry entry, a aVar) {
            this.f = entry;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            k value = this.f.getValue();
            if (value == null) {
                return null;
            }
            return value.a();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof p) {
                k value = this.f.getValue();
                p pVar = value.b;
                value.b = (p) obj;
                value.a = true;
                return pVar;
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }
    }

    public static class c<K> implements Iterator<Map.Entry<K, Object>> {
        public Iterator<Map.Entry<K, Object>> f;

        public c(Iterator<Map.Entry<K, Object>> it) {
            this.f = it;
        }

        public boolean hasNext() {
            return this.f.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            Map.Entry<K, Object> next = this.f.next();
            return next.getValue() instanceof k ? new b(next, null) : next;
        }

        public void remove() {
            this.f.remove();
        }
    }

    public p a() {
        if (this.b == null) {
            synchronized (this) {
                if (this.b == null) {
                    try {
                        this.b = null;
                    } catch (IOException unused) {
                    }
                }
            }
        }
        return this.b;
    }

    public boolean equals(Object obj) {
        return a().equals(obj);
    }

    public int hashCode() {
        return a().hashCode();
    }

    public String toString() {
        return a().toString();
    }
}
