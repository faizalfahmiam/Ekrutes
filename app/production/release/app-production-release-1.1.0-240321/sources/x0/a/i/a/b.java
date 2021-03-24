package x0.a.i.a;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import x0.a.g;
import x0.a.m.a.c;

public final class b extends g {
    public final Handler a;

    public static final class a extends g.b {
        public final Handler f;
        public final boolean g;
        public volatile boolean h;

        public a(Handler handler, boolean z) {
            this.f = handler;
            this.g = z;
        }

        @Override // x0.a.g.b
        @SuppressLint({"NewApi"})
        public x0.a.j.b c(Runnable runnable, long j, TimeUnit timeUnit) {
            c cVar = c.INSTANCE;
            Objects.requireNonNull(runnable, "run == null");
            Objects.requireNonNull(timeUnit, "unit == null");
            if (this.h) {
                return cVar;
            }
            Handler handler = this.f;
            RunnableC0257b bVar = new RunnableC0257b(handler, runnable);
            Message obtain = Message.obtain(handler, bVar);
            obtain.obj = this;
            if (this.g) {
                obtain.setAsynchronous(true);
            }
            this.f.sendMessageDelayed(obtain, timeUnit.toMillis(j));
            if (!this.h) {
                return bVar;
            }
            this.f.removeCallbacks(bVar);
            return cVar;
        }

        @Override // x0.a.j.b
        public void f() {
            this.h = true;
            this.f.removeCallbacksAndMessages(this);
        }
    }

    /* renamed from: x0.a.i.a.b$b  reason: collision with other inner class name */
    public static final class RunnableC0257b implements Runnable, x0.a.j.b {
        public final Handler f;
        public final Runnable g;

        public RunnableC0257b(Handler handler, Runnable runnable) {
            this.f = handler;
            this.g = runnable;
        }

        @Override // x0.a.j.b
        public void f() {
            this.f.removeCallbacks(this);
        }

        public void run() {
            try {
                this.g.run();
            } catch (Throwable th) {
                o0.k.a.a.l2(th);
            }
        }
    }

    public b(Handler handler, boolean z) {
        this.a = handler;
    }

    @Override // x0.a.g
    public g.b a() {
        return new a(this.a, false);
    }

    @Override // x0.a.g
    @SuppressLint({"NewApi"})
    public x0.a.j.b c(Runnable runnable, long j, TimeUnit timeUnit) {
        Objects.requireNonNull(runnable, "run == null");
        Objects.requireNonNull(timeUnit, "unit == null");
        Handler handler = this.a;
        RunnableC0257b bVar = new RunnableC0257b(handler, runnable);
        this.a.sendMessageDelayed(Message.obtain(handler, bVar), timeUnit.toMillis(j));
        return bVar;
    }
}
