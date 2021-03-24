package n0.a.a.a.u0.h;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;
import n0.a.a.a.u0.h.c;

public class s extends c {
    public static final int[] m;
    public final int g;
    public final c h;
    public final c i;
    public final int j;
    public final int k;
    public int l = 0;

    public static class b {
        public final Stack<c> a = new Stack<>();

        public b(a aVar) {
        }

        public final void a(c cVar) {
            if (cVar.m()) {
                int size = cVar.size();
                int[] iArr = s.m;
                int binarySearch = Arrays.binarySearch(iArr, size);
                if (binarySearch < 0) {
                    binarySearch = (-(binarySearch + 1)) - 1;
                }
                int i = iArr[binarySearch + 1];
                if (this.a.isEmpty() || this.a.peek().size() >= i) {
                    this.a.push(cVar);
                    return;
                }
                int i2 = iArr[binarySearch];
                c pop = this.a.pop();
                while (!this.a.isEmpty() && this.a.peek().size() < i2) {
                    pop = new s(this.a.pop(), pop);
                }
                s sVar = new s(pop, cVar);
                while (!this.a.isEmpty()) {
                    int i3 = sVar.g;
                    int[] iArr2 = s.m;
                    int binarySearch2 = Arrays.binarySearch(iArr2, i3);
                    if (binarySearch2 < 0) {
                        binarySearch2 = (-(binarySearch2 + 1)) - 1;
                    }
                    if (this.a.peek().size() >= iArr2[binarySearch2 + 1]) {
                        break;
                    }
                    sVar = new s(this.a.pop(), sVar);
                }
                this.a.push(sVar);
            } else if (cVar instanceof s) {
                s sVar2 = (s) cVar;
                a(sVar2.h);
                a(sVar2.i);
            } else {
                String valueOf = String.valueOf(cVar.getClass());
                throw new IllegalArgumentException(m0.b.a.a.a.l(new StringBuilder(valueOf.length() + 49), "Has a new type of ByteString been created? Found ", valueOf));
            }
        }
    }

    public static class c implements Iterator<o> {
        public final Stack<s> f = new Stack<>();
        public o g;

        public c(c cVar, a aVar) {
            while (cVar instanceof s) {
                s sVar = (s) cVar;
                this.f.push(sVar);
                cVar = sVar.h;
            }
            this.g = (o) cVar;
        }

        /* renamed from: b */
        public o next() {
            o oVar;
            boolean z;
            o oVar2 = this.g;
            if (oVar2 != null) {
                while (true) {
                    if (!this.f.isEmpty()) {
                        c cVar = this.f.pop().i;
                        while (cVar instanceof s) {
                            s sVar = (s) cVar;
                            this.f.push(sVar);
                            cVar = sVar.h;
                        }
                        oVar = (o) cVar;
                        if (oVar.size() == 0) {
                            z = true;
                            continue;
                        } else {
                            z = false;
                            continue;
                        }
                        if (!z) {
                            break;
                        }
                    } else {
                        oVar = null;
                        break;
                    }
                }
                this.g = oVar;
                return oVar2;
            }
            throw new NoSuchElementException();
        }

        public boolean hasNext() {
            return this.g != null;
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public class d implements c.a {
        public final c f;
        public c.a g;
        public int h;

        public d(s sVar, a aVar) {
            c cVar = new c(sVar, null);
            this.f = cVar;
            this.g = cVar.next().iterator();
            this.h = sVar.g;
        }

        @Override // n0.a.a.a.u0.h.c.a
        public byte a() {
            if (!this.g.hasNext()) {
                this.g = this.f.next().iterator();
            }
            this.h--;
            return this.g.a();
        }

        public boolean hasNext() {
            return this.h > 0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.Iterator
        public Byte next() {
            return Byte.valueOf(a());
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        int i2 = 1;
        int i3 = 1;
        while (i2 > 0) {
            arrayList.add(Integer.valueOf(i2));
            int i4 = i3 + i2;
            i3 = i2;
            i2 = i4;
        }
        arrayList.add(Integer.MAX_VALUE);
        m = new int[arrayList.size()];
        int i5 = 0;
        while (true) {
            int[] iArr = m;
            if (i5 < iArr.length) {
                iArr[i5] = ((Integer) arrayList.get(i5)).intValue();
                i5++;
            } else {
                return;
            }
        }
    }

    public s(c cVar, c cVar2) {
        this.h = cVar;
        this.i = cVar2;
        int size = cVar.size();
        this.j = size;
        this.g = cVar2.size() + size;
        this.k = Math.max(cVar.l(), cVar2.l()) + 1;
    }

    public static o D(c cVar, c cVar2) {
        int size = cVar.size();
        int size2 = cVar2.size();
        byte[] bArr = new byte[(size + size2)];
        cVar.i(bArr, 0, 0, size);
        cVar2.i(bArr, 0, size, size2);
        return new o(bArr);
    }

    @Override // n0.a.a.a.u0.h.c
    public String A(String str) {
        byte[] bArr;
        int i2 = this.g;
        if (i2 == 0) {
            bArr = i.a;
        } else {
            byte[] bArr2 = new byte[i2];
            j(bArr2, 0, 0, i2);
            bArr = bArr2;
        }
        return new String(bArr, str);
    }

    @Override // n0.a.a.a.u0.h.c
    public void C(OutputStream outputStream, int i2, int i3) {
        c cVar;
        int i4 = i2 + i3;
        int i5 = this.j;
        if (i4 <= i5) {
            cVar = this.h;
        } else if (i2 >= i5) {
            cVar = this.i;
            i2 -= i5;
        } else {
            int i6 = i5 - i2;
            this.h.C(outputStream, i2, i6);
            this.i.C(outputStream, 0, i3 - i6);
            return;
        }
        cVar.C(outputStream, i2, i3);
    }

    public boolean equals(Object obj) {
        int z;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.g != cVar.size()) {
            return false;
        }
        if (this.g == 0) {
            return true;
        }
        if (this.l != 0 && (z = cVar.z()) != 0 && this.l != z) {
            return false;
        }
        c cVar2 = new c(this, null);
        o oVar = (o) cVar2.next();
        c cVar3 = new c(cVar, null);
        o oVar2 = (o) cVar3.next();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int length = oVar.g.length - i2;
            int length2 = oVar2.g.length - i3;
            int min = Math.min(length, length2);
            if (!(i2 == 0 ? oVar.D(oVar2, i3, min) : oVar2.D(oVar, i2, min))) {
                return false;
            }
            i4 += min;
            int i5 = this.g;
            if (i4 < i5) {
                if (min == length) {
                    oVar = (o) cVar2.next();
                    i2 = 0;
                } else {
                    i2 += min;
                }
                if (min == length2) {
                    oVar2 = (o) cVar3.next();
                    i3 = 0;
                } else {
                    i3 += min;
                }
            } else if (i4 == i5) {
                return true;
            } else {
                throw new IllegalStateException();
            }
        }
    }

    public int hashCode() {
        int i2 = this.l;
        if (i2 == 0) {
            int i3 = this.g;
            i2 = u(i3, 0, i3);
            if (i2 == 0) {
                i2 = 1;
            }
            this.l = i2;
        }
        return i2;
    }

    /* Return type fixed from 'java.util.Iterator' to match base method */
    @Override // java.lang.Iterable, n0.a.a.a.u0.h.c
    public Iterator<Byte> iterator() {
        return new d(this, null);
    }

    @Override // n0.a.a.a.u0.h.c
    public void j(byte[] bArr, int i2, int i3, int i4) {
        c cVar;
        int i5 = i2 + i4;
        int i6 = this.j;
        if (i5 <= i6) {
            cVar = this.h;
        } else if (i2 >= i6) {
            cVar = this.i;
            i2 -= i6;
        } else {
            int i7 = i6 - i2;
            this.h.j(bArr, i2, i3, i7);
            this.i.j(bArr, 0, i3 + i7, i4 - i7);
            return;
        }
        cVar.j(bArr, i2, i3, i4);
    }

    @Override // n0.a.a.a.u0.h.c
    public int l() {
        return this.k;
    }

    @Override // n0.a.a.a.u0.h.c
    public boolean m() {
        return this.g >= m[this.k];
    }

    @Override // n0.a.a.a.u0.h.c
    public boolean n() {
        int x = this.h.x(0, 0, this.j);
        c cVar = this.i;
        return cVar.x(x, 0, cVar.size()) == 0;
    }

    @Override // n0.a.a.a.u0.h.c
    public c.a p() {
        return new d(this, null);
    }

    @Override // n0.a.a.a.u0.h.c
    public int size() {
        return this.g;
    }

    @Override // n0.a.a.a.u0.h.c
    public int u(int i2, int i3, int i4) {
        int i5 = i3 + i4;
        int i6 = this.j;
        if (i5 <= i6) {
            return this.h.u(i2, i3, i4);
        }
        if (i3 >= i6) {
            return this.i.u(i2, i3 - i6, i4);
        }
        int i7 = i6 - i3;
        return this.i.u(this.h.u(i2, i3, i7), 0, i4 - i7);
    }

    @Override // n0.a.a.a.u0.h.c
    public int x(int i2, int i3, int i4) {
        int i5 = i3 + i4;
        int i6 = this.j;
        if (i5 <= i6) {
            return this.h.x(i2, i3, i4);
        }
        if (i3 >= i6) {
            return this.i.x(i2, i3 - i6, i4);
        }
        int i7 = i6 - i3;
        return this.i.x(this.h.x(i2, i3, i7), 0, i4 - i7);
    }

    @Override // n0.a.a.a.u0.h.c
    public int z() {
        return this.l;
    }
}
