package n0.a.a.a.u0.h;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

public class w extends AbstractList<String> implements RandomAccess, n {
    public final n f;

    public class a implements ListIterator<String> {
        public ListIterator<String> f;
        public final /* synthetic */ int g;

        public a(int i) {
            this.g = i;
            this.f = w.this.f.listIterator(i);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.util.ListIterator
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        public boolean hasNext() {
            return this.f.hasNext();
        }

        public boolean hasPrevious() {
            return this.f.hasPrevious();
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.Iterator, java.util.ListIterator
        public String next() {
            return this.f.next();
        }

        public int nextIndex() {
            return this.f.nextIndex();
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.ListIterator
        public String previous() {
            return this.f.previous();
        }

        public int previousIndex() {
            return this.f.previousIndex();
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.util.ListIterator
        public void set(String str) {
            throw new UnsupportedOperationException();
        }
    }

    public class b implements Iterator<String> {
        public Iterator<String> f;

        public b() {
            this.f = w.this.f.iterator();
        }

        public boolean hasNext() {
            return this.f.hasNext();
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.Iterator
        public String next() {
            return this.f.next();
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public w(n nVar) {
        this.f = nVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.List, java.util.AbstractList
    public String get(int i) {
        return (String) this.f.get(i);
    }

    @Override // java.util.AbstractCollection, java.util.List, java.util.Collection, java.util.AbstractList, java.lang.Iterable
    public Iterator<String> iterator() {
        return new b();
    }

    @Override // java.util.List, java.util.AbstractList
    public ListIterator<String> listIterator(int i) {
        return new a(i);
    }

    @Override // n0.a.a.a.u0.h.n
    public c o(int i) {
        return this.f.o(i);
    }

    @Override // n0.a.a.a.u0.h.n
    public n s() {
        return this;
    }

    public int size() {
        return this.f.size();
    }

    @Override // n0.a.a.a.u0.h.n
    public List<?> v() {
        return this.f.v();
    }

    @Override // n0.a.a.a.u0.h.n
    public void w(c cVar) {
        throw new UnsupportedOperationException();
    }
}
