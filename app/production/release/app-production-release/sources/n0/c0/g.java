package n0.c0;

import java.util.Iterator;
import java.util.NoSuchElementException;
import n0.q;
import n0.z.b.l;
import n0.z.c.i;

public final class g<T> implements h<T> {
    public final n0.z.b.a<T> a;
    public final l<T, T> b;

    public static final class a implements Iterator<T>, n0.z.c.y.a {
        public T f;
        public int g = -2;
        public final /* synthetic */ g h;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(g gVar) {
            this.h = gVar;
        }

        public final void b() {
            T t;
            if (this.g == -2) {
                t = this.h.a.invoke();
            } else {
                l<T, T> lVar = this.h.b;
                T t2 = this.f;
                if (t2 != null) {
                    t = lVar.i(t2);
                } else {
                    i.e();
                    throw null;
                }
            }
            this.f = t;
            this.g = t == null ? 0 : 1;
        }

        public boolean hasNext() {
            if (this.g < 0) {
                b();
            }
            return this.g == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.g < 0) {
                b();
            }
            if (this.g != 0) {
                T t = this.f;
                if (t != null) {
                    this.g = -1;
                    return t;
                }
                throw new q("null cannot be cast to non-null type T");
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: n0.z.b.a<? extends T> */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: n0.z.b.l<? super T, ? extends T> */
    /* JADX WARN: Multi-variable type inference failed */
    public g(n0.z.b.a<? extends T> aVar, l<? super T, ? extends T> lVar) {
        this.a = aVar;
        this.b = lVar;
    }

    @Override // n0.c0.h
    public Iterator<T> iterator() {
        return new a(this);
    }
}
