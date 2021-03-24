package m0.h.a.b.e.e;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

public final class b6<E> extends b3<E> implements RandomAccess {
    public static final b6<Object> i;
    public E[] g;
    public int h;

    static {
        b6<Object> b6Var = new b6<>(new Object[0], 0);
        i = b6Var;
        b6Var.f = false;
    }

    public b6(E[] eArr, int i2) {
        this.g = eArr;
        this.h = i2;
    }

    @Override // java.util.List, java.util.AbstractList
    public final void add(int i2, E e) {
        int i3;
        f();
        if (i2 < 0 || i2 > (i3 = this.h)) {
            throw new IndexOutOfBoundsException(h(i2));
        }
        E[] eArr = this.g;
        if (i3 < eArr.length) {
            System.arraycopy(eArr, i2, eArr, i2 + 1, i3 - i2);
        } else {
            E[] eArr2 = (E[]) new Object[(((i3 * 3) / 2) + 1)];
            System.arraycopy(eArr, 0, eArr2, 0, i2);
            System.arraycopy(this.g, i2, eArr2, i2 + 1, this.h - i2);
            this.g = eArr2;
        }
        this.g[i2] = e;
        this.h++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.List, java.util.Collection, java.util.AbstractList, m0.h.a.b.e.e.b3
    public final boolean add(E e) {
        f();
        int i2 = this.h;
        E[] eArr = this.g;
        if (i2 == eArr.length) {
            this.g = (E[]) Arrays.copyOf(eArr, ((i2 * 3) / 2) + 1);
        }
        E[] eArr2 = this.g;
        int i3 = this.h;
        this.h = i3 + 1;
        eArr2[i3] = e;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // m0.h.a.b.e.e.o4
    public final /* synthetic */ o4 c(int i2) {
        if (i2 >= this.h) {
            return new b6(Arrays.copyOf(this.g, i2), this.h);
        }
        throw new IllegalArgumentException();
    }

    public final void g(int i2) {
        if (i2 < 0 || i2 >= this.h) {
            throw new IndexOutOfBoundsException(h(i2));
        }
    }

    @Override // java.util.List, java.util.AbstractList
    public final E get(int i2) {
        g(i2);
        return this.g[i2];
    }

    public final String h(int i2) {
        int i3 = this.h;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i2);
        sb.append(", Size:");
        sb.append(i3);
        return sb.toString();
    }

    @Override // java.util.List, java.util.AbstractList
    public final E remove(int i2) {
        f();
        g(i2);
        E[] eArr = this.g;
        E e = eArr[i2];
        int i3 = this.h;
        if (i2 < i3 - 1) {
            System.arraycopy(eArr, i2 + 1, eArr, i2, (i3 - i2) - 1);
        }
        this.h--;
        ((AbstractList) this).modCount++;
        return e;
    }

    @Override // java.util.List, java.util.AbstractList
    public final E set(int i2, E e) {
        f();
        g(i2);
        E[] eArr = this.g;
        E e2 = eArr[i2];
        eArr[i2] = e;
        ((AbstractList) this).modCount++;
        return e2;
    }

    public final int size() {
        return this.h;
    }
}
