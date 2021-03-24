package o0.h.a.b.e.e;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;

public final class h4 extends b3<Integer> implements m4, z5, RandomAccess {
    public static final h4 i;
    public int[] g;
    public int h;

    static {
        h4 h4Var = new h4(new int[0], 0);
        i = h4Var;
        h4Var.f = false;
    }

    public h4() {
        this.g = new int[10];
        this.h = 0;
    }

    public h4(int[] iArr, int i2) {
        this.g = iArr;
        this.h = i2;
    }

    @Override // java.util.List, java.util.AbstractList
    public final /* synthetic */ void add(int i2, Object obj) {
        int i3;
        int intValue = ((Integer) obj).intValue();
        f();
        if (i2 < 0 || i2 > (i3 = this.h)) {
            throw new IndexOutOfBoundsException(l(i2));
        }
        int[] iArr = this.g;
        if (i3 < iArr.length) {
            System.arraycopy(iArr, i2, iArr, i2 + 1, i3 - i2);
        } else {
            int[] iArr2 = new int[(((i3 * 3) / 2) + 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            System.arraycopy(this.g, i2, iArr2, i2 + 1, this.h - i2);
            this.g = iArr2;
        }
        this.g[i2] = intValue;
        this.h++;
        ((AbstractList) this).modCount++;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.util.AbstractCollection, java.util.List, o0.h.a.b.e.e.b3, java.util.Collection, java.util.AbstractList
    public final /* synthetic */ boolean add(Integer num) {
        i(num.intValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.List, o0.h.a.b.e.e.b3, java.util.Collection
    public final boolean addAll(Collection<? extends Integer> collection) {
        f();
        Charset charset = j4.a;
        Objects.requireNonNull(collection);
        if (!(collection instanceof h4)) {
            return super.addAll(collection);
        }
        h4 h4Var = (h4) collection;
        int i2 = h4Var.h;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.h;
        if (Integer.MAX_VALUE - i3 >= i2) {
            int i4 = i3 + i2;
            int[] iArr = this.g;
            if (i4 > iArr.length) {
                this.g = Arrays.copyOf(iArr, i4);
            }
            System.arraycopy(h4Var.g, 0, this.g, this.h, h4Var.h);
            this.h = i4;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // o0.h.a.b.e.e.b3
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h4)) {
            return super.equals(obj);
        }
        h4 h4Var = (h4) obj;
        if (this.h != h4Var.h) {
            return false;
        }
        int[] iArr = h4Var.g;
        for (int i2 = 0; i2 < this.h; i2++) {
            if (this.g[i2] != iArr[i2]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public final m4 c(int i2) {
        if (i2 >= this.h) {
            return new h4(Arrays.copyOf(this.g, i2), this.h);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.List, java.util.AbstractList
    public final Object get(int i2) {
        j(i2);
        return Integer.valueOf(this.g[i2]);
    }

    public final int h(int i2) {
        j(i2);
        return this.g[i2];
    }

    @Override // o0.h.a.b.e.e.b3
    public final int hashCode() {
        int i2 = 1;
        for (int i3 = 0; i3 < this.h; i3++) {
            i2 = (i2 * 31) + this.g[i3];
        }
        return i2;
    }

    public final void i(int i2) {
        f();
        int i3 = this.h;
        int[] iArr = this.g;
        if (i3 == iArr.length) {
            int[] iArr2 = new int[(((i3 * 3) / 2) + 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i3);
            this.g = iArr2;
        }
        int[] iArr3 = this.g;
        int i4 = this.h;
        this.h = i4 + 1;
        iArr3[i4] = i2;
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i2 = this.h;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.g[i3] == intValue) {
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
        int[] iArr = this.g;
        int i3 = iArr[i2];
        int i4 = this.h;
        if (i2 < i4 - 1) {
            System.arraycopy(iArr, i2 + 1, iArr, i2, (i4 - i2) - 1);
        }
        this.h--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i3);
    }

    @Override // java.util.List, o0.h.a.b.e.e.b3
    public final boolean remove(Object obj) {
        f();
        for (int i2 = 0; i2 < this.h; i2++) {
            if (obj.equals(Integer.valueOf(this.g[i2]))) {
                int[] iArr = this.g;
                System.arraycopy(iArr, i2 + 1, iArr, i2, (this.h - i2) - 1);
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
            int[] iArr = this.g;
            System.arraycopy(iArr, i3, iArr, i2, this.h - i3);
            this.h -= i3 - i2;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.List, java.util.AbstractList
    public final /* synthetic */ Object set(int i2, Object obj) {
        int intValue = ((Integer) obj).intValue();
        f();
        j(i2);
        int[] iArr = this.g;
        int i3 = iArr[i2];
        iArr[i2] = intValue;
        return Integer.valueOf(i3);
    }

    public final int size() {
        return this.h;
    }
}
