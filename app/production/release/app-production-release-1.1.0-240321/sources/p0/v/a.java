package p0.v;

import java.util.Collection;
import java.util.Iterator;
import p0.z.b.l;
import p0.z.c.e;
import p0.z.c.i;
import p0.z.c.j;

public abstract class a<E> implements Collection<E>, p0.z.c.y.a {

    /* renamed from: p0.v.a$a  reason: collision with other inner class name */
    public static final class C0205a extends j implements l<E, CharSequence> {
        public final /* synthetic */ a g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0205a(a aVar) {
            super(1);
            this.g = aVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.l
        public CharSequence i(Object obj) {
            return obj == this.g ? "(this Collection)" : String.valueOf(obj);
        }
    }

    @Override // java.util.Collection
    public boolean add(E e) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean contains(Object obj) {
        if (isEmpty()) {
            return false;
        }
        for (E e : this) {
            if (i.a(e, obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> collection) {
        if (collection == null) {
            i.f("elements");
            throw null;
        } else if (collection.isEmpty()) {
            return true;
        } else {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }
    }

    public abstract int f();

    public boolean isEmpty() {
        return f() == 0;
    }

    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ int size() {
        return f();
    }

    public Object[] toArray() {
        return e.a(this);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        if (tArr != null) {
            return (T[]) e.b(this, tArr);
        }
        i.f("array");
        throw null;
    }

    public String toString() {
        return f.x(this, ", ", "[", "]", 0, null, new C0205a(this), 24);
    }
}
