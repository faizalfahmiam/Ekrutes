package d1;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import javax.annotation.Nullable;

public class b0 implements InvocationHandler {
    public final x a = x.a;
    public final Object[] b = new Object[0];
    public final /* synthetic */ Class c;
    public final /* synthetic */ c0 d;

    public b0(c0 c0Var, Class cls) {
        this.d = c0Var;
        this.c = cls;
    }

    @Override // java.lang.reflect.InvocationHandler
    @Nullable
    public Object invoke(Object obj, Method method, @Nullable Object[] objArr) {
        if (method.getDeclaringClass() == Object.class) {
            return method.invoke(this, objArr);
        }
        if (this.a.f(method)) {
            return this.a.e(method, this.c, obj, objArr);
        }
        d0<?> b2 = this.d.b(method);
        if (objArr == null) {
            objArr = this.b;
        }
        return b2.a(objArr);
    }
}
