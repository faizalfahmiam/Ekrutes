package o0.d.a.l.t;

import java.util.HashMap;
import java.util.Map;
import o0.d.a.l.t.e;

public class f {
    public static final e.a<?> b = new a();
    public final Map<Class<?>, e.a<?>> a = new HashMap();

    public class a implements e.a<Object> {
        @Override // o0.d.a.l.t.e.a
        public Class<Object> a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // o0.d.a.l.t.e.a
        public e<Object> b(Object obj) {
            return new b(obj);
        }
    }

    public static final class b implements e<Object> {
        public final Object a;

        public b(Object obj) {
            this.a = obj;
        }

        @Override // o0.d.a.l.t.e
        public Object a() {
            return this.a;
        }

        @Override // o0.d.a.l.t.e
        public void b() {
        }
    }
}
