package n0.a.a.a.u0.h;

import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import n0.a.a.a.u0.h.s;

public abstract class c implements Iterable<Byte> {
    public static final c f = new o(new byte[0]);

    public interface a extends Iterator<Byte> {
        byte a();
    }

    public static final class b extends OutputStream {
        public static final byte[] k = new byte[0];
        public final int f;
        public final ArrayList<c> g;
        public int h;
        public byte[] i;
        public int j;

        public b(int i2) {
            if (i2 >= 0) {
                this.f = i2;
                this.g = new ArrayList<>();
                this.i = new byte[i2];
                return;
            }
            throw new IllegalArgumentException("Buffer size < 0");
        }

        public final void a(int i2) {
            this.g.add(new o(this.i));
            int length = this.h + this.i.length;
            this.h = length;
            this.i = new byte[Math.max(this.f, Math.max(i2, length >>> 1))];
            this.j = 0;
        }

        public final void f() {
            int i2 = this.j;
            byte[] bArr = this.i;
            if (i2 >= bArr.length) {
                this.g.add(new o(this.i));
                this.i = k;
            } else if (i2 > 0) {
                byte[] bArr2 = new byte[i2];
                System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i2));
                this.g.add(new o(bArr2));
            }
            this.h += this.j;
            this.j = 0;
        }

        public synchronized c g() {
            ArrayList<c> arrayList;
            f();
            arrayList = this.g;
            if (!(arrayList instanceof Collection)) {
                ArrayList<c> arrayList2 = new ArrayList<>();
                Iterator<T> it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(it.next());
                }
                arrayList = arrayList2;
            }
            return arrayList.isEmpty() ? c.f : c.f(arrayList.iterator(), arrayList.size());
        }

        public String toString() {
            int i2;
            Object[] objArr = new Object[2];
            objArr[0] = Integer.toHexString(System.identityHashCode(this));
            synchronized (this) {
                i2 = this.h + this.j;
            }
            objArr[1] = Integer.valueOf(i2);
            return String.format("<ByteString.Output@%s size=%d>", objArr);
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i2) {
            if (this.j == this.i.length) {
                a(1);
            }
            byte[] bArr = this.i;
            int i3 = this.j;
            this.j = i3 + 1;
            bArr[i3] = (byte) i2;
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i2, int i3) {
            byte[] bArr2 = this.i;
            int length = bArr2.length;
            int i4 = this.j;
            if (i3 <= length - i4) {
                System.arraycopy(bArr, i2, bArr2, i4, i3);
                this.j += i3;
            } else {
                int length2 = bArr2.length - i4;
                System.arraycopy(bArr, i2, bArr2, i4, length2);
                int i5 = i3 - length2;
                a(i5);
                System.arraycopy(bArr, i2 + length2, this.i, 0, i5);
                this.j = i5;
            }
        }
    }

    public static c f(Iterator<c> it, int i) {
        if (i == 1) {
            return it.next();
        }
        int i2 = i >>> 1;
        return f(it, i2).g(f(it, i - i2));
    }

    public static c h(String str) {
        try {
            return new o(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported?", e);
        }
    }

    public static b t() {
        return new b(128);
    }

    public abstract String A(String str);

    public String B() {
        try {
            return A("UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported?", e);
        }
    }

    public abstract void C(OutputStream outputStream, int i, int i2);

    public c g(c cVar) {
        int size = size();
        int size2 = cVar.size();
        if (((long) size) + ((long) size2) < 2147483647L) {
            int[] iArr = s.m;
            s sVar = this instanceof s ? (s) this : null;
            if (cVar.size() == 0) {
                return this;
            }
            if (size() == 0) {
                return cVar;
            }
            int size3 = cVar.size() + size();
            if (size3 < 128) {
                return s.D(this, cVar);
            }
            if (sVar != null) {
                if (cVar.size() + sVar.i.size() < 128) {
                    return new s(sVar.h, s.D(sVar.i, cVar));
                }
            }
            if (sVar == null || sVar.h.l() <= sVar.i.l() || sVar.k <= cVar.l()) {
                if (size3 >= s.m[Math.max(l(), cVar.l()) + 1]) {
                    return new s(this, cVar);
                }
                s.b bVar = new s.b(null);
                bVar.a(this);
                bVar.a(cVar);
                c pop = bVar.a.pop();
                while (!bVar.a.isEmpty()) {
                    pop = new s(bVar.a.pop(), pop);
                }
                return pop;
            }
            return new s(sVar.h, new s(sVar.i, cVar));
        }
        StringBuilder sb = new StringBuilder(53);
        sb.append("ByteString would be too long: ");
        sb.append(size);
        sb.append("+");
        sb.append(size2);
        throw new IllegalArgumentException(sb.toString());
    }

    public void i(byte[] bArr, int i, int i2, int i3) {
        if (i < 0) {
            throw new IndexOutOfBoundsException(m0.b.a.a.a.G(30, "Source offset < 0: ", i));
        } else if (i2 < 0) {
            throw new IndexOutOfBoundsException(m0.b.a.a.a.G(30, "Target offset < 0: ", i2));
        } else if (i3 >= 0) {
            int i4 = i + i3;
            if (i4 <= size()) {
                int i5 = i2 + i3;
                if (i5 > bArr.length) {
                    throw new IndexOutOfBoundsException(m0.b.a.a.a.G(34, "Target end offset < 0: ", i5));
                } else if (i3 > 0) {
                    j(bArr, i, i2, i3);
                }
            } else {
                throw new IndexOutOfBoundsException(m0.b.a.a.a.G(34, "Source end offset < 0: ", i4));
            }
        } else {
            throw new IndexOutOfBoundsException(m0.b.a.a.a.G(23, "Length < 0: ", i3));
        }
    }

    public abstract void j(byte[] bArr, int i, int i2, int i3);

    public abstract int l();

    public abstract boolean m();

    public abstract boolean n();

    /* renamed from: p */
    public abstract a iterator();

    public abstract int size();

    public String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    public abstract int u(int i, int i2, int i3);

    public abstract int x(int i, int i2, int i3);

    public abstract int z();
}
