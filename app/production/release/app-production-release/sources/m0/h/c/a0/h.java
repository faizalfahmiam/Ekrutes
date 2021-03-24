package m0.h.c.a0;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import m0.b.a.a.a;

public class h implements t<T> {
    public final /* synthetic */ Constructor a;

    public h(g gVar, Constructor constructor) {
        this.a = constructor;
    }

    @Override // m0.h.c.a0.t
    public T a() {
        try {
            return (T) this.a.newInstance(null);
        } catch (InstantiationException e) {
            StringBuilder s = a.s("Failed to invoke ");
            s.append(this.a);
            s.append(" with no args");
            throw new RuntimeException(s.toString(), e);
        } catch (InvocationTargetException e2) {
            StringBuilder s2 = a.s("Failed to invoke ");
            s2.append(this.a);
            s2.append(" with no args");
            throw new RuntimeException(s2.toString(), e2.getTargetException());
        } catch (IllegalAccessException e3) {
            throw new AssertionError(e3);
        }
    }
}
