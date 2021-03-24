package m0.h.c.a0;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

public final class s<K, V> extends AbstractMap<K, V> implements Serializable {
    public static final Comparator<Comparable> m = new a();
    public Comparator<? super K> f;
    public e<K, V> g;
    public int h = 0;
    public int i = 0;
    public final e<K, V> j = new e<>();
    public s<K, V>.b k;
    public s<K, V>.c l;

    public class a implements Comparator<Comparable> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    public class b extends AbstractSet<Map.Entry<K, V>> {

        public class a extends s<K, V>.d {
            public a(b bVar) {
                super();
            }

            @Override // java.util.Iterator
            public Object next() {
                return b();
            }
        }

        public b() {
        }

        public void clear() {
            s.this.clear();
        }

        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && s.this.b((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a(this);
        }

        public boolean remove(Object obj) {
            e<K, V> b;
            if (!(obj instanceof Map.Entry) || (b = s.this.b((Map.Entry) obj)) == null) {
                return false;
            }
            s.this.e(b, true);
            return true;
        }

        public int size() {
            return s.this.h;
        }
    }

    public final class c extends AbstractSet<K> {

        public class a extends s<K, V>.d {
            public a(c cVar) {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return b().k;
            }
        }

        public c() {
        }

        public void clear() {
            s.this.clear();
        }

        public boolean contains(Object obj) {
            return s.this.c(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set, java.lang.Iterable
        public Iterator<K> iterator() {
            return new a(this);
        }

        public boolean remove(Object obj) {
            s sVar = s.this;
            e<K, V> c = sVar.c(obj);
            if (c != null) {
                sVar.e(c, true);
            }
            return c != null;
        }

        public int size() {
            return s.this.h;
        }
    }

    public abstract class d<T> implements Iterator<T> {
        public e<K, V> f;
        public e<K, V> g = null;
        public int h;

        public d() {
            this.f = s.this.j.i;
            this.h = s.this.i;
        }

        public final e<K, V> b() {
            e<K, V> eVar = this.f;
            s sVar = s.this;
            if (eVar == sVar.j) {
                throw new NoSuchElementException();
            } else if (sVar.i == this.h) {
                this.f = eVar.i;
                this.g = eVar;
                return eVar;
            } else {
                throw new ConcurrentModificationException();
            }
        }

        public final boolean hasNext() {
            return this.f != s.this.j;
        }

        public final void remove() {
            e<K, V> eVar = this.g;
            if (eVar != null) {
                s.this.e(eVar, true);
                this.g = null;
                this.h = s.this.i;
                return;
            }
            throw new IllegalStateException();
        }
    }

    public static final class e<K, V> implements Map.Entry<K, V> {
        public e<K, V> f;
        public e<K, V> g;
        public e<K, V> h;
        public e<K, V> i;
        public e<K, V> j;
        public final K k;
        public V l;
        public int m;

        public e() {
            this.k = null;
            this.j = this;
            this.i = this;
        }

        public e(e<K, V> eVar, K k2, e<K, V> eVar2, e<K, V> eVar3) {
            this.f = eVar;
            this.k = k2;
            this.m = 1;
            this.i = eVar2;
            this.j = eVar3;
            eVar3.i = this;
            eVar2.j = this;
        }

        /* JADX WARNING: Removed duplicated region for block: B:13:0x002d A[ORIG_RETURN, RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean equals(java.lang.Object r4) {
            /*
                r3 = this;
                boolean r0 = r4 instanceof java.util.Map.Entry
                r1 = 0
                if (r0 == 0) goto L_0x002e
                java.util.Map$Entry r4 = (java.util.Map.Entry) r4
                K r0 = r3.k
                if (r0 != 0) goto L_0x0012
                java.lang.Object r0 = r4.getKey()
                if (r0 != 0) goto L_0x002e
                goto L_0x001c
            L_0x0012:
                java.lang.Object r2 = r4.getKey()
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L_0x002e
            L_0x001c:
                V r0 = r3.l
                java.lang.Object r4 = r4.getValue()
                if (r0 != 0) goto L_0x0027
                if (r4 != 0) goto L_0x002e
                goto L_0x002d
            L_0x0027:
                boolean r4 = r0.equals(r4)
                if (r4 == 0) goto L_0x002e
            L_0x002d:
                r1 = 1
            L_0x002e:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: m0.h.c.a0.s.e.equals(java.lang.Object):boolean");
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.k;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.l;
        }

        public int hashCode() {
            K k2 = this.k;
            int i2 = 0;
            int hashCode = k2 == null ? 0 : k2.hashCode();
            V v = this.l;
            if (v != null) {
                i2 = v.hashCode();
            }
            return hashCode ^ i2;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.l;
            this.l = v;
            return v2;
        }

        public String toString() {
            return ((Object) this.k) + "=" + ((Object) this.l);
        }
    }

    public s() {
        Comparator<Comparable> comparator = m;
        this.f = comparator;
    }

    public e<K, V> a(K k2, boolean z) {
        int i2;
        e<K, V> eVar;
        Comparator<Comparable> comparator = m;
        Comparator<? super K> comparator2 = this.f;
        e<K, V> eVar2 = this.g;
        if (eVar2 != null) {
            K k3 = comparator2 == comparator ? k2 : null;
            while (true) {
                K k4 = eVar2.k;
                i2 = k3 != null ? k3.compareTo(k4) : comparator2.compare(k2, k4);
                if (i2 == 0) {
                    return eVar2;
                }
                e<K, V> eVar3 = i2 < 0 ? eVar2.g : eVar2.h;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            i2 = 0;
        }
        if (!z) {
            return null;
        }
        e<K, V> eVar4 = this.j;
        if (eVar2 != null) {
            eVar = new e<>(eVar2, k2, eVar4, eVar4.j);
            if (i2 < 0) {
                eVar2.g = eVar;
            } else {
                eVar2.h = eVar;
            }
            d(eVar2, true);
        } else if (comparator2 != comparator || (k2 instanceof Comparable)) {
            eVar = new e<>(eVar2, k2, eVar4, eVar4.j);
            this.g = eVar;
        } else {
            throw new ClassCastException(k2.getClass().getName() + " is not Comparable");
        }
        this.h++;
        this.i++;
        return eVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0020, code lost:
        if ((r3 == r5 || (r3 != null && r3.equals(r5))) != false) goto L_0x0024;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public m0.h.c.a0.s.e<K, V> b(java.util.Map.Entry<?, ?> r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r5.getKey()
            m0.h.c.a0.s$e r0 = r4.c(r0)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0023
            V r3 = r0.l
            java.lang.Object r5 = r5.getValue()
            if (r3 == r5) goto L_0x001f
            if (r3 == 0) goto L_0x001d
            boolean r5 = r3.equals(r5)
            if (r5 == 0) goto L_0x001d
            goto L_0x001f
        L_0x001d:
            r5 = 0
            goto L_0x0020
        L_0x001f:
            r5 = 1
        L_0x0020:
            if (r5 == 0) goto L_0x0023
            goto L_0x0024
        L_0x0023:
            r1 = 0
        L_0x0024:
            if (r1 == 0) goto L_0x0027
            goto L_0x0028
        L_0x0027:
            r0 = 0
        L_0x0028:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.c.a0.s.b(java.util.Map$Entry):m0.h.c.a0.s$e");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public e<K, V> c(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return a(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public void clear() {
        this.g = null;
        this.h = 0;
        this.i++;
        e<K, V> eVar = this.j;
        eVar.j = eVar;
        eVar.i = eVar;
    }

    public boolean containsKey(Object obj) {
        return c(obj) != null;
    }

    public final void d(e<K, V> eVar, boolean z) {
        while (eVar != null) {
            e<K, V> eVar2 = eVar.g;
            e<K, V> eVar3 = eVar.h;
            int i2 = 0;
            int i3 = eVar2 != null ? eVar2.m : 0;
            int i4 = eVar3 != null ? eVar3.m : 0;
            int i5 = i3 - i4;
            if (i5 == -2) {
                e<K, V> eVar4 = eVar3.g;
                e<K, V> eVar5 = eVar3.h;
                int i6 = eVar5 != null ? eVar5.m : 0;
                if (eVar4 != null) {
                    i2 = eVar4.m;
                }
                int i7 = i2 - i6;
                if (i7 != -1 && (i7 != 0 || z)) {
                    h(eVar3);
                }
                g(eVar);
                if (z) {
                    return;
                }
            } else if (i5 == 2) {
                e<K, V> eVar6 = eVar2.g;
                e<K, V> eVar7 = eVar2.h;
                int i8 = eVar7 != null ? eVar7.m : 0;
                if (eVar6 != null) {
                    i2 = eVar6.m;
                }
                int i9 = i2 - i8;
                if (i9 != 1 && (i9 != 0 || z)) {
                    g(eVar2);
                }
                h(eVar);
                if (z) {
                    return;
                }
            } else if (i5 == 0) {
                eVar.m = i3 + 1;
                if (z) {
                    return;
                }
            } else {
                eVar.m = Math.max(i3, i4) + 1;
                if (!z) {
                    return;
                }
            }
            eVar = eVar.f;
        }
    }

    public void e(e<K, V> eVar, boolean z) {
        e<K, V> eVar2;
        int i2;
        if (z) {
            e<K, V> eVar3 = eVar.j;
            eVar3.i = eVar.i;
            eVar.i.j = eVar3;
        }
        e<K, V> eVar4 = eVar.g;
        e<K, V> eVar5 = eVar.h;
        e<K, V> eVar6 = eVar.f;
        int i3 = 0;
        if (eVar4 == null || eVar5 == null) {
            if (eVar4 != null) {
                f(eVar, eVar4);
                eVar.g = null;
            } else if (eVar5 != null) {
                f(eVar, eVar5);
                eVar.h = null;
            } else {
                f(eVar, null);
            }
            d(eVar6, false);
            this.h--;
            this.i++;
            return;
        }
        if (eVar4.m > eVar5.m) {
            do {
                eVar2 = eVar4;
                eVar4 = eVar4.h;
            } while (eVar4 != null);
        } else {
            do {
                eVar5 = eVar5.g;
            } while (eVar5 != null);
            eVar2 = eVar5;
        }
        e(eVar2, false);
        e<K, V> eVar7 = eVar.g;
        if (eVar7 != null) {
            i2 = eVar7.m;
            eVar2.g = eVar7;
            eVar7.f = eVar2;
            eVar.g = null;
        } else {
            i2 = 0;
        }
        e<K, V> eVar8 = eVar.h;
        if (eVar8 != null) {
            i3 = eVar8.m;
            eVar2.h = eVar8;
            eVar8.f = eVar2;
            eVar.h = null;
        }
        eVar2.m = Math.max(i2, i3) + 1;
        f(eVar, eVar2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        s<K, V>.b bVar = this.k;
        if (bVar != null) {
            return bVar;
        }
        s<K, V>.b bVar2 = new b();
        this.k = bVar2;
        return bVar2;
    }

    public final void f(e<K, V> eVar, e<K, V> eVar2) {
        e<K, V> eVar3 = eVar.f;
        eVar.f = null;
        if (eVar2 != null) {
            eVar2.f = eVar3;
        }
        if (eVar3 == null) {
            this.g = eVar2;
        } else if (eVar3.g == eVar) {
            eVar3.g = eVar2;
        } else {
            eVar3.h = eVar2;
        }
    }

    public final void g(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.g;
        e<K, V> eVar3 = eVar.h;
        e<K, V> eVar4 = eVar3.g;
        e<K, V> eVar5 = eVar3.h;
        eVar.h = eVar4;
        if (eVar4 != null) {
            eVar4.f = eVar;
        }
        f(eVar, eVar3);
        eVar3.g = eVar;
        eVar.f = eVar3;
        int i2 = 0;
        int max = Math.max(eVar2 != null ? eVar2.m : 0, eVar4 != null ? eVar4.m : 0) + 1;
        eVar.m = max;
        if (eVar5 != null) {
            i2 = eVar5.m;
        }
        eVar3.m = Math.max(max, i2) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        e<K, V> c2 = c(obj);
        if (c2 != null) {
            return c2.l;
        }
        return null;
    }

    public final void h(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.g;
        e<K, V> eVar3 = eVar.h;
        e<K, V> eVar4 = eVar2.g;
        e<K, V> eVar5 = eVar2.h;
        eVar.g = eVar5;
        if (eVar5 != null) {
            eVar5.f = eVar;
        }
        f(eVar, eVar2);
        eVar2.h = eVar;
        eVar.f = eVar2;
        int i2 = 0;
        int max = Math.max(eVar3 != null ? eVar3.m : 0, eVar5 != null ? eVar5.m : 0) + 1;
        eVar.m = max;
        if (eVar4 != null) {
            i2 = eVar4.m;
        }
        eVar2.m = Math.max(max, i2) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        s<K, V>.c cVar = this.l;
        if (cVar != null) {
            return cVar;
        }
        s<K, V>.c cVar2 = new c();
        this.l = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k2, V v) {
        Objects.requireNonNull(k2, "key == null");
        e<K, V> a2 = a(k2, true);
        V v2 = a2.l;
        a2.l = v;
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        e<K, V> c2 = c(obj);
        if (c2 != null) {
            e(c2, true);
        }
        if (c2 != null) {
            return c2.l;
        }
        return null;
    }

    public int size() {
        return this.h;
    }
}
