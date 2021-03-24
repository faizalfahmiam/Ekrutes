package m0.d.a.l.w.c;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import java.util.Queue;
import m0.d.a.l.o;
import m0.d.a.l.q;
import m0.d.a.l.u.c0.b;
import m0.d.a.l.u.w;
import m0.d.a.l.w.c.m;
import m0.d.a.r.d;
import m0.d.a.r.h;

public class y implements q<InputStream, Bitmap> {
    public final m a;
    public final b b;

    public static class a implements m.b {
        public final w a;
        public final d b;

        public a(w wVar, d dVar) {
            this.a = wVar;
            this.b = dVar;
        }

        @Override // m0.d.a.l.w.c.m.b
        public void a(m0.d.a.l.u.c0.d dVar, Bitmap bitmap) {
            IOException iOException = this.b.g;
            if (iOException != null) {
                if (bitmap != null) {
                    dVar.e(bitmap);
                }
                throw iOException;
            }
        }

        @Override // m0.d.a.l.w.c.m.b
        public void b() {
            w wVar = this.a;
            synchronized (wVar) {
                wVar.h = wVar.f.length;
            }
        }
    }

    public y(m mVar, b bVar) {
        this.a = mVar;
        this.b = bVar;
    }

    /* Return type fixed from 'm0.d.a.l.u.w' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, m0.d.a.l.o] */
    @Override // m0.d.a.l.q
    public w<Bitmap> a(InputStream inputStream, int i, int i2, o oVar) {
        w wVar;
        boolean z;
        d poll;
        InputStream inputStream2 = inputStream;
        if (inputStream2 instanceof w) {
            wVar = (w) inputStream2;
            z = false;
        } else {
            wVar = new w(inputStream2, this.b);
            z = true;
        }
        Queue<d> queue = d.h;
        synchronized (queue) {
            poll = queue.poll();
        }
        if (poll == null) {
            poll = new d();
        }
        poll.f = wVar;
        try {
            return this.a.b(new h(poll), i, i2, oVar, new a(wVar, poll));
        } finally {
            poll.a();
            if (z) {
                wVar.f();
            }
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, m0.d.a.l.o] */
    @Override // m0.d.a.l.q
    public boolean b(InputStream inputStream, o oVar) {
        Objects.requireNonNull(this.a);
        return true;
    }
}
