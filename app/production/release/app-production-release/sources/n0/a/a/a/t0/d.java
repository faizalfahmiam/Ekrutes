package n0.a.a.a.t0;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Map;
import m0.k.a.a;
import n0.a.a.a.h0;
import n0.a.j;
import n0.g;
import n0.z.c.i;

public final class d implements InvocationHandler {
    public final /* synthetic */ Class a;
    public final /* synthetic */ g b;
    public final /* synthetic */ g c;
    public final /* synthetic */ b d;
    public final /* synthetic */ Map e;

    public d(Class cls, g gVar, j jVar, g gVar2, j jVar2, b bVar, Map map) {
        this.a = cls;
        this.b = gVar;
        this.c = gVar2;
        this.d = bVar;
        this.e = map;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        g gVar;
        i.b(method, "method");
        String name = method.getName();
        if (name != null) {
            int hashCode = name.hashCode();
            if (hashCode != -1776922004) {
                if (hashCode != 147696667) {
                    if (hashCode == 1444986633 && name.equals("annotationType")) {
                        return this.a;
                    }
                } else if (name.equals("hashCode")) {
                    gVar = this.c;
                }
            } else if (name.equals("toString")) {
                gVar = this.b;
            }
            return gVar.getValue();
        }
        if (i.a(name, "equals") && objArr != null && objArr.length == 1) {
            return Boolean.valueOf(this.d.a(a.L2(objArr)));
        }
        if (this.e.containsKey(name)) {
            return this.e.get(name);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Method is not supported: ");
        sb.append(method);
        sb.append(" (args: ");
        if (objArr == null) {
            objArr = new Object[0];
        }
        sb.append(a.Y2(objArr));
        sb.append(')');
        throw new h0(sb.toString());
    }
}
