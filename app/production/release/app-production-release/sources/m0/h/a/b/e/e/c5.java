package m0.h.a.b.e.e;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;

public final class c5 extends b3<Long> implements l4, z5, RandomAccess {
    public static final c5 i;
    public long[] g;
    public int h;

    static {
        c5 c5Var = new c5(new long[0], 0);
        i = c5Var;
        c5Var.f = false;
    }

    public c5() {
        this.g = new long[10];
        this.h = 0;
    }

    public c5(long[] jArr, int i2) {
        this.g = jArr;
        this.h = i2;
    }

    @Override // java.util.List, java.util.AbstractList
    public final /* synthetic */ void add(int i2, Object obj) {
        int i3;
        long longValue = ((Long) obj).longValue();
        f();
        if (i2 < 0 || i2 > (i3 = this.h)) {
            throw new IndexOutOfBoundsException(l(i2));
        }
        long[] jArr = this.g;
        if (i3 < jArr.length) {
            System.arraycopy(jArr, i2, jArr, i2 + 1, i3 - i2);
        } else {
            long[] jArr2 = new long[(((i3 * 3) / 2) + 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i2);
            System.arraycopy(this.g, i2, jArr2, i2 + 1, this.h - i2);
            this.g = jArr2;
        }
        this.g[i2] = longValue;
        this.h++;
        ((AbstractList) this).modCount++;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.util.AbstractCollection, java.util.List, java.util.Collection, java.util.AbstractList, m0.h.a.b.e.e.b3
    public final /* synthetic */ boolean add(Long l) {
        g(l.longValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.List, java.util.Collection, m0.h.a.b.e.e.b3
    public final boolean addAll(Collection<? extends Long> collection) {
        f();
        Charset charset = j4.a;
        Objects.requireNonNull(collection);
        if (!(collection instanceof c5)) {
            return super.addAll(collection);
        }
        c5 c5Var = (c5) collection;
        int i2 = c5Var.h;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.h;
        if (Integer.MAX_VALUE - i3 >= i2) {
            int i4 = i3 + i2;
            long[] jArr = this.g;
            if (i4 > jArr.length) {
                this.g = Arrays.copyOf(jArr, i4);
            }
            System.arraycopy(c5Var.g, 0, this.g, this.h, c5Var.h);
            this.h = i4;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // m0.h.a.b.e.e.b3
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c5)) {
            return super.equals(obj);
        }
        c5 c5Var = (c5) obj;
        if (this.h != c5Var.h) {
            return false;
        }
        long[] jArr = c5Var.g;
        for (int i2 = 0; i2 < this.h; i2++) {
            if (this.g[i2] != jArr[i2]) {
                return false;
            }
        }
        return true;
    }

    public final void g(long j) {
        f();
        int i2 = this.h;
        long[] jArr = this.g;
        if (i2 == jArr.length) {
            long[] jArr2 = new long[(((i2 * 3) / 2) + 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i2);
            this.g = jArr2;
        }
        long[] jArr3 = this.g;
        int i3 = this.h;
        this.h = i3 + 1;
        jArr3[i3] = j;
    }

    @Override // java.util.List, java.util.AbstractList
    public final Object get(int i2) {
        j(i2);
        return Long.valueOf(this.g[i2]);
    }

    public final long h(int i2) {
        j(i2);
        return this.g[i2];
    }

    @Override // m0.h.a.b.e.e.b3
    public final int hashCode() {
        int i2 = 1;
        for (int i3 = 0; i3 < this.h; i3++) {
            i2 = (i2 * 31) + j4.a(this.g[i3]);
        }
        return i2;
    }

    /* renamed from: i */
    public final l4 c(int i2) {
        if (i2 >= this.h) {
            return new c5(Arrays.copyOf(this.g, i2), this.h);
        }
        throw new IllegalArgumentException();
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i2 = this.h;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.g[i3] == longValue) {
                return i3;
            }
        }
        return -1;
    }

    public final void j(int i2) {
        if (i2 < 0 || i2 >= this.h) {
            throw new IndexOutOfBoundsException(l(i2));
        }
    }

    public final String l(int i2) {
        int i3 = this.h;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i2);
        sb.append(", Size:");
        sb.append(i3);
        return sb.toString();
    }

    @Override // java.util.List, java.util.AbstractList
    public final /* synthetic */ Object remove(int i2) {
        f();
        j(i2);
        long[] jArr = this.g;
        long j = jArr[i2];
        int i3 = this.h;
        if (i2 < i3 - 1) {
            System.arraycopy(jArr, i2 + 1, jArr, i2, (i3 - i2) - 1);
        }
        this.h--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.List, m0.h.a.b.e.e.b3
    public final boolean remove(Object obj) {
        f();
        for (int i2 = 0; i2 < this.h; i2++) {
            if (obj.equals(Long.valueOf(this.g[i2]))) {
                long[] jArr = this.g;
                System.arraycopy(jArr, i2 + 1, jArr, i2, (this.h - i2) - 1);
                this.h--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    public final void removeRange(int i2, int i3) {
        f();
        if (i3 >= i2) {
            long[] jArr = this.g;
            System.arraycopy(jArr, i3, jArr, i2, this.h - i3);
            this.h -= i3 - i2;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.List, java.util.AbstractList
    public final /* synthetic */ Object set(int i2, Object obj) {
        long longValue = ((Long) obj).longValue();
        f();
        j(i2);
        long[] jArr = this.g;
        long j = jArr[i2];
        jArr[i2] = longValue;
        return Long.valueOf(j);
    }

    public final int size() {
        return this.h;
    }
}
