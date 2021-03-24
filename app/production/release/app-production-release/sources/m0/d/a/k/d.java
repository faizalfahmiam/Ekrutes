package m0.d.a.k;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.Objects;
import m0.b.a.a.a;

public class d {
    public final byte[] a = new byte[256];
    public ByteBuffer b;
    public c c;
    public int d = 0;

    public final boolean a() {
        return this.c.b != 0;
    }

    public c b() {
        if (this.b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        } else if (a()) {
            return this.c;
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 6; i++) {
                sb.append((char) c());
            }
            if (!sb.toString().startsWith("GIF")) {
                this.c.b = 1;
            } else {
                this.c.f = f();
                this.c.g = f();
                int c2 = c();
                c cVar = this.c;
                cVar.h = (c2 & 128) != 0;
                cVar.i = (int) Math.pow(2.0d, (double) ((c2 & 7) + 1));
                this.c.j = c();
                c cVar2 = this.c;
                c();
                Objects.requireNonNull(cVar2);
                if (this.c.h && !a()) {
                    c cVar3 = this.c;
                    cVar3.a = e(cVar3.i);
                    c cVar4 = this.c;
                    cVar4.k = cVar4.a[cVar4.j];
                }
            }
            if (!a()) {
                boolean z = false;
                while (!z && !a() && this.c.c <= Integer.MAX_VALUE) {
                    int c3 = c();
                    if (c3 == 33) {
                        int c4 = c();
                        if (c4 != 1) {
                            if (c4 != 249) {
                                if (c4 != 254 && c4 == 255) {
                                    d();
                                    StringBuilder sb2 = new StringBuilder();
                                    for (int i2 = 0; i2 < 11; i2++) {
                                        sb2.append((char) this.a[i2]);
                                    }
                                    if (sb2.toString().equals("NETSCAPE2.0")) {
                                        do {
                                            d();
                                            byte[] bArr = this.a;
                                            if (bArr[0] == 1) {
                                                byte b2 = bArr[1];
                                                byte b3 = bArr[2];
                                                Objects.requireNonNull(this.c);
                                            }
                                            if (this.d <= 0) {
                                                break;
                                            }
                                        } while (!a());
                                    }
                                }
                            } else {
                                this.c.d = new b();
                                c();
                                int c5 = c();
                                b bVar = this.c.d;
                                int i3 = (c5 & 28) >> 2;
                                bVar.g = i3;
                                if (i3 == 0) {
                                    bVar.g = 1;
                                }
                                bVar.f = (c5 & 1) != 0;
                                int f = f();
                                if (f < 2) {
                                    f = 10;
                                }
                                b bVar2 = this.c.d;
                                bVar2.i = f * 10;
                                bVar2.h = c();
                                c();
                            }
                        }
                        g();
                    } else if (c3 == 44) {
                        c cVar5 = this.c;
                        if (cVar5.d == null) {
                            cVar5.d = new b();
                        }
                        cVar5.d.a = f();
                        this.c.d.b = f();
                        this.c.d.c = f();
                        this.c.d.d = f();
                        int c6 = c();
                        boolean z2 = (c6 & 128) != 0;
                        int pow = (int) Math.pow(2.0d, (double) ((c6 & 7) + 1));
                        b bVar3 = this.c.d;
                        bVar3.e = (c6 & 64) != 0;
                        if (z2) {
                            bVar3.k = e(pow);
                        } else {
                            bVar3.k = null;
                        }
                        this.c.d.j = this.b.position();
                        c();
                        g();
                        if (!a()) {
                            c cVar6 = this.c;
                            cVar6.c++;
                            cVar6.e.add(cVar6.d);
                        }
                    } else if (c3 != 59) {
                        this.c.b = 1;
                    } else {
                        z = true;
                    }
                }
                c cVar7 = this.c;
                if (cVar7.c < 0) {
                    cVar7.b = 1;
                }
            }
            return this.c;
        }
    }

    public final int c() {
        try {
            return this.b.get() & 255;
        } catch (Exception unused) {
            this.c.b = 1;
            return 0;
        }
    }

    public final void d() {
        int c2 = c();
        this.d = c2;
        if (c2 > 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                try {
                    int i3 = this.d;
                    if (i < i3) {
                        i2 = i3 - i;
                        this.b.get(this.a, i, i2);
                        i += i2;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    if (Log.isLoggable("GifHeaderParser", 3)) {
                        StringBuilder u = a.u("Error Reading Block n: ", i, " count: ", i2, " blockSize: ");
                        u.append(this.d);
                        Log.d("GifHeaderParser", u.toString(), e);
                    }
                    this.c.b = 1;
                    return;
                }
            }
        }
    }

    public final int[] e(int i) {
        byte[] bArr = new byte[(i * 3)];
        int[] iArr = null;
        try {
            this.b.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = i3 + 1;
                int i5 = i4 + 1;
                int i6 = i5 + 1;
                int i7 = i2 + 1;
                iArr[i2] = ((bArr[i3] & 255) << 16) | -16777216 | ((bArr[i4] & 255) << 8) | (bArr[i5] & 255);
                i3 = i6;
                i2 = i7;
            }
        } catch (BufferUnderflowException e) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e);
            }
            this.c.b = 1;
        }
        return iArr;
    }

    public final int f() {
        return this.b.getShort();
    }

    public final void g() {
        int c2;
        do {
            c2 = c();
            this.b.position(Math.min(this.b.position() + c2, this.b.limit()));
        } while (c2 > 0);
    }
}
