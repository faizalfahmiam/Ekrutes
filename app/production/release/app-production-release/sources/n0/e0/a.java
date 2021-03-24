package n0.e0;

import java.util.concurrent.TimeUnit;
import n0.z.c.i;

public abstract class a {
    public final TimeUnit a;

    public a(TimeUnit timeUnit) {
        if (timeUnit != null) {
            this.a = timeUnit;
        } else {
            i.f("unit");
            throw null;
        }
    }
}
