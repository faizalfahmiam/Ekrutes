package m0.h.c.a0.z;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import m0.h.c.a0.g;
import m0.h.c.a0.t;
import m0.h.c.c0.c;
import m0.h.c.i;
import m0.h.c.x;
import m0.h.c.y;

public final class b implements y {
    public final g f;

    public static final class a<E> extends x<Collection<E>> {
        public final x<E> a;
        public final t<? extends Collection<E>> b;

        public a(i iVar, Type type, x<E> xVar, t<? extends Collection<E>> tVar) {
            this.a = new n(iVar, xVar, type);
            this.b = tVar;
        }

        @Override // m0.h.c.x
        public Object a(m0.h.c.c0.a aVar) {
            if (aVar.g0() == m0.h.c.c0.b.NULL) {
                aVar.c0();
                return null;
            }
            Collection collection = (Collection) this.b.a();
            aVar.a();
            while (aVar.N()) {
                collection.add(this.a.a(aVar));
            }
            aVar.i();
            return collection;
        }

        @Override // m0.h.c.x
        public void b(c cVar, Object obj) {
            Collection<E> collection = (Collection) obj;
            if (collection == null) {
                cVar.N();
                return;
            }
            cVar.f();
            for (E e : collection) {
                this.a.b(cVar, e);
            }
            cVar.i();
        }
    }

    public b(g gVar) {
        this.f = gVar;
    }

    @Override // m0.h.c.y
    public <T> x<T> b(i iVar, m0.h.c.b0.a<T> aVar) {
        Type type = aVar.b;
        Class<? super T> cls = aVar.a;
        if (!Collection.class.isAssignableFrom(cls)) {
            return null;
        }
        Type f2 = m0.h.c.a0.a.f(type, cls, Collection.class);
        if (f2 instanceof WildcardType) {
            f2 = ((WildcardType) f2).getUpperBounds()[0];
        }
        Class cls2 = f2 instanceof ParameterizedType ? ((ParameterizedType) f2).getActualTypeArguments()[0] : Object.class;
        return new a(iVar, cls2, iVar.b(new m0.h.c.b0.a<>(cls2)), this.f.a(aVar));
    }
}
