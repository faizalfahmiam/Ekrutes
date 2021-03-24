package o0.d.a.l.w.c;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Objects;

public final class k implements ImageHeaderParser {
    public static final byte[] a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));
    public static final int[] b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public static final class a implements c {
        public final ByteBuffer a;

        public a(ByteBuffer byteBuffer) {
            this.a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // o0.d.a.l.w.c.k.c
        public long b(long j) {
            int min = (int) Math.min((long) this.a.remaining(), j);
            ByteBuffer byteBuffer = this.a;
            byteBuffer.position(byteBuffer.position() + min);
            return (long) min;
        }

        @Override // o0.d.a.l.w.c.k.c
        public int c(byte[] bArr, int i) {
            int min = Math.min(i, this.a.remaining());
            if (min == 0) {
                return -1;
            }
            this.a.get(bArr, 0, min);
            return min;
        }

        @Override // o0.d.a.l.w.c.k.c
        public short d() {
            if (this.a.remaining() >= 1) {
                return (short) (this.a.get() & 255);
            }
            throw new c.a();
        }

        @Override // o0.d.a.l.w.c.k.c
        public int e() {
            return (d() << 8) | d();
        }
    }

    public static final class b {
        public final ByteBuffer a;

        public b(byte[] bArr, int i) {
            this.a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        public short a(int i) {
            if (this.a.remaining() - i >= 2) {
                return this.a.getShort(i);
            }
            return -1;
        }

        public int b(int i) {
            if (this.a.remaining() - i >= 4) {
                return this.a.getInt(i);
            }
            return -1;
        }
    }

    public interface c {

        public static final class a extends IOException {
            public a() {
                super("Unexpectedly reached end of a file");
            }
        }

        long b(long j);

        int c(byte[] bArr, int i);

        short d();

        int e();
    }

    public static final class d implements c {
        public final InputStream a;

        public d(InputStream inputStream) {
            this.a = inputStream;
        }

        @Override // o0.d.a.l.w.c.k.c
        public long b(long j) {
            if (j < 0) {
                return 0;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.a.skip(j2);
                if (skip <= 0) {
                    if (this.a.read() == -1) {
                        break;
                    }
                    skip = 1;
                }
                j2 -= skip;
            }
            return j - j2;
        }

        @Override // o0.d.a.l.w.c.k.c
        public int c(byte[] bArr, int i) {
            int i2 = 0;
            int i3 = 0;
            while (i2 < i && (i3 = this.a.read(bArr, i2, i - i2)) != -1) {
                i2 += i3;
            }
            if (i2 != 0 || i3 != -1) {
                return i2;
            }
            throw new c.a();
        }

        @Override // o0.d.a.l.w.c.k.c
        public short d() {
            int read = this.a.read();
            if (read != -1) {
                return (short) read;
            }
            throw new c.a();
        }

        @Override // o0.d.a.l.w.c.k.c
        public int e() {
            return (d() << 8) | d();
        }
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser.ImageType a(ByteBuffer byteBuffer) {
        Objects.requireNonNull(byteBuffer, "Argument must not be null");
        return d(new a(byteBuffer));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int b(InputStream inputStream, o0.d.a.l.u.c0.b bVar) {
        String str;
        Objects.requireNonNull(inputStream, "Argument must not be null");
        d dVar = new d(inputStream);
        Objects.requireNonNull(bVar, "Argument must not be null");
        try {
            int e = dVar.e();
            if ((e & 65496) == 65496 || e == 19789 || e == 18761) {
                int e2 = e(dVar);
                if (e2 != -1) {
                    byte[] bArr = (byte[]) bVar.e(e2, byte[].class);
                    try {
                        return f(dVar, bArr, e2);
                    } finally {
                        bVar.d(bArr);
                    }
                } else if (!Log.isLoggable("DfltImageHeaderParser", 3)) {
                    return -1;
                } else {
                    str = "Failed to parse exif segment length, or exif segment not found";
                }
            } else if (!Log.isLoggable("DfltImageHeaderParser", 3)) {
                return -1;
            } else {
                str = "Parser doesn't handle magic number: " + e;
            }
            Log.d("DfltImageHeaderParser", str);
            return -1;
        } catch (c.a unused) {
            return -1;
        }
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser.ImageType c(InputStream inputStream) {
        Objects.requireNonNull(inputStream, "Argument must not be null");
        return d(new d(inputStream));
    }

    public final ImageHeaderParser.ImageType d(c cVar) {
        try {
            int e = cVar.e();
            if (e == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int d2 = (e << 8) | cVar.d();
            if (d2 == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int d3 = (d2 << 8) | cVar.d();
            if (d3 == -1991225785) {
                cVar.b(21);
                try {
                    return cVar.d() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (c.a unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            } else if (d3 != 1380533830) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            } else {
                cVar.b(4);
                if (((cVar.e() << 16) | cVar.e()) != 1464156752) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int e2 = (cVar.e() << 16) | cVar.e();
                if ((e2 & -256) != 1448097792) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int i = e2 & 255;
                if (i == 88) {
                    cVar.b(4);
                    return (cVar.d() & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                } else if (i != 76) {
                    return ImageHeaderParser.ImageType.WEBP;
                } else {
                    cVar.b(4);
                    return (cVar.d() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                }
            }
        } catch (c.a unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    public final int e(c cVar) {
        short d2;
        int e;
        long j;
        long b2;
        do {
            short d3 = cVar.d();
            if (d3 != 255) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    o0.b.a.a.a.B("Unknown segmentId=", d3, "DfltImageHeaderParser");
                }
                return -1;
            }
            d2 = cVar.d();
            if (d2 == 218) {
                return -1;
            }
            if (d2 == 217) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            e = cVar.e() - 2;
            if (d2 == 225) {
                return e;
            }
            j = (long) e;
            b2 = cVar.b(j);
        } while (b2 == j);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            StringBuilder u = o0.b.a.a.a.u("Unable to skip enough data, type: ", d2, ", wanted to skip: ", e, ", but actually skipped: ");
            u.append(b2);
            Log.d("DfltImageHeaderParser", u.toString());
        }
        return -1;
    }

    public final int f(c cVar, byte[] bArr, int i) {
        ByteOrder byteOrder;
        String str;
        String str2;
        StringBuilder sb;
        int c2 = cVar.c(bArr, i);
        if (c2 != i) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i + ", actually read: " + c2);
            }
            return -1;
        }
        boolean z = bArr != null && i > a.length;
        if (z) {
            int i2 = 0;
            while (true) {
                byte[] bArr2 = a;
                if (i2 >= bArr2.length) {
                    break;
                } else if (bArr[i2] != bArr2[i2]) {
                    z = false;
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (z) {
            b bVar = new b(bArr, i);
            short a2 = bVar.a(6);
            if (a2 != 18761) {
                if (a2 != 19789 && Log.isLoggable("DfltImageHeaderParser", 3)) {
                    o0.b.a.a.a.B("Unknown endianness = ", a2, "DfltImageHeaderParser");
                }
                byteOrder = ByteOrder.BIG_ENDIAN;
            } else {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
            }
            bVar.a.order(byteOrder);
            int b2 = bVar.b(10) + 6;
            short a3 = bVar.a(b2);
            for (int i3 = 0; i3 < a3; i3++) {
                int i4 = (i3 * 12) + b2 + 2;
                short a4 = bVar.a(i4);
                if (a4 == 274) {
                    short a5 = bVar.a(i4 + 2);
                    if (a5 >= 1 && a5 <= 12) {
                        int b3 = bVar.b(i4 + 4);
                        if (b3 >= 0) {
                            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                StringBuilder u = o0.b.a.a.a.u("Got tagIndex=", i3, " tagType=", a4, " formatCode=");
                                u.append((int) a5);
                                u.append(" componentCount=");
                                u.append(b3);
                                Log.d("DfltImageHeaderParser", u.toString());
                            }
                            int i5 = b3 + b[a5];
                            if (i5 <= 4) {
                                int i6 = i4 + 8;
                                if (i6 < 0 || i6 > bVar.a.remaining()) {
                                    if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                        str = o0.b.a.a.a.d("Illegal tagValueOffset=", i6, " tagType=", a4);
                                        Log.d("DfltImageHeaderParser", str);
                                    }
                                } else if (i5 >= 0 && i5 + i6 <= bVar.a.remaining()) {
                                    return bVar.a(i6);
                                } else {
                                    if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                        str = o0.b.a.a.a.c("Illegal number of bytes for TI tag data tagType=", a4);
                                        Log.d("DfltImageHeaderParser", str);
                                    }
                                }
                            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                sb = new StringBuilder();
                                str2 = "Got byte count > 4, not orientation, continuing, formatCode=";
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            str = "Negative tiff component count";
                            Log.d("DfltImageHeaderParser", str);
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        sb = new StringBuilder();
                        str2 = "Got invalid format code = ";
                    }
                    sb.append(str2);
                    sb.append((int) a5);
                    str = sb.toString();
                    Log.d("DfltImageHeaderParser", str);
                }
            }
            return -1;
        }
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
        }
        return -1;
    }
}
