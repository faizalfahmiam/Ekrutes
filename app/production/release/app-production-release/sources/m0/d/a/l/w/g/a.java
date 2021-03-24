package m0.d.a.l.w.g;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import m0.d.a.k.c;
import m0.d.a.k.d;
import m0.d.a.k.e;
import m0.d.a.l.g;
import m0.d.a.l.o;
import m0.d.a.l.q;
import m0.d.a.l.u.w;
import m0.d.a.r.j;
import s0.x.f;

public class a implements q<ByteBuffer, c> {
    public static final C0043a f = new C0043a();
    public static final b g = new b();
    public final Context a;
    public final List<ImageHeaderParser> b;
    public final b c;
    public final C0043a d;
    public final b e;

    /* renamed from: m0.d.a.l.w.g.a$a  reason: collision with other inner class name */
    public static class C0043a {
    }

    public static class b {
        public final Queue<d> a = new ArrayDeque(0);

        public b() {
            char[] cArr = j.a;
        }

        public synchronized void a(d dVar) {
            dVar.b = null;
            dVar.c = null;
            this.a.offer(dVar);
        }
    }

    public a(Context context, List<ImageHeaderParser> list, m0.d.a.l.u.c0.d dVar, m0.d.a.l.u.c0.b bVar) {
        b bVar2 = g;
        C0043a aVar = f;
        this.a = context.getApplicationContext();
        this.b = list;
        this.d = aVar;
        this.e = new b(dVar, bVar);
        this.c = bVar2;
    }

    public static int d(c cVar, int i, int i2) {
        int min = Math.min(cVar.g / i2, cVar.f / i);
        int max = Math.max(1, min == 0 ? 0 : Integer.highestOneBit(min));
        if (Log.isLoggable("BufferGifDecoder", 2) && max > 1) {
            StringBuilder u = m0.b.a.a.a.u("Downsampling GIF, sampleSize: ", max, ", target dimens: [", i, "x");
            u.append(i2);
            u.append("], actual dimens: [");
            u.append(cVar.f);
            u.append("x");
            u.append(cVar.g);
            u.append("]");
            Log.v("BufferGifDecoder", u.toString());
        }
        return max;
    }

    /* Return type fixed from 'm0.d.a.l.u.w' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, m0.d.a.l.o] */
    @Override // m0.d.a.l.q
    public w<c> a(ByteBuffer byteBuffer, int i, int i2, o oVar) {
        d poll;
        ByteBuffer byteBuffer2 = byteBuffer;
        b bVar = this.c;
        synchronized (bVar) {
            poll = bVar.a.poll();
            if (poll == null) {
                poll = new d();
            }
            poll.b = null;
            Arrays.fill(poll.a, (byte) 0);
            poll.c = new c();
            poll.d = 0;
            ByteBuffer asReadOnlyBuffer = byteBuffer2.asReadOnlyBuffer();
            poll.b = asReadOnlyBuffer;
            asReadOnlyBuffer.position(0);
            poll.b.order(ByteOrder.LITTLE_ENDIAN);
        }
        try {
            return c(byteBuffer2, i, i2, poll, oVar);
        } finally {
            this.c.a(poll);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, m0.d.a.l.o] */
    @Override // m0.d.a.l.q
    public boolean b(ByteBuffer byteBuffer, o oVar) {
        ByteBuffer byteBuffer2 = byteBuffer;
        if (!((Boolean) oVar.c(i.b)).booleanValue()) {
            if ((byteBuffer2 == null ? ImageHeaderParser.ImageType.UNKNOWN : f.e(this.b, new g(byteBuffer2))) == ImageHeaderParser.ImageType.GIF) {
                return true;
            }
        }
        return false;
    }

    public final e c(ByteBuffer byteBuffer, int i, int i2, d dVar, o oVar) {
        int i3 = m0.d.a.r.f.b;
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            c b2 = dVar.b();
            if (b2.c > 0) {
                if (b2.b == 0) {
                    Bitmap.Config config = oVar.c(i.a) == m0.d.a.l.b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                    int d2 = d(b2, i, i2);
                    C0043a aVar = this.d;
                    b bVar = this.e;
                    Objects.requireNonNull(aVar);
                    e eVar = new e(bVar, b2, byteBuffer, d2);
                    eVar.i(config);
                    eVar.k = (eVar.k + 1) % eVar.l.c;
                    Bitmap b3 = eVar.b();
                    if (b3 == null) {
                        if (Log.isLoggable("BufferGifDecoder", 2)) {
                            StringBuilder s = m0.b.a.a.a.s("Decoded GIF from stream in ");
                            s.append(m0.d.a.r.f.a(elapsedRealtimeNanos));
                            Log.v("BufferGifDecoder", s.toString());
                        }
                        return null;
                    }
                    e eVar2 = new e(new c(this.a, eVar, (m0.d.a.l.w.b) m0.d.a.l.w.b.b, i, i2, b3));
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        StringBuilder s2 = m0.b.a.a.a.s("Decoded GIF from stream in ");
                        s2.append(m0.d.a.r.f.a(elapsedRealtimeNanos));
                        Log.v("BufferGifDecoder", s2.toString());
                    }
                    return eVar2;
                }
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                StringBuilder s3 = m0.b.a.a.a.s("Decoded GIF from stream in ");
                s3.append(m0.d.a.r.f.a(elapsedRealtimeNanos));
                Log.v("BufferGifDecoder", s3.toString());
            }
        }
    }
}
