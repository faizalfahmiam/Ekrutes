package n0.a.a.a.v0;

import java.util.NoSuchElementException;
import java.util.Objects;
import m0.b.a.a.a;

public final class b<K, V> {
    public static final b<Object, Object> c = new b<>(d.b, 0);
    public final d<a<e<K, V>>> a;
    public final int b;

    static {
        d<Object> dVar = d.b;
    }

    public b(d<a<e<K, V>>> dVar, int i) {
        this.a = dVar;
        this.b = i;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: n0.a.a.a.v0.c<V> */
    /* JADX WARN: Multi-variable type inference failed */
    public b<K, V> a(K k, V v) {
        V a2 = this.a.a.a((long) k.hashCode());
        if (a2 == null) {
            a2 = a.i;
        }
        int i = a2.h;
        int i2 = 0;
        a aVar = a2;
        while (true) {
            if (aVar == null || aVar.h <= 0) {
                i2 = -1;
            } else if (aVar.f.f.equals(k)) {
                break;
            } else {
                aVar = aVar.g;
                i2++;
            }
        }
        i2 = -1;
        if (i2 != -1) {
            if (i2 < 0 || i2 > a2.h) {
                throw new IndexOutOfBoundsException();
            }
            try {
                a2 = a2.f(a2.g(i2).f);
            } catch (NoSuchElementException unused) {
                throw new IndexOutOfBoundsException(a.c("Index: ", i2));
            }
        }
        e eVar = new e(k, v);
        Objects.requireNonNull(a2);
        a aVar2 = new a(eVar, a2);
        d<a<e<K, V>>> dVar = this.a;
        c<V> b2 = dVar.a.b((long) k.hashCode(), aVar2);
        if (b2 != dVar.a) {
            dVar = new d<>(b2);
        }
        return new b<>(dVar, (this.b - i) + aVar2.h);
    }
}
