package m0.d.a.o;

import java.util.ArrayList;
import java.util.List;
import m0.d.a.l.r;

public class f {
    public final List<a<?>> a = new ArrayList();

    public static final class a<T> {
        public final Class<T> a;
        public final r<T> b;

        public a(Class<T> cls, r<T> rVar) {
            this.a = cls;
            this.b = rVar;
        }
    }

    /* JADX DEBUG: Type inference failed for r5v3. Raw type applied. Possible types: m0.d.a.l.r<T>, m0.d.a.l.r<Z> */
    public synchronized <Z> r<Z> a(Class<Z> cls) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            a<?> aVar = this.a.get(i);
            if (aVar.a.isAssignableFrom(cls)) {
                return (r<T>) aVar.b;
            }
        }
        return null;
    }
}
