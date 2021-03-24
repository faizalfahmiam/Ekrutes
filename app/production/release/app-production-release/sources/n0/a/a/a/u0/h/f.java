package n0.a.a.a.u0.h;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import n0.a.a.a.u0.h.h;

public class f {
    public static final f b = new f(true);
    public final Map<a, h.f<?, ?>> a;

    public static final class a {
        public final Object a;
        public final int b;

        public a(Object obj, int i) {
            this.a = obj;
            this.b = i;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.a) * 65535) + this.b;
        }
    }

    public f() {
        this.a = new HashMap();
    }

    public f(boolean z) {
        this.a = Collections.emptyMap();
    }

    public final void a(h.f<?, ?> fVar) {
        this.a.put(new a(fVar.a, fVar.d.g), fVar);
    }
}
