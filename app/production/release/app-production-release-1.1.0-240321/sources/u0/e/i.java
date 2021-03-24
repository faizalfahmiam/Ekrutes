package u0.e;

public class i<E> implements Cloneable {
    public static final Object j = new Object();
    public boolean f;
    public int[] g;
    public Object[] h;
    public int i;

    public i() {
        this(10);
    }

    public i(int i2) {
        this.f = false;
        if (i2 == 0) {
            this.g = d.a;
            this.h = d.c;
            return;
        }
        int e = d.e(i2);
        this.g = new int[e];
        this.h = new Object[e];
    }

    public void b(int i2, E e) {
        int i3 = this.i;
        if (i3 == 0 || i2 > this.g[i3 - 1]) {
            if (this.f && i3 >= this.g.length) {
                d();
            }
            int i4 = this.i;
            if (i4 >= this.g.length) {
                int e2 = d.e(i4 + 1);
                int[] iArr = new int[e2];
                Object[] objArr = new Object[e2];
                int[] iArr2 = this.g;
                System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
                Object[] objArr2 = this.h;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.g = iArr;
                this.h = objArr;
            }
            this.g[i4] = i2;
            this.h[i4] = e;
            this.i = i4 + 1;
            return;
        }
        m(i2, e);
    }

    /* renamed from: c */
    public i<E> clone() {
        try {
            i<E> iVar = (i) super.clone();
            iVar.g = (int[]) this.g.clone();
            iVar.h = (Object[]) this.h.clone();
            return iVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final void d() {
        int i2 = this.i;
        int[] iArr = this.g;
        Object[] objArr = this.h;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj = objArr[i4];
            if (obj != j) {
                if (i4 != i3) {
                    iArr[i3] = iArr[i4];
                    objArr[i3] = obj;
                    objArr[i4] = null;
                }
                i3++;
            }
        }
        this.f = false;
        this.i = i3;
    }

    public E e(int i2) {
        return j(i2, null);
    }

    public E j(int i2, E e) {
        int a = d.a(this.g, this.i, i2);
        if (a >= 0) {
            Object[] objArr = this.h;
            if (objArr[a] != j) {
                return (E) objArr[a];
            }
        }
        return e;
    }

    public int k(int i2) {
        if (this.f) {
            d();
        }
        return this.g[i2];
    }

    public void m(int i2, E e) {
        int a = d.a(this.g, this.i, i2);
        if (a >= 0) {
            this.h[a] = e;
            return;
        }
        int i3 = ~a;
        int i4 = this.i;
        if (i3 < i4) {
            Object[] objArr = this.h;
            if (objArr[i3] == j) {
                this.g[i3] = i2;
                objArr[i3] = e;
                return;
            }
        }
        if (this.f && i4 >= this.g.length) {
            d();
            i3 = ~d.a(this.g, this.i, i2);
        }
        int i5 = this.i;
        if (i5 >= this.g.length) {
            int e2 = d.e(i5 + 1);
            int[] iArr = new int[e2];
            Object[] objArr2 = new Object[e2];
            int[] iArr2 = this.g;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.h;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.g = iArr;
            this.h = objArr2;
        }
        int i6 = this.i;
        if (i6 - i3 != 0) {
            int[] iArr3 = this.g;
            int i7 = i3 + 1;
            System.arraycopy(iArr3, i3, iArr3, i7, i6 - i3);
            Object[] objArr4 = this.h;
            System.arraycopy(objArr4, i3, objArr4, i7, this.i - i3);
        }
        this.g[i3] = i2;
        this.h[i3] = e;
        this.i++;
    }

    public void n(int i2) {
        Object[] objArr;
        Object obj;
        int a = d.a(this.g, this.i, i2);
        if (a >= 0 && (objArr = this.h)[a] != (obj = j)) {
            objArr[a] = obj;
            this.f = true;
        }
    }

    public int o() {
        if (this.f) {
            d();
        }
        return this.i;
    }

    public E p(int i2) {
        if (this.f) {
            d();
        }
        return (E) this.h[i2];
    }

    public String toString() {
        if (o() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.i * 28);
        sb.append('{');
        for (int i2 = 0; i2 < this.i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(k(i2));
            sb.append('=');
            E p = p(i2);
            if (p != this) {
                sb.append((Object) p);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
