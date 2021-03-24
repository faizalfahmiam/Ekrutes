package p0.a.a.a.u0.h;

import java.io.OutputStream;
import java.util.NoSuchElementException;
import p0.a.a.a.u0.h.c;

public class o extends c {
    public final byte[] g;
    public int h = 0;

    public class b implements c.a {
        public int f = 0;
        public final int g;

        public b(a aVar) {
            this.g = o.this.g.length;
        }

        @Override // p0.a.a.a.u0.h.c.a
        public byte a() {
            try {
                byte[] bArr = o.this.g;
                int i = this.f;
                this.f = i + 1;
                return bArr[i];
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new NoSuchElementException(e.getMessage());
            }
        }

        public boolean hasNext() {
            return this.f < this.g;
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

    public o(byte[] bArr) {
        this.g = bArr;
    }

    @Override // p0.a.a.a.u0.h.c
    public String A(String str) {
        byte[] bArr = this.g;
        return new String(bArr, 0, bArr.length, str);
    }

    @Override // p0.a.a.a.u0.h.c
    public void C(OutputStream outputStream, int i, int i2) {
        outputStream.write(this.g, E() + i, i2);
    }

    public boolean D(o oVar, int i, int i2) {
        if (i2 > oVar.size()) {
            int size = size();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i2);
            sb.append(size);
            throw new IllegalArgumentException(sb.toString());
        } else if (i + i2 <= oVar.size()) {
            byte[] bArr = this.g;
            byte[] bArr2 = oVar.g;
            int E = E() + i2;
            int E2 = E();
            int E3 = oVar.E() + i;
            while (E2 < E) {
                if (bArr[E2] != bArr2[E3]) {
                    return false;
                }
                E2++;
                E3++;
            }
            return true;
        } else {
            int size2 = oVar.size();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            sb2.append(", ");
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    public int E() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c) || size() != ((c) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof o) {
            return D((o) obj, 0, size());
        }
        if (obj instanceof s) {
            return obj.equals(this);
        }
        String valueOf = String.valueOf(obj.getClass());
        throw new IllegalArgumentException(o0.b.a.a.a.l(new StringBuilder(valueOf.length() + 49), "Has a new type of ByteString been created? Found ", valueOf));
    }

    public int hashCode() {
        int i = this.h;
        if (i == 0) {
            int size = size();
            i = u(size, 0, size);
            if (i == 0) {
                i = 1;
            }
            this.h = i;
        }
        return i;
    }

    @Override // p0.a.a.a.u0.h.c
    public void j(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.g, i, bArr, i2, i3);
    }

    @Override // p0.a.a.a.u0.h.c
    public int l() {
        return 0;
    }

    @Override // p0.a.a.a.u0.h.c
    public boolean m() {
        return true;
    }

    @Override // p0.a.a.a.u0.h.c
    public boolean n() {
        int E = E();
        return o0.k.a.a.T1(this.g, E, size() + E);
    }

    @Override // p0.a.a.a.u0.h.c
    /* renamed from: p */
    public c.a iterator() {
        return new b(null);
    }

    @Override // p0.a.a.a.u0.h.c
    public int size() {
        return this.g.length;
    }

    @Override // p0.a.a.a.u0.h.c
    public int u(int i, int i2, int i3) {
        byte[] bArr = this.g;
        int E = E() + i2;
        for (int i4 = E; i4 < E + i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0051, code lost:
        if (r9[r0] > -65) goto L_0x0024;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x008a, code lost:
        if (r9[r0] > -65) goto L_0x0024;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001e, code lost:
        if (r9[r0] > -65) goto L_0x0024;
     */
    @Override // p0.a.a.a.u0.h.c
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int x(int r8, int r9, int r10) {
        /*
        // Method dump skipped, instructions count: 146
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.h.o.x(int, int, int):int");
    }

    @Override // p0.a.a.a.u0.h.c
    public int z() {
        return this.h;
    }
}
