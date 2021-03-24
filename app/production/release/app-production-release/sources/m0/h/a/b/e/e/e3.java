package m0.h.a.b.e.e;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;

public final class e3 extends b3<Boolean> implements o4<Boolean>, z5, RandomAccess {
    public boolean[] g;
    public int h;

    static {
        new e3(new boolean[0], 0).f = false;
    }

    public e3() {
        this.g = new boolean[10];
        this.h = 0;
    }

    public e3(boolean[] zArr, int i) {
        this.g = zArr;
        this.h = i;
    }

    @Override // java.util.List, java.util.AbstractList
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        f();
        if (i < 0 || i > (i2 = this.h)) {
            throw new IndexOutOfBoundsException(i(i));
        }
        boolean[] zArr = this.g;
        if (i2 < zArr.length) {
            System.arraycopy(zArr, i, zArr, i + 1, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[(((i2 * 3) / 2) + 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            System.arraycopy(this.g, i, zArr2, i + 1, this.h - i);
            this.g = zArr2;
        }
        this.g[i] = booleanValue;
        this.h++;
        ((AbstractList) this).modCount++;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.util.AbstractCollection, java.util.List, java.util.Collection, java.util.AbstractList, m0.h.a.b.e.e.b3
    public final /* synthetic */ boolean add(Boolean bool) {
        g(bool.booleanValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.List, java.util.Collection, m0.h.a.b.e.e.b3
    public final boolean addAll(Collection<? extends Boolean> collection) {
        f();
        Charset charset = j4.a;
        Objects.requireNonNull(collection);
        if (!(collection instanceof e3)) {
            return super.addAll(collection);
        }
        e3 e3Var = (e3) collection;
        int i = e3Var.h;
        if (i == 0) {
            return false;
        }
        int i2 = this.h;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            boolean[] zArr = this.g;
            if (i3 > zArr.length) {
                this.g = Arrays.copyOf(zArr, i3);
            }
            System.arraycopy(e3Var.g, 0, this.g, this.h, e3Var.h);
            this.h = i3;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    /* Return type fixed from 'm0.h.a.b.e.e.o4' to match base method */
    @Override // m0.h.a.b.e.e.o4
    public final /* synthetic */ o4<Boolean> c(int i) {
        if (i >= this.h) {
            return new e3(Arrays.copyOf(this.g, i), this.h);
        }
        throw new IllegalArgumentException();
    }

    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // m0.h.a.b.e.e.b3
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e3)) {
            return super.equals(obj);
        }
        e3 e3Var = (e3) obj;
        if (this.h != e3Var.h) {
            return false;
        }
        boolean[] zArr = e3Var.g;
        for (int i = 0; i < this.h; i++) {
            if (this.g[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final void g(boolean z) {
        f();
        int i = this.h;
        boolean[] zArr = this.g;
        if (i == zArr.length) {
            boolean[] zArr2 = new boolean[(((i * 3) / 2) + 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            this.g = zArr2;
        }
        boolean[] zArr3 = this.g;
        int i2 = this.h;
        this.h = i2 + 1;
        zArr3[i2] = z;
    }

    @Override // java.util.List, java.util.AbstractList
    public final /* synthetic */ Object get(int i) {
        h(i);
        return Boolean.valueOf(this.g[i]);
    }

    public final void h(int i) {
        if (i < 0 || i >= this.h) {
            throw new IndexOutOfBoundsException(i(i));
        }
    }

    @Override // m0.h.a.b.e.e.b3
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.h; i2++) {
            i = (i * 31) + j4.b(this.g[i2]);
        }
        return i;
    }

    public final String i(int i) {
        int i2 = this.h;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        int i = this.h;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.g[i2] == booleanValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.AbstractList
    public final /* synthetic */ Object remove(int i) {
        f();
        h(i);
        boolean[] zArr = this.g;
        boolean z = zArr[i];
        int i2 = this.h;
        if (i < i2 - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, (i2 - i) - 1);
        }
        this.h--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z);
    }

    @Override // java.util.List, m0.h.a.b.e.e.b3
    public final boolean remove(Object obj) {
        f();
        for (int i = 0; i < this.h; i++) {
            if (obj.equals(Boolean.valueOf(this.g[i]))) {
                boolean[] zArr = this.g;
                System.arraycopy(zArr, i + 1, zArr, i, (this.h - i) - 1);
                this.h--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    public final void removeRange(int i, int i2) {
        f();
        if (i2 >= i) {
            boolean[] zArr = this.g;
            System.arraycopy(zArr, i2, zArr, i, this.h - i2);
            this.h -= i2 - i;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.List, java.util.AbstractList
    public final /* synthetic */ Object set(int i, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        f();
        h(i);
        boolean[] zArr = this.g;
        boolean z = zArr[i];
        zArr[i] = booleanValue;
        return Boolean.valueOf(z);
    }

    public final int size() {
        return this.h;
    }
}
