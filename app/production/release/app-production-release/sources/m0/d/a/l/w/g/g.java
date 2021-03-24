package m0.d.a.l.w.g;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import m0.d.a.h;
import m0.d.a.l.s;
import m0.d.a.l.u.c0.d;
import m0.d.a.l.u.k;
import m0.d.a.p.e;
import m0.d.a.r.j;

public class g {
    public final m0.d.a.k.a a;
    public final Handler b;
    public final List<b> c = new ArrayList();
    public final h d;
    public final d e;
    public boolean f;
    public boolean g;
    public m0.d.a.g<Bitmap> h;
    public a i;
    public boolean j;
    public a k;
    public Bitmap l;
    public s<Bitmap> m;
    public a n;
    public int o;
    public int p;
    public int q;

    public static class a extends m0.d.a.p.h.c<Bitmap> {
        public final Handler i;
        public final int j;
        public final long k;
        public Bitmap l;

        public a(Handler handler, int i2, long j2) {
            this.i = handler;
            this.j = i2;
            this.k = j2;
        }

        @Override // m0.d.a.p.h.h
        public void b(Object obj, m0.d.a.p.i.b bVar) {
            this.l = (Bitmap) obj;
            this.i.sendMessageAtTime(this.i.obtainMessage(1, this), this.k);
        }

        @Override // m0.d.a.p.h.h
        public void g(Drawable drawable) {
            this.l = null;
        }
    }

    public interface b {
        void a();
    }

    public class c implements Handler.Callback {
        public c() {
        }

        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                g.this.b((a) message.obj);
                return true;
            } else if (i != 2) {
                return false;
            } else {
                g.this.d.m((a) message.obj);
                return false;
            }
        }
    }

    public g(m0.d.a.b bVar, m0.d.a.k.a aVar, int i2, int i3, s<Bitmap> sVar, Bitmap bitmap) {
        d dVar = bVar.f;
        h e2 = m0.d.a.b.e(bVar.h.getBaseContext());
        h e3 = m0.d.a.b.e(bVar.h.getBaseContext());
        Objects.requireNonNull(e3);
        m0.d.a.g<Bitmap> y = new m0.d.a.g(e3.f, e3, Bitmap.class, e3.g).b(h.q).b(((e) ((e) ((e) new e().e(k.a)).x(true)).t(true)).n(i2, i3));
        this.d = e2;
        Handler handler = new Handler(Looper.getMainLooper(), new c());
        this.e = dVar;
        this.b = handler;
        this.h = y;
        this.a = aVar;
        c(sVar, bitmap);
    }

    public final void a() {
        if (this.f && !this.g) {
            a aVar = this.n;
            if (aVar != null) {
                this.n = null;
                b(aVar);
                return;
            }
            this.g = true;
            long uptimeMillis = SystemClock.uptimeMillis() + ((long) this.a.e());
            this.a.c();
            this.k = new a(this.b, this.a.a(), uptimeMillis);
            m0.d.a.g<Bitmap> y = this.h.b((e) new e().s(new m0.d.a.q.d(Double.valueOf(Math.random()))));
            y.K = this.a;
            y.N = true;
            y.A(this.k, null, y, m0.d.a.r.e.a);
        }
    }

    public void b(a aVar) {
        this.g = false;
        if (this.j) {
            this.b.obtainMessage(2, aVar).sendToTarget();
        } else if (!this.f) {
            this.n = aVar;
        } else {
            if (aVar.l != null) {
                Bitmap bitmap = this.l;
                if (bitmap != null) {
                    this.e.e(bitmap);
                    this.l = null;
                }
                a aVar2 = this.i;
                this.i = aVar;
                int size = this.c.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    this.c.get(size).a();
                }
                if (aVar2 != null) {
                    this.b.obtainMessage(2, aVar2).sendToTarget();
                }
            }
            a();
        }
    }

    public void c(s<Bitmap> sVar, Bitmap bitmap) {
        Objects.requireNonNull(sVar, "Argument must not be null");
        this.m = sVar;
        Objects.requireNonNull(bitmap, "Argument must not be null");
        this.l = bitmap;
        this.h = this.h.b(new e().v(sVar, true));
        this.o = j.d(bitmap);
        this.p = bitmap.getWidth();
        this.q = bitmap.getHeight();
    }
}
