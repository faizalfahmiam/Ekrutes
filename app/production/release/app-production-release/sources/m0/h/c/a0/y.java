package m0.h.c.a0;

import java.lang.reflect.Modifier;
import m0.b.a.a.a;

public abstract class y {
    public static void a(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            StringBuilder s = a.s("Interface can't be instantiated! Interface name: ");
            s.append(cls.getName());
            throw new UnsupportedOperationException(s.toString());
        } else if (Modifier.isAbstract(modifiers)) {
            StringBuilder s2 = a.s("Abstract class can't be instantiated! Class name: ");
            s2.append(cls.getName());
            throw new UnsupportedOperationException(s2.toString());
        }
    }

    public abstract <T> T b(Class<T> cls);
}
