package p0.x.i.a;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import p0.x.c;
import p0.x.i.a.e;
import p0.z.c.i;

public abstract class a implements c<Object>, c, Serializable {
    @Override // p0.x.i.a.c
    public c a() {
        return null;
    }

    @Override // p0.x.c
    public final void b(Object obj) {
        if (this != null) {
            Objects.requireNonNull(this);
            i.e();
            throw null;
        }
        i.f("frame");
        throw null;
    }

    @Override // p0.x.i.a.c
    public StackTraceElement d() {
        int i;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        String str2 = null;
        d dVar = (d) getClass().getAnnotation(d.class);
        if (dVar == null) {
            return null;
        }
        int v = dVar.v();
        if (v <= 1) {
            int i2 = -1;
            try {
                Field declaredField = getClass().getDeclaredField("label");
                i.b(declaredField, "field");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(this);
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                Integer num = (Integer) obj;
                i = (num != null ? num.intValue() : 0) - 1;
            } catch (Exception unused) {
                i = -1;
            }
            if (i >= 0) {
                i2 = dVar.l()[i];
            }
            e.a aVar = e.a;
            e.a aVar2 = e.b;
            if (aVar2 == null) {
                try {
                    e.a aVar3 = new e.a(Class.class.getDeclaredMethod("getModule", new Class[0]), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));
                    e.b = aVar3;
                    aVar2 = aVar3;
                } catch (Exception unused2) {
                    e.b = aVar;
                    aVar2 = aVar;
                }
            }
            if (!(aVar2 == aVar || (method = aVar2.a) == null || (invoke = method.invoke(getClass(), new Object[0])) == null || (method2 = aVar2.b) == null || (invoke2 = method2.invoke(invoke, new Object[0])) == null)) {
                Method method3 = aVar2.c;
                Object invoke3 = method3 != null ? method3.invoke(invoke2, new Object[0]) : null;
                if (invoke3 instanceof String) {
                    str2 = invoke3;
                }
                str2 = str2;
            }
            if (str2 == null) {
                str = dVar.c();
            } else {
                str = str2 + '/' + dVar.c();
            }
            return new StackTraceElement(str, dVar.m(), dVar.f(), i2);
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + 1 + ", got " + v + ". Please update the Kotlin standard library.").toString());
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("Continuation at ");
        Object d = d();
        if (d == null) {
            d = getClass().getName();
        }
        s.append(d);
        return s.toString();
    }
}
