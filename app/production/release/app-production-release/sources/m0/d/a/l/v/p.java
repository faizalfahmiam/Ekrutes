package m0.d.a.l.v;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import s0.h.i.c;

public class p {
    public final r a;
    public final a b = new a();

    public static class a {
        public final Map<Class<?>, C0038a<?>> a = new HashMap();

        /* renamed from: m0.d.a.l.v.p$a$a  reason: collision with other inner class name */
        public static class C0038a<Model> {
            public final List<n<Model, ?>> a;

            public C0038a(List<n<Model, ?>> list) {
                this.a = list;
            }
        }
    }

    public p(c<List<Throwable>> cVar) {
        r rVar = new r(cVar);
        this.a = rVar;
    }
}
