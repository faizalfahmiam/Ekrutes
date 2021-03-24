package m0.d.a.l.w.c;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import m0.d.a.l.n;
import m0.d.a.l.o;
import m0.d.a.l.p;
import m0.d.a.l.u.c0.d;
import m0.d.a.l.u.w;
import m0.d.a.l.w.c.s;
import m0.d.a.r.j;

public final class m {
    public static final n<m0.d.a.l.b> f = n.a("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", m0.d.a.l.b.PREFER_ARGB_8888);
    public static final n<p> g = n.a("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", p.SRGB);
    public static final n<Boolean> h;
    public static final n<Boolean> i;
    public static final Set<String> j = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
    public static final b k = new a();
    public static final Set<ImageHeaderParser.ImageType> l = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
    public static final Queue<BitmapFactory.Options> m = new ArrayDeque(0);
    public final d a;
    public final DisplayMetrics b;
    public final m0.d.a.l.u.c0.b c;
    public final List<ImageHeaderParser> d;
    public final r e = r.a();

    public class a implements b {
        @Override // m0.d.a.l.w.c.m.b
        public void a(d dVar, Bitmap bitmap) {
        }

        @Override // m0.d.a.l.w.c.m.b
        public void b() {
        }
    }

    public interface b {
        void a(d dVar, Bitmap bitmap);

        void b();
    }

    static {
        n<l> nVar = l.f;
        Boolean bool = Boolean.FALSE;
        h = n.a("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        i = n.a("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        char[] cArr = j.a;
    }

    public m(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, d dVar, m0.d.a.l.u.c0.b bVar) {
        this.d = list;
        Objects.requireNonNull(displayMetrics, "Argument must not be null");
        this.b = displayMetrics;
        Objects.requireNonNull(dVar, "Argument must not be null");
        this.a = dVar;
        Objects.requireNonNull(bVar, "Argument must not be null");
        this.c = bVar;
    }

    public static Bitmap d(s sVar, BitmapFactory.Options options, b bVar, d dVar) {
        if (!options.inJustDecodeBounds) {
            bVar.b();
            sVar.b();
        }
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        String str = options.outMimeType;
        Lock lock = z.d;
        lock.lock();
        try {
            Bitmap a2 = sVar.a(options);
            lock.unlock();
            return a2;
        } catch (IllegalArgumentException e2) {
            IOException i4 = i(e2, i2, i3, str, options);
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", i4);
            }
            Bitmap bitmap = options.inBitmap;
            if (bitmap != null) {
                try {
                    dVar.e(bitmap);
                    options.inBitmap = null;
                    Bitmap d2 = d(sVar, options, bVar, dVar);
                    z.d.unlock();
                    return d2;
                } catch (IOException unused) {
                    throw i4;
                }
            } else {
                throw i4;
            }
        } catch (Throwable th) {
            z.d.unlock();
            throw th;
        }
    }

    @TargetApi(19)
    public static String e(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        StringBuilder s = m0.b.a.a.a.s(" (");
        s.append(bitmap.getAllocationByteCount());
        s.append(")");
        String sb = s.toString();
        StringBuilder s2 = m0.b.a.a.a.s("[");
        s2.append(bitmap.getWidth());
        s2.append("x");
        s2.append(bitmap.getHeight());
        s2.append("] ");
        s2.append(bitmap.getConfig());
        s2.append(sb);
        return s2.toString();
    }

    public static int f(double d2) {
        if (d2 > 1.0d) {
            d2 = 1.0d / d2;
        }
        return (int) Math.round(d2 * 2.147483647E9d);
    }

    public static int[] g(s sVar, BitmapFactory.Options options, b bVar, d dVar) {
        options.inJustDecodeBounds = true;
        d(sVar, options, bVar, dVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    public static boolean h(int i2) {
        return i2 == 90 || i2 == 270;
    }

    public static IOException i(IllegalArgumentException illegalArgumentException, int i2, int i3, String str, BitmapFactory.Options options) {
        StringBuilder u = m0.b.a.a.a.u("Exception decoding bitmap, outWidth: ", i2, ", outHeight: ", i3, ", outMimeType: ");
        u.append(str);
        u.append(", inBitmap: ");
        u.append(e(options.inBitmap));
        return new IOException(u.toString(), illegalArgumentException);
    }

    public static void j(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public static int k(double d2) {
        return (int) (d2 + 0.5d);
    }

    public final w<Bitmap> a(s sVar, int i2, int i3, o oVar, b bVar) {
        Queue<BitmapFactory.Options> queue;
        BitmapFactory.Options poll;
        byte[] bArr = (byte[]) this.c.e(65536, byte[].class);
        synchronized (m.class) {
            queue = m;
            synchronized (queue) {
                poll = queue.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                j(poll);
            }
        }
        poll.inTempStorage = bArr;
        m0.d.a.l.b bVar2 = (m0.d.a.l.b) oVar.c(f);
        p pVar = (p) oVar.c(g);
        l lVar = (l) oVar.c(l.f);
        boolean booleanValue = ((Boolean) oVar.c(h)).booleanValue();
        n<Boolean> nVar = i;
        try {
            e e2 = e.e(c(sVar, poll, lVar, bVar2, pVar, oVar.c(nVar) != null && ((Boolean) oVar.c(nVar)).booleanValue(), i2, i3, booleanValue, bVar), this.a);
            j(poll);
            synchronized (queue) {
                queue.offer(poll);
            }
            this.c.d(bArr);
            return e2;
        } catch (Throwable th) {
            j(poll);
            Queue<BitmapFactory.Options> queue2 = m;
            synchronized (queue2) {
                queue2.offer(poll);
                this.c.d(bArr);
                throw th;
            }
        }
    }

    public w<Bitmap> b(InputStream inputStream, int i2, int i3, o oVar, b bVar) {
        return a(new s.a(inputStream, this.d, this.c), i2, i3, oVar, bVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:162:0x03e1, code lost:
        if (r8 >= 26) goto L_0x03e3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x02d1  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x02da  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x02dc  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x0339  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x033f  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x0367  */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x03c9  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x03e1  */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x03ff  */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x0483  */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x0514 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap c(m0.d.a.l.w.c.s r32, android.graphics.BitmapFactory.Options r33, m0.d.a.l.w.c.l r34, m0.d.a.l.b r35, m0.d.a.l.p r36, boolean r37, int r38, int r39, boolean r40, m0.d.a.l.w.c.m.b r41) {
        /*
        // Method dump skipped, instructions count: 1372
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.d.a.l.w.c.m.c(m0.d.a.l.w.c.s, android.graphics.BitmapFactory$Options, m0.d.a.l.w.c.l, m0.d.a.l.b, m0.d.a.l.p, boolean, int, int, boolean, m0.d.a.l.w.c.m$b):android.graphics.Bitmap");
    }
}
