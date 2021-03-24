package p0.a.a.a.u0.h;

import java.io.FilterInputStream;
import java.io.InputStream;
import p0.a.a.a.u0.h.p;

public abstract class a implements p {

    /* renamed from: p0.a.a.a.u0.h.a$a  reason: collision with other inner class name */
    public static abstract class AbstractC0180a<BuilderType extends AbstractC0180a> implements p.a {

        /* renamed from: p0.a.a.a.u0.h.a$a$a  reason: collision with other inner class name */
        public static final class C0181a extends FilterInputStream {
            public int f;

            public C0181a(InputStream inputStream, int i) {
                super(inputStream);
                this.f = i;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() {
                return Math.min(super.available(), this.f);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() {
                if (this.f <= 0) {
                    return -1;
                }
                int read = super.read();
                if (read >= 0) {
                    this.f--;
                }
                return read;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i, int i2) {
                int i3 = this.f;
                if (i3 <= 0) {
                    return -1;
                }
                int read = super.read(bArr, i, Math.min(i2, i3));
                if (read >= 0) {
                    this.f -= read;
                }
                return read;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j) {
                long skip = super.skip(Math.min(j, (long) this.f));
                if (skip >= 0) {
                    this.f = (int) (((long) this.f) - skip);
                }
                return skip;
            }
        }

        /* renamed from: m */
        public abstract BuilderType D(d dVar, f fVar);
    }
}
