package o0.h.a.b.e.e;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;

public final class s3 extends b3<Double> implements o4<Double>, z5, RandomAccess {
    public double[] g;
    public int h;

    static {
        new s3(new double[0], 0).f = false;
    }

    public s3() {
        this.g = new double[10];
        this.h = 0;
    }

    public s3(double[] dArr, int i) {
        this.g = dArr;
        this.h = i;
    }

    @Override // java.util.List, java.util.AbstractList
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        double doubleValue = ((Double) obj).doubleValue();
        f();
        if (i < 0 || i > (i2 = this.h)) {
            throw new IndexOutOfBoundsException(i(i));
        }
        double[] dArr = this.g;
        if (i2 < dArr.length) {
            System.arraycopy(dArr, i, dArr, i + 1, i2 - i);
        } else {
            double[] dArr2 = new double[(((i2 * 3) / 2) + 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            System.arraycopy(this.g, i, dArr2, i + 1, this.h - i);
            this.g = dArr2;
        }
        this.g[i] = doubleValue;
        this.h++;
        ((AbstractList) this).modCount++;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.util.AbstractCollection, java.util.List, o0.h.a.b.e.e.b3, java.util.Collection, java.util.AbstractList
    public final /* synthetic */ boolean add(Double d) {
        g(d.doubleValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.List, o0.h.a.b.e.e.b3, java.util.Collection
    public final boolean addAll(Collection<? extends Double> collection) {
        f();
        Charset charset = j4.a;
        Objects.requireNonNull(collection);
        if (!(collection instanceof s3)) {
            return super.addAll(collection);
        }
        s3 s3Var = (s3) collection;
        int i = s3Var.h;
        if (i == 0) {
            return false;
        }
        int i2 = this.h;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            double[] dArr = this.g;
            if (i3 > dArr.length) {
                this.g = Arrays.copyOf(dArr, i3);
            }
            System.arraycopy(s3Var.g, 0, this.g, this.h, s3Var.h);
            this.h = i3;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    /* Return type fixed from 'o0.h.a.b.e.e.o4' to match base method */
    @Override // o0.h.a.b.e.e.o4
    public final /* synthetic */ o4<Double> c(int i) {
        if (i >= this.h) {
            return new s3(Arrays.copyOf(this.g, i), this.h);
        }
        throw new IllegalArgumentException();
    }

    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // o0.h.a.b.e.e.b3
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s3)) {
            return super.equals(obj);
        }
        s3 s3Var = (s3) obj;
        if (this.h != s3Var.h) {
            return false;
        }
        double[] dArr = s3Var.g;
        for (int i = 0; i < this.h; i++) {
            if (Double.doubleToLongBits(this.g[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    public final void g(double d) {
        f();
        int i = this.h;
        double[] dArr = this.g;
        if (i == dArr.length) {
            double[] dArr2 = new double[(((i * 3) / 2) + 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            this.g = dArr2;
        }
        double[] dArr3 = this.g;
        int i2 = this.h;
        this.h = i2 + 1;
        dArr3[i2] = d;
    }

    @Override // java.util.List, java.util.AbstractList
    public final /* synthetic */ Object get(int i) {
        h(i);
        return Double.valueOf(this.g[i]);
    }

    public final void h(int i) {
        if (i < 0 || i >= this.h) {
            throw new IndexOutOfBoundsException(i(i));
        }
    }

    @Override // o0.h.a.b.e.e.b3
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.h; i2++) {
            i = (i * 31) + j4.a(Double.doubleToLongBits(this.g[i2]));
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
        if (!(obj instanceof Double)) {
            return -1;
        }
        double doubleValue = ((Double) obj).doubleValue();
        int i = this.h;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.g[i2] == doubleValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.AbstractList
    public final /* synthetic */ Object remove(int i) {
        f();
        h(i);
        double[] dArr = this.g;
        double d = dArr[i];
        int i2 = this.h;
        if (i < i2 - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (i2 - i) - 1);
        }
        this.h--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d);
    }

    @Override // java.util.List, o0.h.a.b.e.e.b3
    public final boolean remove(Object obj) {
        f();
        for (int i = 0; i < this.h; i++) {
            if (obj.equals(Double.valueOf(this.g[i]))) {
                double[] dArr = this.g;
                System.arraycopy(dArr, i + 1, dArr, i, (this.h - i) - 1);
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
            double[] dArr = this.g;
            System.arraycopy(dArr, i2, dArr, i, this.h - i2);
            this.h -= i2 - i;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.List, java.util.AbstractList
    public final /* synthetic */ Object set(int i, Object obj) {
        double doubleValue = ((Double) obj).doubleValue();
        f();
        h(i);
        double[] dArr = this.g;
        double d = dArr[i];
        dArr[i] = doubleValue;
        return Double.valueOf(d);
    }

    public final int size() {
        return this.h;
    }
}
