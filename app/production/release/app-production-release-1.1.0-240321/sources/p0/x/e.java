package p0.x;

import p0.z.b.p;
import p0.z.c.i;

public interface e {

    public interface a extends e {

        /* renamed from: p0.x.e$a$a  reason: collision with other inner class name */
        public static final class C0207a {
            public static <R> R a(a aVar, R r, p<? super R, ? super a, ? extends R> pVar) {
                if (pVar != null) {
                    return (R) pVar.h(r, aVar);
                }
                i.f("operation");
                throw null;
            }

            /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: p0.x.e$a */
            /* JADX WARN: Multi-variable type inference failed */
            public static <E extends a> E b(a aVar, b<E> bVar) {
                if (bVar == null) {
                    i.f("key");
                    throw null;
                } else if (i.a(aVar.getKey(), bVar)) {
                    return aVar;
                } else {
                    return null;
                }
            }

            public static e c(a aVar, b<?> bVar) {
                if (bVar != null) {
                    return i.a(aVar.getKey(), bVar) ? g.f : aVar;
                }
                i.f("key");
                throw null;
            }

            public static e d(a aVar, e eVar) {
                if (eVar != null) {
                    return eVar == g.f ? aVar : (e) eVar.fold(aVar, f.g);
                }
                i.f("context");
                throw null;
            }
        }

        @Override // p0.x.e
        <E extends a> E get(b<E> bVar);

        b<?> getKey();
    }

    public interface b<E extends a> {
    }

    <R> R fold(R r, p<? super R, ? super a, ? extends R> pVar);

    <E extends a> E get(b<E> bVar);

    e minusKey(b<?> bVar);
}
