package b1;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import p0.z.c.i;

public class a0 {
    public static final a0 d = new a();
    public boolean a;
    public long b;
    public long c;

    public static final class a extends a0 {
        @Override // b1.a0
        public a0 d(long j) {
            return this;
        }

        @Override // b1.a0
        public void f() {
        }

        @Override // b1.a0
        public a0 g(long j, TimeUnit timeUnit) {
            if (timeUnit != null) {
                return this;
            }
            i.f("unit");
            throw null;
        }
    }

    public a0 a() {
        this.a = false;
        return this;
    }

    public a0 b() {
        this.c = 0;
        return this;
    }

    public long c() {
        if (this.a) {
            return this.b;
        }
        throw new IllegalStateException("No deadline".toString());
    }

    public a0 d(long j) {
        this.a = true;
        this.b = j;
        return this;
    }

    public boolean e() {
        return this.a;
    }

    public void f() {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        } else if (this.a && this.b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public a0 g(long j, TimeUnit timeUnit) {
        if (timeUnit != null) {
            if (j >= 0) {
                this.c = timeUnit.toNanos(j);
                return this;
            }
            throw new IllegalArgumentException(o0.b.a.a.a.e("timeout < 0: ", j).toString());
        }
        i.f("unit");
        throw null;
    }
}
