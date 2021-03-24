package o0.h.a.b.f.b;

import java.util.Objects;
import o0.g.a.a.c;

public final class z implements Runnable {
    public final /* synthetic */ String f;
    public final /* synthetic */ long g;
    public final /* synthetic */ a h;

    public z(a aVar, String str, long j) {
        this.h = aVar;
        this.f = str;
        this.g = j;
    }

    public final void run() {
        a aVar = this.h;
        String str = this.f;
        long j = this.g;
        Objects.requireNonNull(aVar.a);
        aVar.b();
        c.e(str);
        Integer num = aVar.c.get(str);
        if (num != null) {
            k7 x = aVar.r().x(false);
            int intValue = num.intValue() - 1;
            if (intValue == 0) {
                aVar.c.remove(str);
                Long l = aVar.b.get(str);
                if (l == null) {
                    aVar.j().f.a("First ad unit exposure time was never set");
                } else {
                    aVar.b.remove(str);
                    aVar.x(str, j - l.longValue(), x);
                }
                if (aVar.c.isEmpty()) {
                    long j2 = aVar.d;
                    if (j2 == 0) {
                        aVar.j().f.a("First ad exposure time was never set");
                        return;
                    }
                    aVar.v(j - j2, x);
                    aVar.d = 0;
                    return;
                }
                return;
            }
            aVar.c.put(str, Integer.valueOf(intValue));
            return;
        }
        aVar.j().f.b("Call to endAdUnitExposure for unknown ad unit id", str);
    }
}
