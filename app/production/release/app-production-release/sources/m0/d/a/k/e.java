package m0.d.a.k;

import android.graphics.Bitmap;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import m0.d.a.k.a;
import m0.d.a.l.w.g.b;

public class e implements a {
    public static final String u = "e";
    public int[] a;
    public final int[] b = new int[256];
    public final a.AbstractC0026a c;
    public ByteBuffer d;
    public byte[] e;
    public short[] f;
    public byte[] g;
    public byte[] h;
    public byte[] i;
    public int[] j;
    public int k;
    public c l;
    public Bitmap m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public Boolean s;
    public Bitmap.Config t = Bitmap.Config.ARGB_8888;

    public e(a.AbstractC0026a aVar, c cVar, ByteBuffer byteBuffer, int i2) {
        this.c = aVar;
        this.l = new c();
        synchronized (this) {
            if (i2 > 0) {
                int highestOneBit = Integer.highestOneBit(i2);
                this.o = 0;
                this.l = cVar;
                this.k = -1;
                ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.d = asReadOnlyBuffer;
                asReadOnlyBuffer.position(0);
                this.d.order(ByteOrder.LITTLE_ENDIAN);
                this.n = false;
                Iterator<b> it = cVar.e.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().g == 3) {
                            this.n = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                this.p = highestOneBit;
                int i3 = cVar.f;
                this.r = i3 / highestOneBit;
                int i4 = cVar.g;
                this.q = i4 / highestOneBit;
                this.i = ((b) this.c).a(i3 * i4);
                a.AbstractC0026a aVar2 = this.c;
                int i5 = this.r * this.q;
                m0.d.a.l.u.c0.b bVar = ((b) aVar2).b;
                this.j = bVar == null ? new int[i5] : (int[]) bVar.e(i5, int[].class);
            } else {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i2);
            }
        }
    }

    @Override // m0.d.a.k.a
    public int a() {
        return this.k;
    }

    @Override // m0.d.a.k.a
    public synchronized Bitmap b() {
        if (this.l.c <= 0 || this.k < 0) {
            String str = u;
            if (Log.isLoggable(str, 3)) {
                Log.d(str, "Unable to decode frame, frameCount=" + this.l.c + ", framePointer=" + this.k);
            }
            this.o = 1;
        }
        int i2 = this.o;
        if (i2 != 1) {
            if (i2 != 2) {
                this.o = 0;
                if (this.e == null) {
                    this.e = ((b) this.c).a(255);
                }
                b bVar = this.l.e.get(this.k);
                int i3 = this.k - 1;
                b bVar2 = i3 >= 0 ? this.l.e.get(i3) : null;
                int[] iArr = bVar.k;
                if (iArr == null) {
                    iArr = this.l.a;
                }
                this.a = iArr;
                if (iArr == null) {
                    String str2 = u;
                    if (Log.isLoggable(str2, 3)) {
                        Log.d(str2, "No valid color table found for frame #" + this.k);
                    }
                    this.o = 1;
                    return null;
                }
                if (bVar.f) {
                    System.arraycopy(iArr, 0, this.b, 0, iArr.length);
                    int[] iArr2 = this.b;
                    this.a = iArr2;
                    iArr2[bVar.h] = 0;
                    if (bVar.g == 2 && this.k == 0) {
                        this.s = Boolean.TRUE;
                    }
                }
                return j(bVar, bVar2);
            }
        }
        String str3 = u;
        if (Log.isLoggable(str3, 3)) {
            Log.d(str3, "Unable to decode frame, status=" + this.o);
        }
        return null;
    }

    @Override // m0.d.a.k.a
    public void c() {
        this.k = (this.k + 1) % this.l.c;
    }

    @Override // m0.d.a.k.a
    public void clear() {
        m0.d.a.l.u.c0.b bVar;
        m0.d.a.l.u.c0.b bVar2;
        m0.d.a.l.u.c0.b bVar3;
        this.l = null;
        byte[] bArr = this.i;
        if (!(bArr == null || (bVar3 = ((b) this.c).b) == null)) {
            bVar3.d(bArr);
        }
        int[] iArr = this.j;
        if (!(iArr == null || (bVar2 = ((b) this.c).b) == null)) {
            bVar2.d(iArr);
        }
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            ((b) this.c).a.e(bitmap);
        }
        this.m = null;
        this.d = null;
        this.s = null;
        byte[] bArr2 = this.e;
        if (bArr2 != null && (bVar = ((b) this.c).b) != null) {
            bVar.d(bArr2);
        }
    }

    @Override // m0.d.a.k.a
    public int d() {
        return this.l.c;
    }

    @Override // m0.d.a.k.a
    public int e() {
        int i2;
        c cVar = this.l;
        int i3 = cVar.c;
        if (i3 <= 0 || (i2 = this.k) < 0) {
            return 0;
        }
        if (i2 < 0 || i2 >= i3) {
            return -1;
        }
        return cVar.e.get(i2).i;
    }

    @Override // m0.d.a.k.a
    public int f() {
        return (this.j.length * 4) + this.d.limit() + this.i.length;
    }

    @Override // m0.d.a.k.a
    public ByteBuffer g() {
        return this.d;
    }

    public final Bitmap h() {
        Boolean bool = this.s;
        Bitmap.Config config = (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.t;
        Bitmap c2 = ((b) this.c).a.c(this.r, this.q, config);
        c2.setHasAlpha(true);
        return c2;
    }

    public void i(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0045, code lost:
        if (r3.j == r36.h) goto L_0x0047;
     */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0060  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap j(m0.d.a.k.b r36, m0.d.a.k.b r37) {
        /*
        // Method dump skipped, instructions count: 1079
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.d.a.k.e.j(m0.d.a.k.b, m0.d.a.k.b):android.graphics.Bitmap");
    }
}
