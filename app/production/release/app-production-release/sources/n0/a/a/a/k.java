package n0.a.a.a;

import java.lang.reflect.Type;
import n0.a.a.a.a;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.h;
import n0.a.a.a.u0.m.d0;
import n0.z.b.a;
import n0.z.c.i;
import n0.z.c.j;

public final class k extends j implements a<Type> {
    public final /* synthetic */ d0 g;
    public final /* synthetic */ a.C0109a.j h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(d0 d0Var, a.C0109a.j jVar) {
        super(0);
        this.g = d0Var;
        this.h = jVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // n0.z.b.a
    public Type invoke() {
        String str;
        Type type;
        h d = this.g.W0().d();
        if (d instanceof e) {
            Class<?> g2 = r0.g((e) d);
            if (g2 != null) {
                if (i.a(a.this.e.getSuperclass(), g2)) {
                    type = a.this.e.getGenericSuperclass();
                    str = "jClass.genericSuperclass";
                } else {
                    Class<?>[] interfaces = a.this.e.getInterfaces();
                    i.b(interfaces, "jClass.interfaces");
                    int q1 = m0.k.a.a.q1(interfaces, g2);
                    if (q1 >= 0) {
                        type = a.this.e.getGenericInterfaces()[q1];
                        str = "jClass.genericInterfaces[index]";
                    } else {
                        StringBuilder s = m0.b.a.a.a.s("No superclass of ");
                        s.append(this.h.g);
                        s.append(" in Java reflection for ");
                        s.append(d);
                        throw new h0(s.toString());
                    }
                }
                i.b(type, str);
                return type;
            }
            StringBuilder s2 = m0.b.a.a.a.s("Unsupported superclass of ");
            s2.append(this.h.g);
            s2.append(": ");
            s2.append(d);
            throw new h0(s2.toString());
        }
        throw new h0("Supertype not a class: " + d);
    }
}
