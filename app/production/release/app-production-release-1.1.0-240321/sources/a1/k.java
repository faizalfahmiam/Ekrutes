package a1;

import a1.l0.e.c;
import a1.l0.f.h;
import java.util.concurrent.TimeUnit;
import p0.z.c.i;

public final class k {
    public final h a;

    public k() {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        if (timeUnit != null) {
            this.a = new h(c.h, 5, 5, timeUnit);
        } else {
            i.f("timeUnit");
            throw null;
        }
    }
}
