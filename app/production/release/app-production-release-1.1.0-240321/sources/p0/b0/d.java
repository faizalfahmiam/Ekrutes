package p0.b0;

import p0.z.c.i;

public class d {
    public static final long a(long j, long j2) {
        return j > j2 ? j2 : j;
    }

    public static final a b(int i, int i2) {
        return new a(i, i2, -1);
    }

    public static final a c(a aVar, int i) {
        if (aVar != null) {
            boolean z = i > 0;
            Integer valueOf = Integer.valueOf(i);
            if (valueOf == null) {
                i.f("step");
                throw null;
            } else if (z) {
                int i2 = aVar.f;
                int i3 = aVar.g;
                if (aVar.h <= 0) {
                    i = -i;
                }
                return new a(i2, i3, i);
            } else {
                throw new IllegalArgumentException("Step must be positive, was: " + valueOf + '.');
            }
        } else {
            i.f("$this$step");
            throw null;
        }
    }

    public static final c d(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new c(i, i2 - 1);
        }
        c cVar = c.j;
        return c.i;
    }
}
