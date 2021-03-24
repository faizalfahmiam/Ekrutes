package o0.a.a.a;

import c1.a.c.p.a;
import d1.b0;
import d1.c0;
import d1.x;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.Objects;
import o0.a.a.b.c.b;
import p0.z.b.p;
import p0.z.c.i;
import p0.z.c.j;
import p0.z.c.u;

public final class h extends j implements p<a, c1.a.c.m.a, b> {
    public static final h g = new h();

    public h() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // p0.z.b.p
    public b h(a aVar, c1.a.c.m.a aVar2) {
        a aVar3 = aVar;
        c1.a.c.m.a aVar4 = aVar2;
        if (aVar3 == null) {
            i.f("$receiver");
            throw null;
        } else if (aVar4 != null) {
            c0 c0Var = (c0) aVar3.a(u.a(c0.class), null, null);
            Objects.requireNonNull(c0Var);
            if (!b.class.isInterface()) {
                throw new IllegalArgumentException("API declarations must be interfaces.");
            } else if (b.class.getInterfaces().length <= 0) {
                if (c0Var.f) {
                    x xVar = x.a;
                    Method[] declaredMethods = b.class.getDeclaredMethods();
                    for (Method method : declaredMethods) {
                        if (!xVar.f(method) && !Modifier.isStatic(method.getModifiers())) {
                            c0Var.b(method);
                        }
                    }
                }
                return (b) Proxy.newProxyInstance(b.class.getClassLoader(), new Class[]{b.class}, new b0(c0Var, b.class));
            } else {
                throw new IllegalArgumentException("API interfaces must not extend other interfaces.");
            }
        } else {
            i.f("it");
            throw null;
        }
    }
}
