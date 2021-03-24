package a1;

import a1.l0.c;
import a1.y;
import b1.h;
import java.io.File;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import p0.z.c.f;
import p0.z.c.i;

public abstract class e0 {
    public static final a a = new a(null);

    public static final class a {

        /* renamed from: a1.e0$a$a  reason: collision with other inner class name */
        public static final class C0001a extends e0 {
            public final /* synthetic */ File b;
            public final /* synthetic */ y c;

            public C0001a(File file, y yVar) {
                this.b = file;
                this.c = yVar;
            }

            @Override // a1.e0
            public long a() {
                return this.b.length();
            }

            @Override // a1.e0
            public y b() {
                return this.c;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:12:0x0019, code lost:
                r0 = move-exception;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:13:0x001a, code lost:
                o0.k.a.a.y(r1, r4);
             */
            /* JADX WARNING: Code restructure failed: missing block: B:14:0x001d, code lost:
                throw r0;
             */
            @Override // a1.e0
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void c(b1.h r4) {
                /*
                    r3 = this;
                    r0 = 0
                    if (r4 == 0) goto L_0x0024
                    java.io.File r1 = r3.b
                    if (r1 == 0) goto L_0x001e
                    java.io.FileInputStream r2 = new java.io.FileInputStream
                    r2.<init>(r1)
                    b1.z r1 = p0.a.a.a.u0.m.o1.c.l0(r2)
                    r4.n(r1)     // Catch:{ all -> 0x0017 }
                    o0.k.a.a.y(r1, r0)
                    return
                L_0x0017:
                    r4 = move-exception
                    throw r4     // Catch:{ all -> 0x0019 }
                L_0x0019:
                    r0 = move-exception
                    o0.k.a.a.y(r1, r4)
                    throw r0
                L_0x001e:
                    java.lang.String r4 = "$this$source"
                    p0.z.c.i.f(r4)
                    throw r0
                L_0x0024:
                    java.lang.String r4 = "sink"
                    p0.z.c.i.f(r4)
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: a1.e0.a.C0001a.c(b1.h):void");
            }
        }

        public static final class b extends e0 {
            public final /* synthetic */ byte[] b;
            public final /* synthetic */ y c;
            public final /* synthetic */ int d;
            public final /* synthetic */ int e;

            public b(byte[] bArr, y yVar, int i, int i2) {
                this.b = bArr;
                this.c = yVar;
                this.d = i;
                this.e = i2;
            }

            @Override // a1.e0
            public long a() {
                return (long) this.d;
            }

            @Override // a1.e0
            public y b() {
                return this.c;
            }

            @Override // a1.e0
            public void c(h hVar) {
                if (hVar != null) {
                    hVar.e(this.b, this.e, this.d);
                } else {
                    i.f("sink");
                    throw null;
                }
            }
        }

        public a(f fVar) {
        }

        public final e0 a(File file, y yVar) {
            if (file != null) {
                return new C0001a(file, yVar);
            }
            i.f("$this$asRequestBody");
            throw null;
        }

        public final e0 b(String str, y yVar) {
            if (str != null) {
                Charset charset = p0.d0.a.a;
                if (yVar != null) {
                    Pattern pattern = y.d;
                    Charset a = yVar.a(null);
                    if (a == null) {
                        y.a aVar = y.f;
                        yVar = y.a.b(yVar + "; charset=utf-8");
                    } else {
                        charset = a;
                    }
                }
                byte[] bytes = str.getBytes(charset);
                i.b(bytes, "(this as java.lang.String).getBytes(charset)");
                return c(bytes, yVar, 0, bytes.length);
            }
            i.f("$this$toRequestBody");
            throw null;
        }

        public final e0 c(byte[] bArr, y yVar, int i, int i2) {
            if (bArr != null) {
                c.c((long) bArr.length, (long) i, (long) i2);
                return new b(bArr, yVar, i2, i);
            }
            i.f("$this$toRequestBody");
            throw null;
        }
    }

    public long a() {
        return -1;
    }

    public abstract y b();

    public abstract void c(h hVar);
}
