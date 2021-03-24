package s0.e;

import java.util.Map;

public class b extends g<E, E> {
    public final /* synthetic */ c d;

    public b(c cVar) {
        this.d = cVar;
    }

    @Override // s0.e.g
    public void a() {
        this.d.clear();
    }

    @Override // s0.e.g
    public Object b(int i, int i2) {
        return this.d.g[i];
    }

    @Override // s0.e.g
    public Map<E, E> c() {
        throw new UnsupportedOperationException("not a map");
    }

    @Override // s0.e.g
    public int d() {
        return this.d.h;
    }

    @Override // s0.e.g
    public int e(Object obj) {
        return this.d.indexOf(obj);
    }

    @Override // s0.e.g
    public int f(Object obj) {
        return this.d.indexOf(obj);
    }

    @Override // s0.e.g
    public void g(E e, E e2) {
        this.d.add(e);
    }

    @Override // s0.e.g
    public void h(int i) {
        this.d.j(i);
    }

    @Override // s0.e.g
    public E i(int i, E e) {
        throw new UnsupportedOperationException("not a map");
    }
}
