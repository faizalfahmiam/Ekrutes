package n0.v;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import n0.z.c.i;

public abstract class b<E> extends a<E> implements List<E>, n0.z.c.y.a {

    public class a implements Iterator<E>, n0.z.c.y.a {
        public int f;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        public boolean hasNext() {
            return this.f < b.this.f();
        }

        @Override // java.util.Iterator
        public E next() {
            if (hasNext()) {
                b bVar = b.this;
                int i = this.f;
                this.f = i + 1;
                return (E) bVar.get(i);
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* renamed from: n0.v.b$b  reason: collision with other inner class name */
    public class C0192b extends b<E>.a implements ListIterator<E>, n0.z.c.y.a {
        public C0192b(int i) {
            super();
            int f = b.this.f();
            if (i < 0 || i > f) {
                throw new IndexOutOfBoundsException(m0.b.a.a.a.d("index: ", i, ", size: ", f));
            }
            this.f = i;
        }

        @Override // java.util.ListIterator
        public void add(E e) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public boolean hasPrevious() {
            return this.f > 0;
        }

        public int nextIndex() {
            return this.f;
        }

        @Override // java.util.ListIterator
        public E previous() {
            if (hasPrevious()) {
                b bVar = b.this;
                int i = this.f - 1;
                this.f = i;
                return (E) bVar.get(i);
            }
            throw new NoSuchElementException();
        }

        public int previousIndex() {
            return this.f - 1;
        }

        @Override // java.util.ListIterator
        public void set(E e) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public static final class c<E> extends b<E> implements RandomAccess {
        public int f;
        public final b<E> g;
        public final int h;

        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: n0.v.b<? extends E> */
        /* JADX WARN: Multi-variable type inference failed */
        public c(b<? extends E> bVar, int i, int i2) {
            this.g = bVar;
            this.h = i;
            int f2 = bVar.f();
            if (i < 0 || i2 > f2) {
                StringBuilder u = m0.b.a.a.a.u("fromIndex: ", i, ", toIndex: ", i2, ", size: ");
                u.append(f2);
                throw new IndexOutOfBoundsException(u.toString());
            } else if (i <= i2) {
                this.f = i2 - i;
            } else {
                throw new IllegalArgumentException(m0.b.a.a.a.d("fromIndex: ", i, " > toIndex: ", i2));
            }
        }

        @Override // n0.v.a
        public int f() {
            return this.f;
        }

        @Override // java.util.List, n0.v.b
        public E get(int i) {
            int i2 = this.f;
            if (i >= 0 && i < i2) {
                return this.g.get(this.h + i);
            }
            throw new IndexOutOfBoundsException(m0.b.a.a.a.d("index: ", i, ", size: ", i2));
        }
    }

    @Override // java.util.List
    public void add(int i, E e) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        Collection collection = (Collection) obj;
        if (collection != null) {
            if (size() != collection.size()) {
                return false;
            }
            Iterator<E> it = collection.iterator();
            for (E e : this) {
                if (!i.a(e, it.next())) {
                }
            }
            return true;
            return false;
        }
        i.f("other");
        throw null;
    }

    @Override // java.util.List
    public abstract E get(int i);

    public int hashCode() {
        int i = 1;
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            E next = it.next();
            i = (i * 31) + (next != null ? next.hashCode() : 0);
        }
        return i;
    }

    public int indexOf(Object obj) {
        Iterator<E> it = iterator();
        int i = 0;
        while (it.hasNext()) {
            if (i.a(it.next(), obj)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return new a();
    }

    public int lastIndexOf(Object obj) {
        ListIterator<E> listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (i.a(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return new C0192b(0);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i) {
        return new C0192b(i);
    }

    @Override // java.util.List
    public E remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public E set(int i, E e) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List<E> subList(int i, int i2) {
        return new c(this, i, i2);
    }
}
