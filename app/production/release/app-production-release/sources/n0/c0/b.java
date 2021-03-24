package n0.c0;

import java.util.Iterator;
import n0.z.c.i;

public final class b<T> implements h<T>, c<T> {
    public final h<T> a;
    public final int b;

    public static final class a implements Iterator<T>, n0.z.c.y.a {
        public final Iterator<T> f;
        public int g;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(b bVar) {
            this.f = bVar.a.iterator();
            this.g = bVar.b;
        }

        public final void b() {
            while (this.g > 0 && this.f.hasNext()) {
                this.f.next();
                this.g--;
            }
        }

        public boolean hasNext() {
            b();
            return this.f.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            b();
            return this.f.next();
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: n0.c0.h<? extends T> */
    /* JADX WARN: Multi-variable type inference failed */
    public b(h<? extends T> hVar, int i) {
        if (hVar != 0) {
            this.a = hVar;
            this.b = i;
            if (!(i >= 0)) {
                throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
            }
            return;
        }
        i.f("sequence");
        throw null;
    }

    @Override // n0.c0.c
    public h<T> a(int i) {
        int i2 = this.b + i;
        return i2 < 0 ? new b(this, i) : new b(this.a, i2);
    }

    @Override // n0.c0.h
    public Iterator<T> iterator() {
        return new a(this);
    }
}
