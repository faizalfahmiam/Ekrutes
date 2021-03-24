package p0.a.a.a.u0.o;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import p0.q;
import p0.z.c.f;
import p0.z.c.i;
import p0.z.c.x;

public final class m<T> extends AbstractSet<T> {
    public Object f;
    public int g;

    public static final class a<T> implements Iterator<T>, Object {
        public final Iterator<T> f;

        public a(T[] tArr) {
            this.f = o0.k.a.a.U1(tArr);
        }

        public boolean hasNext() {
            return this.f.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            return this.f.next();
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public static final class b {
        public static final <T> m<T> a() {
            return new m<>(null);
        }
    }

    public static final class c<T> implements Iterator<T>, Object {
        public boolean f = true;
        public final T g;

        public c(T t) {
            this.g = t;
        }

        public boolean hasNext() {
            return this.f;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f) {
                this.f = false;
                return this.g;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public m(f fVar) {
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: java.util.LinkedHashSet */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(T t) {
        Object[] objArr;
        int i = this.g;
        if (i == 0) {
            this.f = t;
        } else if (i == 1) {
            if (i.a(this.f, t)) {
                return false;
            }
            this.f = new Object[]{this.f, t};
        } else if (i < 5) {
            Object obj = this.f;
            if (obj != null) {
                Object[] objArr2 = (Object[]) obj;
                if (o0.k.a.a.I(objArr2, t)) {
                    return false;
                }
                int i2 = this.g;
                if (i2 == 4) {
                    Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length);
                    if (copyOf != null) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet(o0.k.a.a.h2(copyOf.length));
                        o0.k.a.a.V2(copyOf, linkedHashSet);
                        linkedHashSet.add(t);
                        objArr = linkedHashSet;
                    } else {
                        i.f("elements");
                        throw null;
                    }
                } else {
                    Object[] copyOf2 = Arrays.copyOf(objArr2, i2 + 1);
                    i.b(copyOf2, "java.util.Arrays.copyOf(this, newSize)");
                    copyOf2[copyOf2.length - 1] = t;
                    objArr = copyOf2;
                }
                this.f = objArr;
            } else {
                throw new q("null cannot be cast to non-null type kotlin.Array<T>");
            }
        } else {
            Object obj2 = this.f;
            if (obj2 == null) {
                throw new q("null cannot be cast to non-null type kotlin.collections.MutableSet<T>");
            } else if (!x.a(obj2).add(t)) {
                return false;
            }
        }
        this.g++;
        return true;
    }

    public void clear() {
        this.f = null;
        this.g = 0;
    }

    public boolean contains(Object obj) {
        int i = this.g;
        if (i == 0) {
            return false;
        }
        if (i == 1) {
            return i.a(this.f, obj);
        }
        if (i < 5) {
            Object obj2 = this.f;
            if (obj2 != null) {
                return o0.k.a.a.I((Object[]) obj2, obj);
            }
            throw new q("null cannot be cast to non-null type kotlin.Array<T>");
        }
        Object obj3 = this.f;
        if (obj3 != null) {
            return ((Set) obj3).contains(obj);
        }
        throw new q("null cannot be cast to non-null type kotlin.collections.Set<T>");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set, java.lang.Iterable
    public Iterator<T> iterator() {
        Set a2;
        int i = this.g;
        if (i == 0) {
            a2 = Collections.emptySet();
        } else if (i == 1) {
            return new c(this.f);
        } else {
            if (i < 5) {
                Object obj = this.f;
                if (obj != null) {
                    return new a((Object[]) obj);
                }
                throw new q("null cannot be cast to non-null type kotlin.Array<T>");
            }
            Object obj2 = this.f;
            if (obj2 != null) {
                a2 = x.a(obj2);
            } else {
                throw new q("null cannot be cast to non-null type kotlin.collections.MutableSet<T>");
            }
        }
        return a2.iterator();
    }

    public final int size() {
        return this.g;
    }
}
