package m0.h.a.a.j.s.i;

import com.karumi.dexter.BuildConfig;
import m0.b.a.a.a;

public abstract class d {
    public static final d a;

    static {
        Long l = 10485760L;
        Integer num = 200;
        Integer num2 = 10000;
        Long l2 = 604800000L;
        Integer num3 = 81920;
        String str = l == null ? " maxStorageSizeInBytes" : BuildConfig.FLAVOR;
        if (num == null) {
            str = a.h(str, " loadBatchSize");
        }
        if (num2 == null) {
            str = a.h(str, " criticalSectionEnterTimeoutMs");
        }
        if (l2 == null) {
            str = a.h(str, " eventCleanUpAge");
        }
        if (num3 == null) {
            str = a.h(str, " maxBlobByteSizePerRow");
        }
        if (str.isEmpty()) {
            a = new a(l.longValue(), num.intValue(), num2.intValue(), l2.longValue(), num3.intValue(), null);
            return;
        }
        throw new IllegalStateException(a.h("Missing required properties:", str));
    }

    public abstract int a();

    public abstract long b();

    public abstract int c();

    public abstract int d();

    public abstract long e();
}
