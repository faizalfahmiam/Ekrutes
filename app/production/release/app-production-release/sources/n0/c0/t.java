package n0.c0;

import java.util.Iterator;
import n0.z.b.l;

public final class t<T, R> implements h<R> {
    public final h<T> a;
    public final l<T, R> b;

    public static final class a implements Iterator<R>, n0.z.c.y.a {
        public final Iterator<T> f;
        public final /* synthetic */ t g;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(t tVar) {
            this.g = tVar;
            this.f = tVar.a.iterator();
        }

        public boolean hasNext() {
            return this.f.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return this.g.b.i(this.f.next());
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: n0.c0.h<? extends T> */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: n0.z.b.l<? super T, ? extends R> */
    /* JADX WARN: Multi-variable type inference failed */
    public t(h<? extends T> hVar, l<? super T, ? extends R> lVar) {
        this.a = hVar;
        this.b = lVar;
    }

    @Override // n0.c0.h
    public Iterator<R> iterator() {
        return new a(this);
    }
}
