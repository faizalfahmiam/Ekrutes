package n0.a.a.a.u0.j.w;

import java.util.Objects;
import n0.a.a.a.u0.j.w.d;

public abstract class c {

    public static final class a extends c {
        public static final int a;
        public static final a b = new a();

        static {
            d.a aVar = d.u;
            Objects.requireNonNull(aVar);
            int i = d.j;
            Objects.requireNonNull(aVar);
            int i2 = d.h;
            Objects.requireNonNull(aVar);
            a = (~(d.i | i2)) & i;
        }

        @Override // n0.a.a.a.u0.j.w.c
        public int a() {
            return a;
        }
    }

    public static final class b extends c {
        public static final b a = new b();

        @Override // n0.a.a.a.u0.j.w.c
        public int a() {
            return 0;
        }
    }

    public abstract int a();

    public String toString() {
        return getClass().getSimpleName();
    }
}
