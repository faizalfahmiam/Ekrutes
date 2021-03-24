package p0.a.a.a.v0;

import java.util.Iterator;

public final class a<E> implements Iterable<E> {
    public static final a<Object> i = new a<>();
    public final E f;
    public final a<E> g;
    public final int h;

    /* renamed from: p0.a.a.a.v0.a$a  reason: collision with other inner class name */
    public static class C0204a<E> implements Iterator<E> {
        public a<E> f;

        public C0204a(a<E> aVar) {
            this.f = aVar;
        }

        public boolean hasNext() {
            return this.f.h > 0;
        }

        @Override // java.util.Iterator
        public E next() {
            a<E> aVar = this.f;
            E e = aVar.f;
            this.f = aVar.g;
            return e;
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public a() {
        this.h = 0;
        this.f = null;
        this.g = null;
    }

    public a(E e, a<E> aVar) {
        this.f = e;
        this.g = aVar;
        this.h = aVar.h + 1;
    }

    public final a<E> f(Object obj) {
        if (this.h == 0) {
            return this;
        }
        if (this.f.equals(obj)) {
            return this.g;
        }
        a<E> f2 = this.g.f(obj);
        return f2 == this.g ? this : new a<>(this.f, f2);
    }

    public final a<E> g(int i2) {
        if (i2 >= 0 && i2 <= this.h) {
            return i2 == 0 ? this : this.g.g(i2 - 1);
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        return new C0204a(g(0));
    }
}
