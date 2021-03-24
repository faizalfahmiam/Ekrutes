package s0.e;

public class e<E> implements Cloneable {
    public static final Object j = new Object();
    public boolean f = false;
    public long[] g;
    public Object[] h;
    public int i;

    public e() {
        int f2 = d.f(10);
        this.g = new long[f2];
        this.h = new Object[f2];
    }

    public void b(long j2, E e) {
        int i2 = this.i;
        if (i2 == 0 || j2 > this.g[i2 - 1]) {
            if (this.f && i2 >= this.g.length) {
                j();
            }
            int i3 = this.i;
            if (i3 >= this.g.length) {
                int f2 = d.f(i3 + 1);
                long[] jArr = new long[f2];
                Object[] objArr = new Object[f2];
                long[] jArr2 = this.g;
                System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
                Object[] objArr2 = this.h;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.g = jArr;
                this.h = objArr;
            }
            this.g[i3] = j2;
            this.h[i3] = e;
            this.i = i3 + 1;
            return;
        }
        p(j2, e);
    }

    public void c() {
        int i2 = this.i;
        Object[] objArr = this.h;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = null;
        }
        this.i = 0;
        this.f = false;
    }

    /* renamed from: d */
    public e<E> clone() {
        try {
            e<E> eVar = (e) super.clone();
            eVar.g = (long[]) this.g.clone();
            eVar.h = (Object[]) this.h.clone();
            return eVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public boolean e(long j2) {
        if (this.f) {
            j();
        }
        return d.b(this.g, this.i, j2) >= 0;
    }

    public final void j() {
        int i2 = this.i;
        long[] jArr = this.g;
        Object[] objArr = this.h;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj = objArr[i4];
            if (obj != j) {
                if (i4 != i3) {
                    jArr[i3] = jArr[i4];
                    objArr[i3] = obj;
                    objArr[i4] = null;
                }
                i3++;
            }
        }
        this.f = false;
        this.i = i3;
    }

    public E k(long j2) {
        return m(j2, null);
    }

    public E m(long j2, E e) {
        int b = d.b(this.g, this.i, j2);
        if (b >= 0) {
            Object[] objArr = this.h;
            if (objArr[b] != j) {
                return (E) objArr[b];
            }
        }
        return e;
    }

    public boolean n() {
        return r() == 0;
    }

    public long o(int i2) {
        if (this.f) {
            j();
        }
        return this.g[i2];
    }

    public void p(long j2, E e) {
        int b = d.b(this.g, this.i, j2);
        if (b >= 0) {
            this.h[b] = e;
            return;
        }
        int i2 = ~b;
        int i3 = this.i;
        if (i2 < i3) {
            Object[] objArr = this.h;
            if (objArr[i2] == j) {
                this.g[i2] = j2;
                objArr[i2] = e;
                return;
            }
        }
        if (this.f && i3 >= this.g.length) {
            j();
            i2 = ~d.b(this.g, this.i, j2);
        }
        int i4 = this.i;
        if (i4 >= this.g.length) {
            int f2 = d.f(i4 + 1);
            long[] jArr = new long[f2];
            Object[] objArr2 = new Object[f2];
            long[] jArr2 = this.g;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.h;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.g = jArr;
            this.h = objArr2;
        }
        int i5 = this.i;
        if (i5 - i2 != 0) {
            long[] jArr3 = this.g;
            int i6 = i2 + 1;
            System.arraycopy(jArr3, i2, jArr3, i6, i5 - i2);
            Object[] objArr4 = this.h;
            System.arraycopy(objArr4, i2, objArr4, i6, this.i - i2);
        }
        this.g[i2] = j2;
        this.h[i2] = e;
        this.i++;
    }

    public void q(long j2) {
        Object[] objArr;
        Object obj;
        int b = d.b(this.g, this.i, j2);
        if (b >= 0 && (objArr = this.h)[b] != (obj = j)) {
            objArr[b] = obj;
            this.f = true;
        }
    }

    public int r() {
        if (this.f) {
            j();
        }
        return this.i;
    }

    public E s(int i2) {
        if (this.f) {
            j();
        }
        return (E) this.h[i2];
    }

    public String toString() {
        if (r() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.i * 28);
        sb.append('{');
        for (int i2 = 0; i2 < this.i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(o(i2));
            sb.append('=');
            E s = s(i2);
            if (s != this) {
                sb.append((Object) s);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
