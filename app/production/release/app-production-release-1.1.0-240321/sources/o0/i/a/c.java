package o0.i.a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Handler;
import b1.t;
import b1.z;
import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import o0.i.a.r;
import o0.i.a.t;
import o0.i.a.y;

public class c implements Runnable {
    public static final AtomicInteger A = new AtomicInteger();
    public static final y B = new b();
    public static final Object y = new Object();
    public static final ThreadLocal<StringBuilder> z = new a();
    public final int f = A.incrementAndGet();
    public final t g;
    public final i h;
    public final d i;
    public final a0 j;
    public final String k;
    public final w l;
    public final int m;
    public int n;
    public final y o;
    public a p;
    public List<a> q;
    public Bitmap r;
    public Future<?> s;
    public t.d t;
    public Exception u;
    public int v;
    public int w;
    public t.e x;

    public static class a extends ThreadLocal<StringBuilder> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public StringBuilder initialValue() {
            return new StringBuilder("Picasso-");
        }
    }

    public static class b extends y {
        @Override // o0.i.a.y
        public boolean c(w wVar) {
            return true;
        }

        @Override // o0.i.a.y
        public y.a f(w wVar, int i) {
            throw new IllegalStateException("Unrecognized type of request: " + wVar);
        }
    }

    /* renamed from: o0.i.a.c$c  reason: collision with other inner class name */
    public static class RunnableC0117c implements Runnable {
        public final /* synthetic */ c0 f;
        public final /* synthetic */ RuntimeException g;

        public RunnableC0117c(c0 c0Var, RuntimeException runtimeException) {
            this.f = c0Var;
            this.g = runtimeException;
        }

        public void run() {
            StringBuilder s = o0.b.a.a.a.s("Transformation ");
            s.append(this.f.b());
            s.append(" crashed with exception.");
            throw new RuntimeException(s.toString(), this.g);
        }
    }

    public static class d implements Runnable {
        public final /* synthetic */ StringBuilder f;

        public d(StringBuilder sb) {
            this.f = sb;
        }

        public void run() {
            throw new NullPointerException(this.f.toString());
        }
    }

    public static class e implements Runnable {
        public final /* synthetic */ c0 f;

        public e(c0 c0Var) {
            this.f = c0Var;
        }

        public void run() {
            StringBuilder s = o0.b.a.a.a.s("Transformation ");
            s.append(this.f.b());
            s.append(" returned input Bitmap but recycled it.");
            throw new IllegalStateException(s.toString());
        }
    }

    public static class f implements Runnable {
        public final /* synthetic */ c0 f;

        public f(c0 c0Var) {
            this.f = c0Var;
        }

        public void run() {
            StringBuilder s = o0.b.a.a.a.s("Transformation ");
            s.append(this.f.b());
            s.append(" mutated input Bitmap but failed to recycle the original.");
            throw new IllegalStateException(s.toString());
        }
    }

    public c(t tVar, i iVar, d dVar, a0 a0Var, a aVar, y yVar) {
        this.g = tVar;
        this.h = iVar;
        this.i = dVar;
        this.j = a0Var;
        this.p = aVar;
        this.k = aVar.i;
        w wVar = aVar.b;
        this.l = wVar;
        this.x = wVar.r;
        this.m = aVar.e;
        this.n = aVar.f;
        this.o = yVar;
        this.w = yVar.e();
    }

    public static Bitmap a(List<c0> list, Bitmap bitmap) {
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            c0 c0Var = list.get(i2);
            try {
                Bitmap a2 = c0Var.a(bitmap);
                if (a2 == null) {
                    StringBuilder s2 = o0.b.a.a.a.s("Transformation ");
                    s2.append(c0Var.b());
                    s2.append(" returned null after ");
                    s2.append(i2);
                    s2.append(" previous transformation(s).\n\nTransformation list:\n");
                    for (c0 c0Var2 : list) {
                        s2.append(c0Var2.b());
                        s2.append('\n');
                    }
                    t.o.post(new d(s2));
                    return null;
                } else if (a2 == bitmap && bitmap.isRecycled()) {
                    t.o.post(new e(c0Var));
                    return null;
                } else if (a2 == bitmap || bitmap.isRecycled()) {
                    i2++;
                    bitmap = a2;
                } else {
                    t.o.post(new f(c0Var));
                    return null;
                }
            } catch (RuntimeException e2) {
                t.o.post(new RunnableC0117c(c0Var, e2));
                return null;
            }
        }
        return bitmap;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: o0.i.a.o */
    /* JADX WARN: Multi-variable type inference failed */
    public static Bitmap c(z zVar, w wVar) {
        b1.t tVar = (b1.t) p0.a.a.a.u0.m.o1.c.l(zVar);
        boolean z2 = tVar.f(0, e0.b) && tVar.f(8, e0.c);
        boolean z3 = wVar.p;
        BitmapFactory.Options d2 = y.d(wVar);
        boolean z4 = d2 != null && d2.inJustDecodeBounds;
        if (!z2) {
            t.a aVar = new t.a(tVar);
            if (z4) {
                o oVar = new o(aVar);
                oVar.k = false;
                long j2 = oVar.g + ((long) 1024);
                if (oVar.i < j2) {
                    oVar.f(j2);
                }
                long j3 = oVar.g;
                BitmapFactory.decodeStream(oVar, null, d2);
                y.b(wVar.f, wVar.g, d2, wVar);
                oVar.a(j3);
                oVar.k = true;
                aVar = oVar;
            }
            Bitmap decodeStream = BitmapFactory.decodeStream(aVar, null, d2);
            if (decodeStream != null) {
                return decodeStream;
            }
            throw new IOException("Failed to decode stream.");
        }
        tVar.f.n(tVar.h);
        byte[] a0 = tVar.f.a0();
        if (z4) {
            BitmapFactory.decodeByteArray(a0, 0, a0.length, d2);
            y.b(wVar.f, wVar.g, d2, wVar);
        }
        return BitmapFactory.decodeByteArray(a0, 0, a0.length, d2);
    }

    public static boolean f(boolean z2, int i2, int i3, int i4, int i5) {
        return !z2 || (i4 != 0 && i2 > i4) || (i5 != 0 && i3 > i5);
    }

    /* JADX WARNING: Removed duplicated region for block: B:104:0x0272  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x0276  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x020f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Bitmap g(o0.i.a.w r27, android.graphics.Bitmap r28, int r29) {
        /*
        // Method dump skipped, instructions count: 648
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.i.a.c.g(o0.i.a.w, android.graphics.Bitmap, int):android.graphics.Bitmap");
    }

    public static void h(w wVar) {
        Uri uri = wVar.c;
        String valueOf = uri != null ? String.valueOf(uri.getPath()) : Integer.toHexString(wVar.d);
        StringBuilder sb = z.get();
        sb.ensureCapacity(valueOf.length() + 8);
        sb.replace(8, sb.length(), valueOf);
        Thread.currentThread().setName(sb.toString());
    }

    public boolean b() {
        Future<?> future;
        if (this.p != null) {
            return false;
        }
        List<a> list = this.q;
        return (list == null || list.isEmpty()) && (future = this.s) != null && future.cancel(false);
    }

    public void d(a aVar) {
        boolean z2;
        boolean z3 = true;
        if (this.p == aVar) {
            this.p = null;
            z2 = true;
        } else {
            List<a> list = this.q;
            z2 = list != null ? list.remove(aVar) : false;
        }
        if (z2 && aVar.b.r == this.x) {
            t.e eVar = t.e.LOW;
            List<a> list2 = this.q;
            boolean z4 = list2 != null && !list2.isEmpty();
            a aVar2 = this.p;
            if (aVar2 == null && !z4) {
                z3 = false;
            }
            if (z3) {
                if (aVar2 != null) {
                    eVar = aVar2.b.r;
                }
                if (z4) {
                    int size = this.q.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        t.e eVar2 = this.q.get(i2).b.r;
                        if (eVar2.ordinal() > eVar.ordinal()) {
                            eVar = eVar2;
                        }
                    }
                }
            }
            this.x = eVar;
        }
        if (this.g.n) {
            e0.e("Hunter", "removed", aVar.b.b(), e0.d(this, "from "));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x00b0 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.graphics.Bitmap e() {
        /*
        // Method dump skipped, instructions count: 279
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.i.a.c.e():android.graphics.Bitmap");
    }

    public void run() {
        Handler handler;
        try {
            h(this.l);
            if (this.g.n) {
                e0.e("Hunter", "executing", e0.c(this), BuildConfig.FLAVOR);
            }
            Bitmap e2 = e();
            this.r = e2;
            if (e2 == null) {
                this.h.c(this);
            } else {
                this.h.b(this);
            }
        } catch (r.b e3) {
            if (!((e3.g & 4) != 0) || e3.f != 504) {
                this.u = e3;
            }
            handler = this.h.i;
        } catch (IOException e4) {
            this.u = e4;
            Handler handler2 = this.h.i;
            handler2.sendMessageDelayed(handler2.obtainMessage(5, this), 500);
        } catch (OutOfMemoryError e5) {
            StringWriter stringWriter = new StringWriter();
            this.j.a().a(new PrintWriter(stringWriter));
            this.u = new RuntimeException(stringWriter.toString(), e5);
            handler = this.h.i;
        } catch (Exception e6) {
            this.u = e6;
            handler = this.h.i;
        } catch (Throwable th) {
            Thread.currentThread().setName("Picasso-Idle");
            throw th;
        }
        Thread.currentThread().setName("Picasso-Idle");
        handler.sendMessage(handler.obtainMessage(6, this));
        Thread.currentThread().setName("Picasso-Idle");
    }
}
