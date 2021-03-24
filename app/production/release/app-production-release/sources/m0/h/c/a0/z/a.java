package m0.h.c.a0.z;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import m0.h.c.c0.b;
import m0.h.c.c0.c;
import m0.h.c.i;
import m0.h.c.x;
import m0.h.c.y;

public final class a<E> extends x<Object> {
    public static final y c = new C0093a();
    public final Class<E> a;
    public final x<E> b;

    /* renamed from: m0.h.c.a0.z.a$a  reason: collision with other inner class name */
    public class C0093a implements y {
        @Override // m0.h.c.y
        public <T> x<T> b(i iVar, m0.h.c.b0.a<T> aVar) {
            Type type = aVar.b;
            boolean z = type instanceof GenericArrayType;
            if (!z && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type genericComponentType = z ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
            return new a(iVar, iVar.b(new m0.h.c.b0.a<>(genericComponentType)), m0.h.c.a0.a.e(genericComponentType));
        }
    }

    public a(i iVar, x<E> xVar, Class<E> cls) {
        this.b = new n(iVar, xVar, cls);
        this.a = cls;
    }

    @Override // m0.h.c.x
    public Object a(m0.h.c.c0.a aVar) {
        if (aVar.g0() == b.NULL) {
            aVar.c0();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.N()) {
            arrayList.add(this.b.a(aVar));
        }
        aVar.i();
        int size = arrayList.size();
        Object newInstance = Array.newInstance((Class<?>) this.a, size);
        for (int i = 0; i < size; i++) {
            Array.set(newInstance, i, arrayList.get(i));
        }
        return newInstance;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: m0.h.c.x<E> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // m0.h.c.x
    public void b(c cVar, Object obj) {
        if (obj == null) {
            cVar.N();
            return;
        }
        cVar.f();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.b.b(cVar, Array.get(obj, i));
        }
        cVar.i();
    }
}
