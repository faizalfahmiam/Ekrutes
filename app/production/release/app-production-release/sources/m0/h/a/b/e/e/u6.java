package m0.h.a.b.e.e;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

public final class u6 extends AbstractList<String> implements z4, RandomAccess {
    public final z4 f;

    public u6(z4 z4Var) {
        this.f = z4Var;
    }

    @Override // m0.h.a.b.e.e.z4
    public final List<?> d() {
        return this.f.d();
    }

    @Override // m0.h.a.b.e.e.z4
    public final z4 e() {
        return this;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.List, java.util.AbstractList
    public final /* synthetic */ String get(int i) {
        return (String) this.f.get(i);
    }

    @Override // java.util.AbstractCollection, java.util.List, java.util.Collection, java.util.AbstractList, java.lang.Iterable
    public final Iterator<String> iterator() {
        return new w6(this);
    }

    @Override // java.util.List, java.util.AbstractList
    public final ListIterator<String> listIterator(int i) {
        return new x6(this, i);
    }

    @Override // m0.h.a.b.e.e.z4
    public final Object r(int i) {
        return this.f.r(i);
    }

    public final int size() {
        return this.f.size();
    }

    @Override // m0.h.a.b.e.e.z4
    public final void y(g3 g3Var) {
        throw new UnsupportedOperationException();
    }
}
