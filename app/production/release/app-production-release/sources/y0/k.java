package y0;

import java.util.concurrent.TimeUnit;
import n0.z.c.i;
import y0.l0.e.c;
import y0.l0.f.h;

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
