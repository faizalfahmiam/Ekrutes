package s0.a.a;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import o0.k.a.a;
import p0.m;
import p0.z.b.l;

public final class e {
    public static final int a = a(Throwable.class, -1);
    public static final ReentrantReadWriteLock b = new ReentrantReadWriteLock();
    public static final WeakHashMap<Class<? extends Throwable>, l<Throwable, Throwable>> c = new WeakHashMap<>();

    public static final int a(Class<?> cls, int i) {
        Object obj;
        a.M0(cls);
        int i2 = 0;
        while (true) {
            try {
                Field[] declaredFields = cls.getDeclaredFields();
                int length = declaredFields.length;
                int i3 = 0;
                for (int i4 = 0; i4 < length; i4++) {
                    if (!Modifier.isStatic(declaredFields[i4].getModifiers())) {
                        i3++;
                    }
                }
                i2 += i3;
                cls = cls.getSuperclass();
                if (cls == null) {
                    break;
                }
            } catch (Throwable th) {
                obj = a.V(th);
            }
        }
        obj = Integer.valueOf(i2);
        Object valueOf = Integer.valueOf(i);
        if (obj instanceof m.a) {
            obj = valueOf;
        }
        return ((Number) obj).intValue();
    }
}
