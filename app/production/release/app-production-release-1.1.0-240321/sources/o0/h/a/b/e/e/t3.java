package o0.h.a.b.e.e;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import o0.h.a.b.e.e.g4;

public class t3 {
    public static volatile t3 b;
    public static volatile t3 c;
    public static final t3 d = new t3(true);
    public final Map<a, g4.d<?, ?>> a;

    public static final class a {
        public final Object a;
        public final int b;

        public a(Object obj, int i) {
            this.a = obj;
            this.b = i;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.a) * 65535) + this.b;
        }
    }

    public t3() {
        this.a = new HashMap();
    }

    public t3(boolean z) {
        this.a = Collections.emptyMap();
    }

    public static t3 a() {
        t3 t3Var = b;
        if (t3Var == null) {
            synchronized (t3.class) {
                t3Var = b;
                if (t3Var == null) {
                    t3Var = d;
                    b = t3Var;
                }
            }
        }
        return t3Var;
    }
}
