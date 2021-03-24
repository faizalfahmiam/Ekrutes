package o0.i.a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

public class a0 {
    public final HandlerThread a;
    public final d b;
    public final Handler c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public int l;
    public int m;
    public int n;

    public static class a extends Handler {
        public final a0 a;

        /* renamed from: o0.i.a.a0$a$a  reason: collision with other inner class name */
        public class RunnableC0116a implements Runnable {
            public final /* synthetic */ Message f;

            public RunnableC0116a(a aVar, Message message) {
                this.f = message;
            }

            public void run() {
                StringBuilder s = o0.b.a.a.a.s("Unhandled stats message.");
                s.append(this.f.what);
                throw new AssertionError(s.toString());
            }
        }

        public a(Looper looper, a0 a0Var) {
            super(looper);
            this.a = a0Var;
        }

        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                this.a.d++;
            } else if (i == 1) {
                this.a.e++;
            } else if (i == 2) {
                a0 a0Var = this.a;
                long j = (long) message.arg1;
                int i2 = a0Var.m + 1;
                a0Var.m = i2;
                long j2 = a0Var.g + j;
                a0Var.g = j2;
                a0Var.j = j2 / ((long) i2);
            } else if (i == 3) {
                a0 a0Var2 = this.a;
                long j3 = (long) message.arg1;
                a0Var2.n++;
                long j4 = a0Var2.h + j3;
                a0Var2.h = j4;
                a0Var2.k = j4 / ((long) a0Var2.m);
            } else if (i != 4) {
                t.o.post(new RunnableC0116a(this, message));
            } else {
                a0 a0Var3 = this.a;
                a0Var3.l++;
                long longValue = ((Long) message.obj).longValue() + a0Var3.f;
                a0Var3.f = longValue;
                a0Var3.i = longValue / ((long) a0Var3.l);
            }
        }
    }

    public a0(d dVar) {
        this.b = dVar;
        HandlerThread handlerThread = new HandlerThread("Picasso-Stats", 10);
        this.a = handlerThread;
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        StringBuilder sb = e0.a;
        d0 d0Var = new d0(looper);
        d0Var.sendMessageDelayed(d0Var.obtainMessage(), 1000);
        this.c = new a(handlerThread.getLooper(), this);
    }

    public b0 a() {
        return new b0(this.b.b(), this.b.size(), this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, System.currentTimeMillis());
    }
}
