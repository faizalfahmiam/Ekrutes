package n0.a.a.a.t0;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import n0.v.f;
import n0.v.l;
import n0.z.c.i;

public abstract class k implements h<Method> {
    public final Type a;
    public final Method b;
    public final List<Type> c;

    public static final class a extends k implements g {
        public final Object d;

        public a(Method method, Object obj) {
            super(method, l.f, null);
            this.d = obj;
        }

        @Override // n0.a.a.a.t0.h
        public Object e(Object[] objArr) {
            if (objArr != null) {
                m0.k.a.a.v(this, objArr);
                return a(this.d, objArr);
            }
            i.f("args");
            throw null;
        }
    }

    public static final class b extends k {
        public b(Method method) {
            super(method, m0.k.a.a.c2(method.getDeclaringClass()), null);
        }

        @Override // n0.a.a.a.t0.h
        public Object e(Object[] objArr) {
            if (objArr != null) {
                m0.k.a.a.v(this, objArr);
                return a(objArr[0], objArr.length <= 1 ? new Object[0] : f.i(objArr, 1, objArr.length));
            }
            i.f("args");
            throw null;
        }
    }

    public k(Method method, List list, n0.z.c.f fVar) {
        this.b = method;
        this.c = list;
        Class<?> returnType = method.getReturnType();
        i.b(returnType, "unboxMethod.returnType");
        this.a = returnType;
    }

    public final Object a(Object obj, Object[] objArr) {
        return this.b.invoke(obj, Arrays.copyOf(objArr, objArr.length));
    }

    @Override // n0.a.a.a.t0.h
    public final Type i() {
        return this.a;
    }

    @Override // n0.a.a.a.t0.h
    public final List<Type> j() {
        return this.c;
    }

    /* Return type fixed from 'java.lang.reflect.Member' to match base method */
    @Override // n0.a.a.a.t0.h
    public /* bridge */ /* synthetic */ Method k() {
        return null;
    }
}
