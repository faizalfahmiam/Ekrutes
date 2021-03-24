package u0.c.a.b;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

public class b<K, V> implements Iterable<Map.Entry<K, V>> {
    public c<K, V> f;
    public c<K, V> g;
    public WeakHashMap<f<K, V>, Boolean> h = new WeakHashMap<>();
    public int i = 0;

    public static class a<K, V> extends e<K, V> {
        public a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // u0.c.a.b.b.e
        public c<K, V> c(c<K, V> cVar) {
            return cVar.i;
        }

        @Override // u0.c.a.b.b.e
        public c<K, V> d(c<K, V> cVar) {
            return cVar.h;
        }
    }

    /* renamed from: u0.c.a.b.b$b  reason: collision with other inner class name */
    public static class C0222b<K, V> extends e<K, V> {
        public C0222b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // u0.c.a.b.b.e
        public c<K, V> c(c<K, V> cVar) {
            return cVar.h;
        }

        @Override // u0.c.a.b.b.e
        public c<K, V> d(c<K, V> cVar) {
            return cVar.i;
        }
    }

    public static class c<K, V> implements Map.Entry<K, V> {
        public final K f;
        public final V g;
        public c<K, V> h;
        public c<K, V> i;

        public c(K k, V v) {
            this.f = k;
            this.g = v;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f.equals(cVar.f) && this.g.equals(cVar.g);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.g;
        }

        public int hashCode() {
            return this.f.hashCode() ^ this.g.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return ((Object) this.f) + "=" + ((Object) this.g);
        }
    }

    public class d implements Iterator<Map.Entry<K, V>>, f<K, V> {
        public c<K, V> f;
        public boolean g = true;

        public d() {
        }

        @Override // u0.c.a.b.b.f
        public void b(c<K, V> cVar) {
            c<K, V> cVar2 = this.f;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.i;
                this.f = cVar3;
                this.g = cVar3 == null;
            }
        }

        public boolean hasNext() {
            if (this.g) {
                return b.this.f != null;
            }
            c<K, V> cVar = this.f;
            return (cVar == null || cVar.h == null) ? false : true;
        }

        @Override // java.util.Iterator
        public Object next() {
            c<K, V> cVar;
            if (this.g) {
                this.g = false;
                cVar = b.this.f;
            } else {
                c<K, V> cVar2 = this.f;
                cVar = cVar2 != null ? cVar2.h : null;
            }
            this.f = cVar;
            return cVar;
        }
    }

    public static abstract class e<K, V> implements Iterator<Map.Entry<K, V>>, f<K, V> {
        public c<K, V> f;
        public c<K, V> g;

        public e(c<K, V> cVar, c<K, V> cVar2) {
            this.f = cVar2;
            this.g = cVar;
        }

        @Override // u0.c.a.b.b.f
        public void b(c<K, V> cVar) {
            c<K, V> cVar2 = null;
            if (this.f == cVar && cVar == this.g) {
                this.g = null;
                this.f = null;
            }
            c<K, V> cVar3 = this.f;
            if (cVar3 == cVar) {
                this.f = c(cVar3);
            }
            c<K, V> cVar4 = this.g;
            if (cVar4 == cVar) {
                c<K, V> cVar5 = this.f;
                if (!(cVar4 == cVar5 || cVar5 == null)) {
                    cVar2 = d(cVar4);
                }
                this.g = cVar2;
            }
        }

        public abstract c<K, V> c(c<K, V> cVar);

        public abstract c<K, V> d(c<K, V> cVar);

        public boolean hasNext() {
            return this.g != null;
        }

        @Override // java.util.Iterator
        public Object next() {
            c<K, V> cVar = this.g;
            c<K, V> cVar2 = this.f;
            this.g = (cVar == cVar2 || cVar2 == null) ? null : d(cVar);
            return cVar;
        }
    }

    public interface f<K, V> {
        void b(c<K, V> cVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0048, code lost:
        if (r3.hasNext() != false) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0050, code lost:
        if (((u0.c.a.b.b.e) r7).hasNext() != false) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0053, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r7 instanceof u0.c.a.b.b
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            u0.c.a.b.b r7 = (u0.c.a.b.b) r7
            int r1 = r6.i
            int r3 = r7.i
            if (r1 == r3) goto L_0x0013
            return r2
        L_0x0013:
            java.util.Iterator r1 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
        L_0x001b:
            r3 = r1
            u0.c.a.b.b$e r3 = (u0.c.a.b.b.e) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0044
            r4 = r7
            u0.c.a.b.b$e r4 = (u0.c.a.b.b.e) r4
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0044
            java.lang.Object r3 = r3.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r4.next()
            if (r3 != 0) goto L_0x003b
            if (r4 != 0) goto L_0x0043
        L_0x003b:
            if (r3 == 0) goto L_0x001b
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x001b
        L_0x0043:
            return r2
        L_0x0044:
            boolean r1 = r3.hasNext()
            if (r1 != 0) goto L_0x0053
            u0.c.a.b.b$e r7 = (u0.c.a.b.b.e) r7
            boolean r7 = r7.hasNext()
            if (r7 != 0) goto L_0x0053
            goto L_0x0054
        L_0x0053:
            r0 = 0
        L_0x0054:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.c.a.b.b.equals(java.lang.Object):boolean");
    }

    public c<K, V> f(K k) {
        c<K, V> cVar = this.f;
        while (cVar != null && !cVar.f.equals(k)) {
            cVar = cVar.h;
        }
        return cVar;
    }

    public b<K, V>.d g() {
        b<K, V>.d dVar = new d();
        this.h.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public c<K, V> h(K k, V v) {
        c<K, V> cVar = new c<>(k, v);
        this.i++;
        c<K, V> cVar2 = this.g;
        if (cVar2 == null) {
            this.f = cVar;
        } else {
            cVar2.h = cVar;
            cVar.i = cVar2;
        }
        this.g = cVar;
        return cVar;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int i2 = 0;
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                return i2;
            }
            i2 += ((Map.Entry) eVar.next()).hashCode();
        }
    }

    public V i(K k, V v) {
        c<K, V> f2 = f(k);
        if (f2 != null) {
            return f2.g;
        }
        h(k, v);
        return null;
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f, this.g);
        this.h.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public V j(K k) {
        c<K, V> f2 = f(k);
        if (f2 == null) {
            return null;
        }
        this.i--;
        if (!this.h.isEmpty()) {
            for (f<K, V> fVar : this.h.keySet()) {
                fVar.b(f2);
            }
        }
        c<K, V> cVar = f2.i;
        c<K, V> cVar2 = f2.h;
        if (cVar != null) {
            cVar.h = cVar2;
        } else {
            this.f = cVar2;
        }
        c<K, V> cVar3 = f2.h;
        if (cVar3 != null) {
            cVar3.i = cVar;
        } else {
            this.g = cVar;
        }
        f2.h = null;
        f2.i = null;
        return f2.g;
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (true) {
            e eVar = (e) it;
            if (eVar.hasNext()) {
                s.append(((Map.Entry) eVar.next()).toString());
                if (eVar.hasNext()) {
                    s.append(", ");
                }
            } else {
                s.append("]");
                return s.toString();
            }
        }
    }
}
