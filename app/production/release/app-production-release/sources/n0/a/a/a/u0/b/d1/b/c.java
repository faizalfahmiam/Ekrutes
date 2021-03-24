package n0.a.a.a.u0.b.d1.b;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import n0.a.a.a.u0.d.a.d0.a;
import n0.a.a.a.u0.d.a.d0.b;
import n0.a.a.a.u0.d.a.d0.g;
import n0.a.a.a.u0.f.d;
import n0.z.c.i;

public final class c extends u implements a {
    public final Annotation a;

    public c(Annotation annotation) {
        if (annotation != null) {
            this.a = annotation;
        } else {
            i.f("annotation");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.d.a.d0.a
    public Collection<b> D() {
        Method[] declaredMethods = m0.k.a.a.H0(m0.k.a.a.o0(this.a)).getDeclaredMethods();
        i.b(declaredMethods, "annotation.annotationClass.java.declaredMethods");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            Object invoke = method.invoke(this.a, new Object[0]);
            i.b(invoke, "method.invoke(annotation)");
            i.b(method, "method");
            d n = d.n(method.getName());
            Class<?> cls = invoke.getClass();
            List<n0.a.c<? extends Object>> list = b.a;
            if (cls != null) {
                arrayList.add(Enum.class.isAssignableFrom(cls) ? new v(n, (Enum) invoke) : invoke instanceof Annotation ? new e(n, (Annotation) invoke) : invoke instanceof Object[] ? new g(n, (Object[]) invoke) : invoke instanceof Class ? new r(n, (Class) invoke) : new x(n, invoke));
            } else {
                i.f("$this$isEnumClassOrSpecializedEnumEntryClass");
                throw null;
            }
        }
        return arrayList;
    }

    @Override // n0.a.a.a.u0.d.a.d0.a
    public n0.a.a.a.u0.f.a c() {
        return b.b(m0.k.a.a.H0(m0.k.a.a.o0(this.a)));
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && i.a(this.a, ((c) obj).a);
    }

    @Override // n0.a.a.a.u0.d.a.d0.a
    public boolean g() {
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // n0.a.a.a.u0.d.a.d0.a
    public g l() {
        return new q(m0.k.a.a.H0(m0.k.a.a.o0(this.a)));
    }

    public String toString() {
        return c.class.getName() + ": " + this.a;
    }
}
