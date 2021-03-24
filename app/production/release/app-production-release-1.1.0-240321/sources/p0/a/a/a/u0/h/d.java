package p0.a.a.a.u0.h;

import com.karumi.dexter.R;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

public final class d {
    public final byte[] a = new byte[4096];
    public final boolean b;
    public int c = 0;
    public int d;
    public int e = 0;
    public final InputStream f;
    public int g;
    public int h = 0;
    public int i = Integer.MAX_VALUE;
    public int j;

    public d(InputStream inputStream) {
        this.f = inputStream;
        this.b = false;
    }

    public void a(int i2) {
        if (this.g != i2) {
            throw new j("Protocol message end-group tag did not match expected tag.");
        }
    }

    public int b() {
        int i2 = this.i;
        if (i2 == Integer.MAX_VALUE) {
            return -1;
        }
        return i2 - (this.h + this.e);
    }

    public void c(int i2) {
        this.i = i2;
        p();
    }

    public int d(int i2) {
        if (i2 >= 0) {
            int i3 = this.h + this.e + i2;
            int i4 = this.i;
            if (i3 <= i4) {
                this.i = i3;
                p();
                return i4;
            }
            throw j.d();
        }
        throw j.a();
    }

    public boolean e() {
        return m() != 0;
    }

    public c f() {
        int l = l();
        int i2 = this.c;
        int i3 = this.e;
        if (l > i2 - i3 || l <= 0) {
            return l == 0 ? c.f : new o(i(l));
        }
        byte[] bArr = this.a;
        c cVar = c.f;
        byte[] bArr2 = new byte[l];
        System.arraycopy(bArr, i3, bArr2, 0, l);
        o oVar = new o(bArr2);
        this.e += l;
        return oVar;
    }

    public int g() {
        return l();
    }

    public <T extends p> T h(r<T> rVar, f fVar) {
        int l = l();
        if (this.j < 64) {
            int d2 = d(l);
            this.j++;
            T a2 = rVar.a(this, fVar);
            a(0);
            this.j--;
            this.i = d2;
            p();
            return a2;
        }
        throw j.b();
    }

    public final byte[] i(int i2) {
        if (i2 > 0) {
            int i3 = this.h;
            int i4 = this.e;
            int i5 = i3 + i4 + i2;
            int i6 = this.i;
            if (i5 > i6) {
                s((i6 - i3) - i4);
                throw j.d();
            } else if (i2 < 4096) {
                byte[] bArr = new byte[i2];
                int i7 = this.c - i4;
                System.arraycopy(this.a, i4, bArr, 0, i7);
                int i8 = this.c;
                this.e = i8;
                int i9 = i2 - i7;
                if (i8 - i8 >= i9 || t(i9)) {
                    System.arraycopy(this.a, 0, bArr, i7, i9);
                    this.e = i9;
                    return bArr;
                }
                throw j.d();
            } else {
                int i10 = this.c;
                this.h = i3 + i10;
                this.e = 0;
                this.c = 0;
                int i11 = i10 - i4;
                int i12 = i2 - i11;
                ArrayList arrayList = new ArrayList();
                while (i12 > 0) {
                    int min = Math.min(i12, 4096);
                    byte[] bArr2 = new byte[min];
                    int i13 = 0;
                    while (i13 < min) {
                        InputStream inputStream = this.f;
                        int read = inputStream == null ? -1 : inputStream.read(bArr2, i13, min - i13);
                        if (read != -1) {
                            this.h += read;
                            i13 += read;
                        } else {
                            throw j.d();
                        }
                    }
                    i12 -= min;
                    arrayList.add(bArr2);
                }
                byte[] bArr3 = new byte[i2];
                System.arraycopy(this.a, i4, bArr3, 0, i11);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    byte[] bArr4 = (byte[]) it.next();
                    System.arraycopy(bArr4, 0, bArr3, i11, bArr4.length);
                    i11 += bArr4.length;
                }
                return bArr3;
            }
        } else if (i2 == 0) {
            return i.a;
        } else {
            throw j.a();
        }
    }

    public int j() {
        int i2 = this.e;
        if (this.c - i2 < 4) {
            q(4);
            i2 = this.e;
        }
        byte[] bArr = this.a;
        this.e = i2 + 4;
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    public long k() {
        int i2 = this.e;
        if (this.c - i2 < 8) {
            q(8);
            i2 = this.e;
        }
        byte[] bArr = this.a;
        this.e = i2 + 8;
        return ((((long) bArr[i2 + 7]) & 255) << 56) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x007a, code lost:
        if (r2[r3] < 0) goto L_0x007c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int l() {
        /*
        // Method dump skipped, instructions count: 133
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.h.d.l():int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00b6, code lost:
        if (((long) r2[r0]) < 0) goto L_0x00b8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long m() {
        /*
        // Method dump skipped, instructions count: 194
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.h.d.m():long");
    }

    public long n() {
        long j2 = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            if (this.e == this.c) {
                q(1);
            }
            byte[] bArr = this.a;
            int i3 = this.e;
            this.e = i3 + 1;
            byte b2 = bArr[i3];
            j2 |= ((long) (b2 & Byte.MAX_VALUE)) << i2;
            if ((b2 & 128) == 0) {
                return j2;
            }
        }
        throw new j("CodedInputStream encountered a malformed varint.");
    }

    public int o() {
        boolean z = true;
        if (this.e != this.c || t(1)) {
            z = false;
        }
        if (z) {
            this.g = 0;
            return 0;
        }
        int l = l();
        this.g = l;
        if ((l >>> 3) != 0) {
            return l;
        }
        throw new j("Protocol message contained an invalid tag (zero).");
    }

    public final void p() {
        int i2 = this.c + this.d;
        this.c = i2;
        int i3 = this.h + i2;
        int i4 = this.i;
        if (i3 > i4) {
            int i5 = i3 - i4;
            this.d = i5;
            this.c = i2 - i5;
            return;
        }
        this.d = 0;
    }

    public final void q(int i2) {
        if (!t(i2)) {
            throw j.d();
        }
    }

    public boolean r(int i2, e eVar) {
        int o;
        int i3 = i2 & 7;
        if (i3 == 0) {
            long m = m();
            eVar.y(i2);
            eVar.z(m);
            return true;
        } else if (i3 == 1) {
            long k = k();
            eVar.y(i2);
            eVar.x(k);
            return true;
        } else if (i3 == 2) {
            c f2 = f();
            eVar.y(i2);
            eVar.m(f2);
            return true;
        } else if (i3 == 3) {
            eVar.y(i2);
            do {
                o = o();
                if (o == 0) {
                    break;
                }
            } while (r(o, eVar));
            int i4 = ((i2 >>> 3) << 3) | 4;
            a(i4);
            eVar.y(i4);
            return true;
        } else if (i3 == 4) {
            return false;
        } else {
            if (i3 == 5) {
                int j2 = j();
                eVar.y(i2);
                eVar.w(j2);
                return true;
            }
            throw new j("Protocol message tag had invalid wire type.");
        }
    }

    public void s(int i2) {
        int i3 = this.c;
        int i4 = this.e;
        if (i2 <= i3 - i4 && i2 >= 0) {
            this.e = i4 + i2;
        } else if (i2 >= 0) {
            int i5 = this.h;
            int i6 = i5 + i4 + i2;
            int i7 = this.i;
            if (i6 <= i7) {
                int i8 = i3 - i4;
                this.e = i3;
                while (true) {
                    q(1);
                    int i9 = i2 - i8;
                    int i10 = this.c;
                    if (i9 > i10) {
                        i8 += i10;
                        this.e = i10;
                    } else {
                        this.e = i9;
                        return;
                    }
                }
            } else {
                s((i7 - i5) - i4);
                throw j.d();
            }
        } else {
            throw j.a();
        }
    }

    public final boolean t(int i2) {
        int i3 = this.e;
        int i4 = i3 + i2;
        int i5 = this.c;
        if (i4 > i5) {
            if (this.h + i3 + i2 <= this.i && this.f != null) {
                if (i3 > 0) {
                    if (i5 > i3) {
                        byte[] bArr = this.a;
                        System.arraycopy(bArr, i3, bArr, 0, i5 - i3);
                    }
                    this.h += i3;
                    this.c -= i3;
                    this.e = 0;
                }
                InputStream inputStream = this.f;
                byte[] bArr2 = this.a;
                int i6 = this.c;
                int read = inputStream.read(bArr2, i6, bArr2.length - i6);
                if (read == 0 || read < -1 || read > this.a.length) {
                    StringBuilder sb = new StringBuilder((int) R.styleable.AppCompatTheme_textAppearanceListItemSecondary);
                    sb.append("InputStream#read(byte[]) returned invalid result: ");
                    sb.append(read);
                    sb.append("\nThe InputStream implementation is buggy.");
                    throw new IllegalStateException(sb.toString());
                } else if (read > 0) {
                    this.c += read;
                    if ((this.h + i2) - 67108864 <= 0) {
                        p();
                        if (this.c >= i2) {
                            return true;
                        }
                        return t(i2);
                    }
                    throw new j("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
                }
            }
            return false;
        }
        StringBuilder sb2 = new StringBuilder(77);
        sb2.append("refillBuffer() called when ");
        sb2.append(i2);
        sb2.append(" bytes were already available in buffer");
        throw new IllegalStateException(sb2.toString());
    }
}
