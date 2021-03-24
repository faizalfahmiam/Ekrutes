package o0.d.a.r;

import u0.e.a;
import u0.e.h;

public final class b<K, V> extends a<K, V> {
    public int n;

    @Override // u0.e.h
    public void clear() {
        this.n = 0;
        super.clear();
    }

    @Override // u0.e.h
    public int hashCode() {
        if (this.n == 0) {
            this.n = super.hashCode();
        }
        return this.n;
    }

    @Override // u0.e.h
    public void i(h<? extends K, ? extends V> hVar) {
        this.n = 0;
        super.i(hVar);
    }

    @Override // u0.e.h
    public V k(int i) {
        this.n = 0;
        return (V) super.k(i);
    }

    @Override // u0.e.h
    public V l(int i, V v) {
        this.n = 0;
        int i2 = (i << 1) + 1;
        Object[] objArr = this.g;
        V v2 = (V) objArr[i2];
        objArr[i2] = v;
        return v2;
    }

    @Override // java.util.Map, u0.e.h
    public V put(K k, V v) {
        this.n = 0;
        return (V) super.put(k, v);
    }
}
