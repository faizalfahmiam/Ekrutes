package s0.e;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import s0.e.g;

public final class c<E> implements Collection<E>, Set<E> {
    public static final int[] j = new int[0];
    public static final Object[] k = new Object[0];
    public static Object[] l;
    public static int m;
    public static Object[] n;
    public static int o;
    public int[] f;
    public Object[] g;
    public int h;
    public g<E, E> i;

    public c() {
        this(0);
    }

    public c(int i2) {
        if (i2 == 0) {
            this.f = j;
            this.g = k;
        } else {
            f(i2);
        }
        this.h = 0;
    }

    public static void g(int[] iArr, Object[] objArr, int i2) {
        if (iArr.length == 8) {
            synchronized (c.class) {
                if (o < 10) {
                    objArr[0] = n;
                    objArr[1] = iArr;
                    for (int i3 = i2 - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    n = objArr;
                    o++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (c.class) {
                if (m < 10) {
                    objArr[0] = l;
                    objArr[1] = iArr;
                    for (int i4 = i2 - 1; i4 >= 2; i4--) {
                        objArr[i4] = null;
                    }
                    l = objArr;
                    m++;
                }
            }
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e) {
        int i2;
        int i3;
        if (e == null) {
            i3 = i();
            i2 = 0;
        } else {
            int hashCode = e.hashCode();
            i2 = hashCode;
            i3 = h(e, hashCode);
        }
        if (i3 >= 0) {
            return false;
        }
        int i4 = ~i3;
        int i5 = this.h;
        int[] iArr = this.f;
        if (i5 >= iArr.length) {
            int i6 = 4;
            if (i5 >= 8) {
                i6 = (i5 >> 1) + i5;
            } else if (i5 >= 4) {
                i6 = 8;
            }
            Object[] objArr = this.g;
            f(i6);
            int[] iArr2 = this.f;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.g, 0, objArr.length);
            }
            g(iArr, objArr, this.h);
        }
        int i7 = this.h;
        if (i4 < i7) {
            int[] iArr3 = this.f;
            int i8 = i4 + 1;
            System.arraycopy(iArr3, i4, iArr3, i8, i7 - i4);
            Object[] objArr2 = this.g;
            System.arraycopy(objArr2, i4, objArr2, i8, this.h - i4);
        }
        this.f[i4] = i2;
        this.g[i4] = e;
        this.h++;
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: s0.e.c<E> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        int size = collection.size() + this.h;
        int[] iArr = this.f;
        boolean z = false;
        if (iArr.length < size) {
            Object[] objArr = this.g;
            f(size);
            int i2 = this.h;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.f, 0, i2);
                System.arraycopy(objArr, 0, this.g, 0, this.h);
            }
            g(iArr, objArr, this.h);
        }
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            z |= add(it.next());
        }
        return z;
    }

    public void clear() {
        int i2 = this.h;
        if (i2 != 0) {
            g(this.f, this.g, i2);
            this.f = j;
            this.g = k;
            this.h = 0;
        }
    }

    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.h != set.size()) {
                return false;
            }
            for (int i2 = 0; i2 < this.h; i2++) {
                try {
                    if (!set.contains(this.g[i2])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public final void f(int i2) {
        if (i2 == 8) {
            synchronized (c.class) {
                Object[] objArr = n;
                if (objArr != null) {
                    this.g = objArr;
                    n = (Object[]) objArr[0];
                    this.f = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    o--;
                    return;
                }
            }
        } else if (i2 == 4) {
            synchronized (c.class) {
                Object[] objArr2 = l;
                if (objArr2 != null) {
                    this.g = objArr2;
                    l = (Object[]) objArr2[0];
                    this.f = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    m--;
                    return;
                }
            }
        }
        this.f = new int[i2];
        this.g = new Object[i2];
    }

    public final int h(Object obj, int i2) {
        int i3 = this.h;
        if (i3 == 0) {
            return -1;
        }
        int a = d.a(this.f, i3, i2);
        if (a < 0 || obj.equals(this.g[a])) {
            return a;
        }
        int i4 = a + 1;
        while (i4 < i3 && this.f[i4] == i2) {
            if (obj.equals(this.g[i4])) {
                return i4;
            }
            i4++;
        }
        int i5 = a - 1;
        while (i5 >= 0 && this.f[i5] == i2) {
            if (obj.equals(this.g[i5])) {
                return i5;
            }
            i5--;
        }
        return ~i4;
    }

    public int hashCode() {
        int[] iArr = this.f;
        int i2 = this.h;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 += iArr[i4];
        }
        return i3;
    }

    public final int i() {
        int i2 = this.h;
        if (i2 == 0) {
            return -1;
        }
        int a = d.a(this.f, i2, 0);
        if (a < 0 || this.g[a] == null) {
            return a;
        }
        int i3 = a + 1;
        while (i3 < i2 && this.f[i3] == 0) {
            if (this.g[i3] == null) {
                return i3;
            }
            i3++;
        }
        int i4 = a - 1;
        while (i4 >= 0 && this.f[i4] == 0) {
            if (this.g[i4] == null) {
                return i4;
            }
            i4--;
        }
        return ~i3;
    }

    public int indexOf(Object obj) {
        return obj == null ? i() : h(obj, obj.hashCode());
    }

    public boolean isEmpty() {
        return this.h <= 0;
    }

    @Override // java.util.Collection, java.util.Set, java.lang.Iterable
    public Iterator<E> iterator() {
        if (this.i == null) {
            this.i = new b(this);
        }
        g<E, E> gVar = this.i;
        if (gVar.b == null) {
            gVar.b = new g.c();
        }
        return gVar.b.iterator();
    }

    public E j(int i2) {
        Object[] objArr = this.g;
        E e = (E) objArr[i2];
        int i3 = this.h;
        if (i3 <= 1) {
            g(this.f, objArr, i3);
            this.f = j;
            this.g = k;
            this.h = 0;
        } else {
            int[] iArr = this.f;
            int i4 = 8;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                int i5 = i3 - 1;
                this.h = i5;
                if (i2 < i5) {
                    int i6 = i2 + 1;
                    System.arraycopy(iArr, i6, iArr, i2, i5 - i2);
                    Object[] objArr2 = this.g;
                    System.arraycopy(objArr2, i6, objArr2, i2, this.h - i2);
                }
                this.g[this.h] = null;
            } else {
                if (i3 > 8) {
                    i4 = i3 + (i3 >> 1);
                }
                f(i4);
                this.h--;
                if (i2 > 0) {
                    System.arraycopy(iArr, 0, this.f, 0, i2);
                    System.arraycopy(objArr, 0, this.g, 0, i2);
                }
                int i7 = this.h;
                if (i2 < i7) {
                    int i8 = i2 + 1;
                    System.arraycopy(iArr, i8, this.f, i2, i7 - i2);
                    System.arraycopy(objArr, i8, this.g, i2, this.h - i2);
                }
            }
        }
        return e;
    }

    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        j(indexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= remove(it.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z = false;
        for (int i2 = this.h - 1; i2 >= 0; i2--) {
            if (!collection.contains(this.g[i2])) {
                j(i2);
                z = true;
            }
        }
        return z;
    }

    public int size() {
        return this.h;
    }

    public Object[] toArray() {
        int i2 = this.h;
        Object[] objArr = new Object[i2];
        System.arraycopy(this.g, 0, objArr, 0, i2);
        return objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.h) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.h));
        }
        System.arraycopy(this.g, 0, tArr, 0, this.h);
        int length = tArr.length;
        int i2 = this.h;
        if (length > i2) {
            tArr[i2] = null;
        }
        return tArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.h * 14);
        sb.append('{');
        for (int i2 = 0; i2 < this.h; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = this.g[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
