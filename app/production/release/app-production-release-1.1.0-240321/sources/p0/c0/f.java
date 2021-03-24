package p0.c0;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p0.z.b.l;
import p0.z.c.i;

public final class f<T, R, E> implements h<E> {
    public final h<T> a;
    public final l<T, R> b;
    public final l<R, Iterator<E>> c;

    public static final class a implements Iterator<E>, p0.z.c.y.a {
        public final Iterator<T> f;
        public Iterator<? extends E> g;
        public final /* synthetic */ f h;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(f fVar) {
            this.h = fVar;
            this.f = fVar.a.iterator();
        }

        public final boolean b() {
            Iterator<? extends E> it = this.g;
            if (it != null && !it.hasNext()) {
                this.g = null;
            }
            while (true) {
                if (this.g == null) {
                    if (this.f.hasNext()) {
                        T next = this.f.next();
                        f fVar = this.h;
                        Iterator<E> i = fVar.c.i(fVar.b.i(next));
                        if (i.hasNext()) {
                            this.g = i;
                            break;
                        }
                    } else {
                        return false;
                    }
                } else {
                    break;
                }
            }
            return true;
        }

        public boolean hasNext() {
            return b();
        }

        @Override // java.util.Iterator
        public E next() {
            if (b()) {
                Iterator<? extends E> it = this.g;
                if (it != null) {
                    return (E) it.next();
                }
                i.e();
                throw null;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: p0.c0.h<? extends T> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: p0.z.b.l<? super T, ? extends R> */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: p0.z.b.l<? super R, ? extends java.util.Iterator<? extends E>> */
    /* JADX WARN: Multi-variable type inference failed */
    public f(h<? extends T> hVar, l<? super T, ? extends R> lVar, l<? super R, ? extends Iterator<? extends E>> lVar2) {
        if (hVar == 0) {
            i.f("sequence");
            throw null;
        } else if (lVar == 0) {
            i.f("transformer");
            throw null;
        } else if (lVar2 != 0) {
            this.a = hVar;
            this.b = lVar;
            this.c = lVar2;
        } else {
            i.f("iterator");
            throw null;
        }
    }

    @Override // p0.c0.h
    public Iterator<E> iterator() {
        return new a(this);
    }
}
