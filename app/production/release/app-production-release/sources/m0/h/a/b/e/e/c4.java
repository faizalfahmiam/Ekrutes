package m0.h.a.b.e.e;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;

public final class c4 extends b3<Float> implements o4<Float>, z5, RandomAccess {
    public float[] g;
    public int h;

    static {
        new c4(new float[0], 0).f = false;
    }

    public c4() {
        this.g = new float[10];
        this.h = 0;
    }

    public c4(float[] fArr, int i) {
        this.g = fArr;
        this.h = i;
    }

    @Override // java.util.List, java.util.AbstractList
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        float floatValue = ((Float) obj).floatValue();
        f();
        if (i < 0 || i > (i2 = this.h)) {
            throw new IndexOutOfBoundsException(i(i));
        }
        float[] fArr = this.g;
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i, fArr, i + 1, i2 - i);
        } else {
            float[] fArr2 = new float[(((i2 * 3) / 2) + 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            System.arraycopy(this.g, i, fArr2, i + 1, this.h - i);
            this.g = fArr2;
        }
        this.g[i] = floatValue;
        this.h++;
        ((AbstractList) this).modCount++;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.util.AbstractCollection, java.util.List, java.util.Collection, java.util.AbstractList, m0.h.a.b.e.e.b3
    public final /* synthetic */ boolean add(Float f) {
        g(f.floatValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.List, java.util.Collection, m0.h.a.b.e.e.b3
    public final boolean addAll(Collection<? extends Float> collection) {
        f();
        Charset charset = j4.a;
        Objects.requireNonNull(collection);
        if (!(collection instanceof c4)) {
            return super.addAll(collection);
        }
        c4 c4Var = (c4) collection;
        int i = c4Var.h;
        if (i == 0) {
            return false;
        }
        int i2 = this.h;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            float[] fArr = this.g;
            if (i3 > fArr.length) {
                this.g = Arrays.copyOf(fArr, i3);
            }
            System.arraycopy(c4Var.g, 0, this.g, this.h, c4Var.h);
            this.h = i3;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    /* Return type fixed from 'm0.h.a.b.e.e.o4' to match base method */
    @Override // m0.h.a.b.e.e.o4
    public final /* synthetic */ o4<Float> c(int i) {
        if (i >= this.h) {
            return new c4(Arrays.copyOf(this.g, i), this.h);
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
        if (!(obj instanceof c4)) {
            return super.equals(obj);
        }
        c4 c4Var = (c4) obj;
        if (this.h != c4Var.h) {
            return false;
        }
        float[] fArr = c4Var.g;
        for (int i = 0; i < this.h; i++) {
            if (Float.floatToIntBits(this.g[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    public final void g(float f) {
        f();
        int i = this.h;
        float[] fArr = this.g;
        if (i == fArr.length) {
            float[] fArr2 = new float[(((i * 3) / 2) + 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.g = fArr2;
        }
        float[] fArr3 = this.g;
        int i2 = this.h;
        this.h = i2 + 1;
        fArr3[i2] = f;
    }

    @Override // java.util.List, java.util.AbstractList
    public final /* synthetic */ Object get(int i) {
        h(i);
        return Float.valueOf(this.g[i]);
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
            i = (i * 31) + Float.floatToIntBits(this.g[i2]);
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
        if (!(obj instanceof Float)) {
            return -1;
        }
        float floatValue = ((Float) obj).floatValue();
        int i = this.h;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.g[i2] == floatValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.AbstractList
    public final /* synthetic */ Object remove(int i) {
        f();
        h(i);
        float[] fArr = this.g;
        float f = fArr[i];
        int i2 = this.h;
        if (i < i2 - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (i2 - i) - 1);
        }
        this.h--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // java.util.List, m0.h.a.b.e.e.b3
    public final boolean remove(Object obj) {
        f();
        for (int i = 0; i < this.h; i++) {
            if (obj.equals(Float.valueOf(this.g[i]))) {
                float[] fArr = this.g;
                System.arraycopy(fArr, i + 1, fArr, i, (this.h - i) - 1);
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
            float[] fArr = this.g;
            System.arraycopy(fArr, i2, fArr, i, this.h - i2);
            this.h -= i2 - i;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.List, java.util.AbstractList
    public final /* synthetic */ Object set(int i, Object obj) {
        float floatValue = ((Float) obj).floatValue();
        f();
        h(i);
        float[] fArr = this.g;
        float f = fArr[i];
        fArr[i] = floatValue;
        return Float.valueOf(f);
    }

    public final int size() {
        return this.h;
    }
}
