package n0.c0;

import java.util.Iterator;
import java.util.NoSuchElementException;
import n0.z.b.l;

public final class e<T> implements h<T> {
    public final h<T> a;
    public final boolean b;
    public final l<T, Boolean> c;

    public static final class a implements Iterator<T>, n0.z.c.y.a {
        public final Iterator<T> f;
        public int g = -1;
        public T h;
        public final /* synthetic */ e i;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(e eVar) {
            this.i = eVar;
            this.f = eVar.a.iterator();
        }

        public final void b() {
            int i2;
            while (true) {
                if (!this.f.hasNext()) {
                    i2 = 0;
                    break;
                }
                T next = this.f.next();
                if (this.i.c.i(next).booleanValue() == this.i.b) {
                    this.h = next;
                    i2 = 1;
                    break;
                }
            }
            this.g = i2;
        }

        public boolean hasNext() {
            if (this.g == -1) {
                b();
            }
            return this.g == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.g == -1) {
                b();
            }
            if (this.g != 0) {
                T t = this.h;
                this.h = null;
                this.g = -1;
                return t;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: n0.c0.h<? extends T> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: n0.z.b.l<? super T, java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    public e(h<? extends T> hVar, boolean z, l<? super T, Boolean> lVar) {
        this.a = hVar;
        this.b = z;
        this.c = lVar;
    }

    @Override // n0.c0.h
    public Iterator<T> iterator() {
        return new a(this);
    }
}
