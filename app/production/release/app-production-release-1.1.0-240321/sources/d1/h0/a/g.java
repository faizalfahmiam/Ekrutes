package d1.h0.a;

import d1.a0;
import d1.c;
import d1.c0;
import d1.g0;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import x0.a.a;
import x0.a.b;
import x0.a.d;
import x0.a.h;

public final class g extends c.a {
    @Nullable
    public final x0.a.g a;

    public g(@Nullable x0.a.g gVar, boolean z) {
        this.a = gVar;
    }

    @Override // d1.c.a
    @Nullable
    public c<?, ?> a(Type type, Annotation[] annotationArr, c0 c0Var) {
        boolean z;
        boolean z2;
        Type type2;
        Type type3;
        Class<?> f = g0.f(type);
        if (f == a.class) {
            return new f(Void.class, this.a, false, false, true, false, false, false, true);
        }
        boolean z3 = true;
        boolean z4 = f == b.class;
        boolean z5 = f == h.class;
        boolean z6 = f == x0.a.c.class;
        if (f != d.class && !z4 && !z5 && !z6) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            String str = !z4 ? !z5 ? z6 ? "Maybe" : "Observable" : "Single" : "Flowable";
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type e = g0.e(0, (ParameterizedType) type);
        Class<?> f2 = g0.f(e);
        if (f2 == a0.class) {
            if (e instanceof ParameterizedType) {
                type3 = g0.e(0, (ParameterizedType) e);
                z3 = false;
            } else {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
        } else if (f2 != d.class) {
            type2 = e;
            z2 = false;
            z = true;
            return new f(type2, this.a, false, z2, z, z4, z5, z6, false);
        } else if (e instanceof ParameterizedType) {
            type3 = g0.e(0, (ParameterizedType) e);
        } else {
            throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
        }
        type2 = type3;
        z2 = z3;
        z = false;
        return new f(type2, this.a, false, z2, z, z4, z5, z6, false);
    }
}
