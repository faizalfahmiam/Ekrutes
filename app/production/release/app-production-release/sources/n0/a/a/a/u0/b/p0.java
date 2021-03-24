package n0.a.a.a.u0.b;

import java.util.Collection;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.v0;
import n0.t;
import n0.z.b.l;
import n0.z.c.i;

public interface p0 {

    public static final class a implements p0 {
        public static final a a = new a();

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Collection<? extends n0.a.a.a.u0.m.d0> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // n0.a.a.a.u0.b.p0
        public Collection<d0> a(v0 v0Var, Collection<? extends d0> collection, l<? super v0, ? extends Iterable<? extends d0>> lVar, l<? super d0, t> lVar2) {
            if (v0Var == null) {
                i.f("currentTypeConstructor");
                throw null;
            } else if (collection != 0) {
                return collection;
            } else {
                i.f("superTypes");
                throw null;
            }
        }
    }

    Collection<d0> a(v0 v0Var, Collection<? extends d0> collection, l<? super v0, ? extends Iterable<? extends d0>> lVar, l<? super d0, t> lVar2);
}
