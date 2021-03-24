package m0.h.a.b.e.e;

import java.util.ListIterator;

public final class x6 implements ListIterator<String> {
    public ListIterator<String> f;
    public final /* synthetic */ int g;
    public final /* synthetic */ u6 h;

    public x6(u6 u6Var, int i) {
        this.h = u6Var;
        this.g = i;
        this.f = u6Var.f.listIterator(i);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.util.ListIterator
    public final /* synthetic */ void add(String str) {
        throw new UnsupportedOperationException();
    }

    public final boolean hasNext() {
        return this.f.hasNext();
    }

    public final boolean hasPrevious() {
        return this.f.hasPrevious();
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.Iterator, java.util.ListIterator
    public final /* synthetic */ String next() {
        return this.f.next();
    }

    public final int nextIndex() {
        return this.f.nextIndex();
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.ListIterator
    public final /* synthetic */ String previous() {
        return this.f.previous();
    }

    public final int previousIndex() {
        return this.f.previousIndex();
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.util.ListIterator
    public final /* synthetic */ void set(String str) {
        throw new UnsupportedOperationException();
    }
}
