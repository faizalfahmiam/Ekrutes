package m0.k.a.l;

import java.io.InputStream;
import java.nio.charset.Charset;

public class b {
    public static final byte[] b = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));
    public static final int[] c = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};
    public final a a;

    public interface a {
    }

    /* renamed from: m0.k.a.l.b$b  reason: collision with other inner class name */
    public static class C0107b implements a {
        public final InputStream a;

        public C0107b(InputStream inputStream) {
            this.a = inputStream;
        }

        public int a() {
            return ((this.a.read() << 8) & 65280) | (this.a.read() & 255);
        }
    }

    public b(InputStream inputStream) {
        this.a = new C0107b(inputStream);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00c2, code lost:
        android.util.Log.d("ImageHeaderParser", r1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int a() {
        /*
        // Method dump skipped, instructions count: 540
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.k.a.l.b.a():int");
    }
}
