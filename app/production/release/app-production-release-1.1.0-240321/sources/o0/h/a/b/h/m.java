package o0.h.a.b.h;

import java.util.concurrent.ExecutionException;
import javax.annotation.concurrent.GuardedBy;

public final class m implements l {
    public final Object a = new Object();
    public final int b;
    public final e0<Void> c;
    @GuardedBy("mLock")
    public int d;
    @GuardedBy("mLock")
    public int e;
    @GuardedBy("mLock")
    public int f;
    @GuardedBy("mLock")
    public Exception g;
    @GuardedBy("mLock")
    public boolean h;

    public m(int i, e0<Void> e0Var) {
        this.b = i;
        this.c = e0Var;
    }

    @GuardedBy("mLock")
    public final void a() {
        if (this.d + this.e + this.f != this.b) {
            return;
        }
        if (this.g != null) {
            e0<Void> e0Var = this.c;
            int i = this.e;
            int i2 = this.b;
            StringBuilder sb = new StringBuilder(54);
            sb.append(i);
            sb.append(" out of ");
            sb.append(i2);
            sb.append(" underlying tasks failed");
            e0Var.o(new ExecutionException(sb.toString(), this.g));
        } else if (this.h) {
            this.c.q();
        } else {
            this.c.p(null);
        }
    }

    @Override // o0.h.a.b.h.b
    public final void b() {
        synchronized (this.a) {
            this.f++;
            this.h = true;
            a();
        }
    }

    @Override // o0.h.a.b.h.e
    public final void c(Object obj) {
        synchronized (this.a) {
            this.d++;
            a();
        }
    }

    @Override // o0.h.a.b.h.d
    public final void d(Exception exc) {
        synchronized (this.a) {
            this.e++;
            this.g = exc;
            a();
        }
    }
}
