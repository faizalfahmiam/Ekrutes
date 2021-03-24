package m0.h.a.a.j.s.h;

import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import m0.h.a.a.d;
import m0.h.a.a.j.s.h.c;

public abstract class f {

    public static abstract class a {

        /* renamed from: m0.h.a.a.j.s.h.f$a$a  reason: collision with other inner class name */
        public static abstract class AbstractC0056a {
            public abstract a a();

            public abstract AbstractC0056a b(long j);

            public abstract AbstractC0056a c(long j);
        }

        public static AbstractC0056a a() {
            c.b bVar = new c.b();
            Set<b> emptySet = Collections.emptySet();
            Objects.requireNonNull(emptySet, "Null flags");
            bVar.c = emptySet;
            return bVar;
        }

        public abstract long b();

        public abstract Set<b> c();

        public abstract long d();
    }

    public enum b {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    public abstract m0.h.a.a.j.u.a a();

    public long b(d dVar, long j, int i) {
        long a2 = j - a().a();
        a aVar = c().get(dVar);
        return Math.min(Math.max(aVar.b() * ((long) Math.pow(2.0d, (double) (i - 1))), a2), aVar.d());
    }

    public abstract Map<d, a> c();
}
