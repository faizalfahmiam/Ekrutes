package y0;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import n0.z.c.f;
import y0.l0.c;
import z0.i;

public abstract class h0 implements Closeable {
    public static final b g = new b(null);
    public Reader f;

    public static final class a extends Reader {
        public boolean f;
        public Reader g;
        public final i h;
        public final Charset i;

        public a(i iVar, Charset charset) {
            if (iVar == null) {
                n0.z.c.i.f("source");
                throw null;
            } else if (charset != null) {
                this.h = iVar;
                this.i = charset;
            } else {
                n0.z.c.i.f("charset");
                throw null;
            }
        }

        @Override // java.io.Closeable, java.io.Reader, java.lang.AutoCloseable
        public void close() {
            this.f = true;
            Reader reader = this.g;
            if (reader != null) {
                reader.close();
            } else {
                this.h.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i2, int i3) {
            if (cArr == null) {
                n0.z.c.i.f("cbuf");
                throw null;
            } else if (!this.f) {
                Reader reader = this.g;
                if (reader == null) {
                    reader = new InputStreamReader(this.h.S(), c.r(this.h, this.i));
                    this.g = reader;
                }
                return reader.read(cArr, i2, i3);
            } else {
                throw new IOException("Stream closed");
            }
        }
    }

    public static final class b {
        public b(f fVar) {
        }
    }

    public abstract long a();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        c.d(g());
    }

    public abstract y f();

    public abstract i g();

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0024, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0025, code lost:
        m0.k.a.a.y(r0, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0028, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String h() {
        /*
            r3 = this;
            z0.i r0 = r3.g()
            y0.y r1 = r3.f()     // Catch:{ all -> 0x0022 }
            if (r1 == 0) goto L_0x0013
            java.nio.charset.Charset r2 = n0.d0.a.a     // Catch:{ all -> 0x0022 }
            java.nio.charset.Charset r1 = r1.a(r2)     // Catch:{ all -> 0x0022 }
            if (r1 == 0) goto L_0x0013
            goto L_0x0015
        L_0x0013:
            java.nio.charset.Charset r1 = n0.d0.a.a     // Catch:{ all -> 0x0022 }
        L_0x0015:
            java.nio.charset.Charset r1 = y0.l0.c.r(r0, r1)     // Catch:{ all -> 0x0022 }
            java.lang.String r1 = r0.R(r1)     // Catch:{ all -> 0x0022 }
            r2 = 0
            m0.k.a.a.y(r0, r2)
            return r1
        L_0x0022:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0024 }
        L_0x0024:
            r2 = move-exception
            m0.k.a.a.y(r0, r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.h0.h():java.lang.String");
    }
}
