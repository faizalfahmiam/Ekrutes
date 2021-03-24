package p0.c0;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p0.z.b.l;

public final class s<T> implements h<T> {
    public final h<T> a;
    public final l<T, Boolean> b;

    public static final class a implements Iterator<T>, p0.z.c.y.a {
        public final Iterator<T> f;
        public int g = -1;
        public T h;
        public final /* synthetic */ s i;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(s sVar) {
            this.i = sVar;
            this.f = sVar.a.iterator();
        }

        public final void b() {
            if (this.f.hasNext()) {
                T next = this.f.next();
                if (this.i.b.i(next).booleanValue()) {
                    this.g = 1;
                    this.h = next;
                    return;
                }
            }
            this.g = 0;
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

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: p0.c0.h<? extends T> */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: p0.z.b.l<? super T, java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    public s(h<? extends T> hVar, l<? super T, Boolean> lVar) {
        this.a = hVar;
        this.b = lVar;
    }

    @Override // p0.c0.h
    public Iterator<T> iterator() {
        return new a(this);
    }
}
