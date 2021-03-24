package b1;

import java.util.concurrent.TimeUnit;
import p0.z.c.i;

public class m extends a0 {
    public a0 e;

    public m(a0 a0Var) {
        if (a0Var != null) {
            this.e = a0Var;
        } else {
            i.f("delegate");
            throw null;
        }
    }

    @Override // b1.a0
    public a0 a() {
        return this.e.a();
    }

    @Override // b1.a0
    public a0 b() {
        return this.e.b();
    }

    @Override // b1.a0
    public long c() {
        return this.e.c();
    }

    @Override // b1.a0
    public a0 d(long j) {
        return this.e.d(j);
    }

    @Override // b1.a0
    public boolean e() {
        return this.e.e();
    }

    @Override // b1.a0
    public void f() {
        this.e.f();
    }

    @Override // b1.a0
    public a0 g(long j, TimeUnit timeUnit) {
        if (timeUnit != null) {
            return this.e.g(j, timeUnit);
        }
        i.f("unit");
        throw null;
    }
}
