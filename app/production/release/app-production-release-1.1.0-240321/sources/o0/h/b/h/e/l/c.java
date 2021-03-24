package o0.h.b.h.e.l;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

public class c implements Closeable {
    public static final Logger l = Logger.getLogger(c.class.getName());
    public final RandomAccessFile f;
    public int g;
    public int h;
    public b i;
    public b j;
    public final byte[] k = new byte[16];

    public class a implements d {
        public boolean a = true;
        public final /* synthetic */ StringBuilder b;

        public a(c cVar, StringBuilder sb) {
            this.b = sb;
        }

        @Override // o0.h.b.h.e.l.c.d
        public void a(InputStream inputStream, int i) {
            if (this.a) {
                this.a = false;
            } else {
                this.b.append(", ");
            }
            this.b.append(i);
        }
    }

    public static class b {
        public static final b c = new b(0, 0);
        public final int a;
        public final int b;

        public b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(b.class.getSimpleName());
            sb.append("[position = ");
            sb.append(this.a);
            sb.append(", length = ");
            return o0.b.a.a.a.k(sb, this.b, "]");
        }
    }

    public interface d {
        void a(InputStream inputStream, int i);
    }

    /* JADX INFO: finally extract failed */
    public c(File file) {
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(4096);
                randomAccessFile.seek(0);
                byte[] bArr = new byte[16];
                int[] iArr = {4096, 0, 0, 0};
                int i2 = 0;
                for (int i3 = 0; i3 < 4; i3++) {
                    Z(bArr, i2, iArr[i3]);
                    i2 += 4;
                }
                randomAccessFile.write(bArr);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th) {
                randomAccessFile.close();
                throw th;
            }
        }
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rwd");
        this.f = randomAccessFile2;
        randomAccessFile2.seek(0);
        randomAccessFile2.readFully(this.k);
        int D = D(this.k, 0);
        this.g = D;
        if (((long) D) <= randomAccessFile2.length()) {
            this.h = D(this.k, 4);
            int D2 = D(this.k, 8);
            int D3 = D(this.k, 12);
            this.i = u(D2);
            this.j = u(D3);
            return;
        }
        StringBuilder s = o0.b.a.a.a.s("File is truncated. Expected length: ");
        s.append(this.g);
        s.append(", Actual length: ");
        s.append(randomAccessFile2.length());
        throw new IOException(s.toString());
    }

    public static int D(byte[] bArr, int i2) {
        return ((bArr[i2] & 255) << 24) + ((bArr[i2 + 1] & 255) << 16) + ((bArr[i2 + 2] & 255) << 8) + (bArr[i2 + 3] & 255);
    }

    public static void Z(byte[] bArr, int i2, int i3) {
        bArr[i2] = (byte) (i3 >> 24);
        bArr[i2 + 1] = (byte) (i3 >> 16);
        bArr[i2 + 2] = (byte) (i3 >> 8);
        bArr[i2 + 3] = (byte) i3;
    }

    public static int a(c cVar, int i2) {
        int i3 = cVar.g;
        return i2 < i3 ? i2 : (i2 + 16) - i3;
    }

    public synchronized void N() {
        if (l()) {
            throw new NoSuchElementException();
        } else if (this.h == 1) {
            g();
        } else {
            b bVar = this.i;
            int X = X(bVar.a + 4 + bVar.b);
            U(X, this.k, 0, 4);
            int D = D(this.k, 0);
            Y(this.g, this.h - 1, X, this.j.a);
            this.h--;
            this.i = new b(X, D);
        }
    }

    public final void U(int i2, byte[] bArr, int i3, int i4) {
        RandomAccessFile randomAccessFile;
        int i5 = this.g;
        if (i2 >= i5) {
            i2 = (i2 + 16) - i5;
        }
        if (i2 + i4 <= i5) {
            this.f.seek((long) i2);
            randomAccessFile = this.f;
        } else {
            int i6 = i5 - i2;
            this.f.seek((long) i2);
            this.f.readFully(bArr, i3, i6);
            this.f.seek(16);
            randomAccessFile = this.f;
            i3 += i6;
            i4 -= i6;
        }
        randomAccessFile.readFully(bArr, i3, i4);
    }

    public final void V(int i2, byte[] bArr, int i3, int i4) {
        RandomAccessFile randomAccessFile;
        int i5 = this.g;
        if (i2 >= i5) {
            i2 = (i2 + 16) - i5;
        }
        if (i2 + i4 <= i5) {
            this.f.seek((long) i2);
            randomAccessFile = this.f;
        } else {
            int i6 = i5 - i2;
            this.f.seek((long) i2);
            this.f.write(bArr, i3, i6);
            this.f.seek(16);
            randomAccessFile = this.f;
            i3 += i6;
            i4 -= i6;
        }
        randomAccessFile.write(bArr, i3, i4);
    }

    public int W() {
        if (this.h == 0) {
            return 16;
        }
        b bVar = this.j;
        int i2 = bVar.a;
        int i3 = this.i.a;
        return i2 >= i3 ? (i2 - i3) + 4 + bVar.b + 16 : (((i2 + 4) + bVar.b) + this.g) - i3;
    }

    public final int X(int i2) {
        int i3 = this.g;
        return i2 < i3 ? i2 : (i2 + 16) - i3;
    }

    public final void Y(int i2, int i3, int i4, int i5) {
        byte[] bArr = this.k;
        int[] iArr = {i2, i3, i4, i5};
        int i6 = 0;
        for (int i7 = 0; i7 < 4; i7++) {
            Z(bArr, i6, iArr[i7]);
            i6 += 4;
        }
        this.f.seek(0);
        this.f.write(this.k);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f.close();
    }

    public void f(byte[] bArr) {
        int i2;
        int length = bArr.length;
        synchronized (this) {
            if ((0 | length) >= 0) {
                if (length <= bArr.length - 0) {
                    h(length);
                    boolean l2 = l();
                    if (l2) {
                        i2 = 16;
                    } else {
                        b bVar = this.j;
                        i2 = X(bVar.a + 4 + bVar.b);
                    }
                    b bVar2 = new b(i2, length);
                    Z(this.k, 0, length);
                    V(bVar2.a, this.k, 0, 4);
                    V(bVar2.a + 4, bArr, 0, length);
                    Y(this.g, this.h + 1, l2 ? bVar2.a : this.i.a, bVar2.a);
                    this.j = bVar2;
                    this.h++;
                    if (l2) {
                        this.i = bVar2;
                    }
                }
            }
            throw new IndexOutOfBoundsException();
        }
    }

    public synchronized void g() {
        Y(4096, 0, 0, 0);
        this.h = 0;
        b bVar = b.c;
        this.i = bVar;
        this.j = bVar;
        if (this.g > 4096) {
            this.f.setLength((long) 4096);
            this.f.getChannel().force(true);
        }
        this.g = 4096;
    }

    public final void h(int i2) {
        int i3 = i2 + 4;
        int W = this.g - W();
        if (W < i3) {
            int i4 = this.g;
            do {
                W += i4;
                i4 <<= 1;
            } while (W < i3);
            this.f.setLength((long) i4);
            this.f.getChannel().force(true);
            b bVar = this.j;
            int X = X(bVar.a + 4 + bVar.b);
            if (X < this.i.a) {
                FileChannel channel = this.f.getChannel();
                channel.position((long) this.g);
                long j2 = (long) (X - 4);
                if (channel.transferTo(16, j2, channel) != j2) {
                    throw new AssertionError("Copied insufficient number of bytes!");
                }
            }
            int i5 = this.j.a;
            int i6 = this.i.a;
            if (i5 < i6) {
                int i7 = (this.g + i5) - 16;
                Y(i4, this.h, i6, i7);
                this.j = new b(i7, this.j.b);
            } else {
                Y(i4, this.h, i6, i5);
            }
            this.g = i4;
        }
    }

    public synchronized void i(d dVar) {
        int i2 = this.i.a;
        for (int i3 = 0; i3 < this.h; i3++) {
            b u = u(i2);
            dVar.a(new C0089c(u, null), u.b);
            i2 = X(u.a + 4 + u.b);
        }
    }

    public synchronized boolean l() {
        return this.h == 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(c.class.getSimpleName());
        sb.append('[');
        sb.append("fileLength=");
        sb.append(this.g);
        sb.append(", size=");
        sb.append(this.h);
        sb.append(", first=");
        sb.append(this.i);
        sb.append(", last=");
        sb.append(this.j);
        sb.append(", element lengths=[");
        try {
            i(new a(this, sb));
        } catch (IOException e) {
            l.log(Level.WARNING, "read error", (Throwable) e);
        }
        sb.append("]]");
        return sb.toString();
    }

    public final b u(int i2) {
        if (i2 == 0) {
            return b.c;
        }
        this.f.seek((long) i2);
        return new b(i2, this.f.readInt());
    }

    /* renamed from: o0.h.b.h.e.l.c$c  reason: collision with other inner class name */
    public final class C0089c extends InputStream {
        public int f;
        public int g;

        public C0089c(b bVar, a aVar) {
            int i = bVar.a + 4;
            int i2 = c.this.g;
            this.f = i >= i2 ? (i + 16) - i2 : i;
            this.g = bVar.b;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.g == 0) {
                return -1;
            }
            c.this.f.seek((long) this.f);
            int read = c.this.f.read();
            this.f = c.a(c.this, this.f + 1);
            this.g--;
            return read;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            Objects.requireNonNull(bArr, "buffer");
            if ((i | i2) < 0 || i2 > bArr.length - i) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = this.g;
            if (i3 <= 0) {
                return -1;
            }
            if (i2 > i3) {
                i2 = i3;
            }
            c.this.U(this.f, bArr, i, i2);
            this.f = c.a(c.this, this.f + i2);
            this.g -= i2;
            return i2;
        }
    }
}
