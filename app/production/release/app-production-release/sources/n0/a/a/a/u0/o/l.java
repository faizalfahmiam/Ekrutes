package n0.a.a.a.u0.o;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

public class l<E> extends AbstractList<E> implements RandomAccess {
    public int f;
    public Object g;

    public static class b<T> implements Iterator<T> {
        public static final b f = new b();

        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new IllegalStateException();
        }
    }

    public class c extends d<E> {
        public final int g;

        public c() {
            super(null);
            this.g = ((AbstractList) l.this).modCount;
        }

        @Override // n0.a.a.a.u0.o.l.d
        public void b() {
            if (((AbstractList) l.this).modCount != this.g) {
                StringBuilder s = m0.b.a.a.a.s("ModCount: ");
                s.append(((AbstractList) l.this).modCount);
                s.append("; expected: ");
                s.append(this.g);
                throw new ConcurrentModificationException(s.toString());
            }
        }

        public void remove() {
            b();
            l.this.clear();
        }
    }

    public static abstract class d<T> implements Iterator<T> {
        public boolean f;

        public d(a aVar) {
        }

        public abstract void b();

        public final boolean hasNext() {
            return !this.f;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!this.f) {
                this.f = true;
                b();
                return (T) l.this.g;
            }
            throw new NoSuchElementException();
        }
    }

    public static /* synthetic */ void f(int i) {
        String str = (i == 2 || i == 3 || i == 5 || i == 6 || i == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i == 2 || i == 3 || i == 5 || i == 6 || i == 7) ? 2 : 3)];
        switch (i) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                break;
            case 4:
                objArr[0] = "a";
                break;
            default:
                objArr[0] = "elements";
                break;
        }
        if (i == 2 || i == 3) {
            objArr[1] = "iterator";
        } else if (i == 5 || i == 6 || i == 7) {
            objArr[1] = "toArray";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
        }
        switch (i) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                break;
            case 4:
                objArr[2] = "toArray";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i == 2 || i == 3 || i == 5 || i == 6 || i == 7) {
            throw new IllegalStateException(format);
        }
        throw new IllegalArgumentException(format);
    }

    @Override // java.util.List, java.util.AbstractList
    public void add(int i, E e) {
        int i2;
        if (i < 0 || i > (i2 = this.f)) {
            StringBuilder t = m0.b.a.a.a.t("Index: ", i, ", Size: ");
            t.append(this.f);
            throw new IndexOutOfBoundsException(t.toString());
        }
        if (i2 == 0) {
            this.g = e;
        } else if (i2 == 1 && i == 0) {
            this.g = new Object[]{e, this.g};
        } else {
            Object[] objArr = new Object[(i2 + 1)];
            if (i2 == 1) {
                objArr[0] = this.g;
            } else {
                Object[] objArr2 = (Object[]) this.g;
                System.arraycopy(objArr2, 0, objArr, 0, i);
                System.arraycopy(objArr2, i, objArr, i + 1, this.f - i);
            }
            objArr[i] = e;
            this.g = objArr;
        }
        this.f++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.List, java.util.Collection, java.util.AbstractList
    public boolean add(E e) {
        int i = this.f;
        if (i == 0) {
            this.g = e;
        } else if (i == 1) {
            this.g = new Object[]{this.g, e};
        } else {
            Object[] objArr = (Object[]) this.g;
            int length = objArr.length;
            if (i >= length) {
                int i2 = ((length * 3) / 2) + 1;
                int i3 = i + 1;
                if (i2 < i3) {
                    i2 = i3;
                }
                Object[] objArr2 = new Object[i2];
                this.g = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
                objArr = objArr2;
            }
            objArr[this.f] = e;
        }
        this.f++;
        ((AbstractList) this).modCount++;
        return true;
    }

    public void clear() {
        this.g = null;
        this.f = 0;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.List, java.util.AbstractList
    public E get(int i) {
        int i2;
        if (i >= 0 && i < (i2 = this.f)) {
            return i2 == 1 ? (E) this.g : (E) ((Object[]) this.g)[i];
        }
        StringBuilder t = m0.b.a.a.a.t("Index: ", i, ", Size: ");
        t.append(this.f);
        throw new IndexOutOfBoundsException(t.toString());
    }

    @Override // java.util.AbstractCollection, java.util.List, java.util.Collection, java.util.AbstractList, java.lang.Iterable
    public Iterator<E> iterator() {
        int i = this.f;
        if (i == 0) {
            return b.f;
        }
        if (i == 1) {
            return new c();
        }
        Iterator<E> it = super.iterator();
        if (it != null) {
            return it;
        }
        f(3);
        throw null;
    }

    @Override // java.util.List, java.util.AbstractList
    public E remove(int i) {
        int i2;
        E e;
        if (i < 0 || i >= (i2 = this.f)) {
            StringBuilder t = m0.b.a.a.a.t("Index: ", i, ", Size: ");
            t.append(this.f);
            throw new IndexOutOfBoundsException(t.toString());
        }
        if (i2 == 1) {
            e = (E) this.g;
            this.g = null;
        } else {
            Object[] objArr = (Object[]) this.g;
            Object obj = objArr[i];
            if (i2 == 2) {
                this.g = objArr[1 - i];
            } else {
                int i3 = (i2 - i) - 1;
                if (i3 > 0) {
                    System.arraycopy(objArr, i + 1, objArr, i, i3);
                }
                objArr[this.f - 1] = null;
            }
            e = (E) obj;
        }
        this.f--;
        ((AbstractList) this).modCount++;
        return e;
    }

    @Override // java.util.List, java.util.AbstractList
    public E set(int i, E e) {
        int i2;
        if (i < 0 || i >= (i2 = this.f)) {
            StringBuilder t = m0.b.a.a.a.t("Index: ", i, ", Size: ");
            t.append(this.f);
            throw new IndexOutOfBoundsException(t.toString());
        } else if (i2 == 1) {
            E e2 = (E) this.g;
            this.g = e;
            return e2;
        } else {
            Object[] objArr = (Object[]) this.g;
            E e3 = (E) objArr[i];
            objArr[i] = e;
            return e3;
        }
    }

    public int size() {
        return this.f;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: T[] */
    /* JADX DEBUG: Multi-variable search result rejected for r6v8, resolved type: T[] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        if (tArr != 0) {
            int length = tArr.length;
            int i = this.f;
            if (i == 1) {
                if (length != 0) {
                    tArr[0] = this.g;
                } else {
                    T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
                    tArr2[0] = this.g;
                    return tArr2;
                }
            } else if (length < i) {
                T[] tArr3 = (T[]) Arrays.copyOf((Object[]) this.g, i, tArr.getClass());
                if (tArr3 != null) {
                    return tArr3;
                }
                f(6);
                throw null;
            } else if (i != 0) {
                System.arraycopy(this.g, 0, tArr, 0, i);
            }
            int i2 = this.f;
            if (length > i2) {
                tArr[i2] = 0;
            }
            return tArr;
        }
        f(4);
        throw null;
    }
}
