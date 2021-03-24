package b1;

import java.lang.reflect.Method;
import m0.k.a.a;
import n0.e;
import n0.z.c.i;
import q0.a.d;

public final class p implements d<T> {
    public final /* synthetic */ d a;

    public p(d dVar) {
        this.a = dVar;
    }

    @Override // b1.d
    public void a(b<T> bVar, a0<T> a0Var) {
        Object obj;
        d dVar;
        if (bVar == null) {
            i.f("call");
            throw null;
        } else if (a0Var != null) {
            if (a0Var.a()) {
                obj = a0Var.b;
                if (obj == null) {
                    Object cast = n.class.cast(bVar.h().f.get(n.class));
                    if (cast != null) {
                        i.b(cast, "call.request().tag(Invocation::class.java)!!");
                        Method method = ((n) cast).a;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Response from ");
                        i.b(method, "method");
                        Class<?> declaringClass = method.getDeclaringClass();
                        i.b(declaringClass, "method.declaringClass");
                        sb.append(declaringClass.getName());
                        sb.append('.');
                        sb.append(method.getName());
                        sb.append(" was null but response body type was declared as non-null");
                        e eVar = new e(sb.toString());
                        dVar = this.a;
                        obj = a.V(eVar);
                    } else {
                        i.e();
                        throw null;
                    }
                } else {
                    dVar = this.a;
                }
            } else {
                dVar = this.a;
                obj = a.V(new l(a0Var));
            }
            dVar.b(obj);
        } else {
            i.f("response");
            throw null;
        }
    }

    @Override // b1.d
    public void b(b<T> bVar, Throwable th) {
        if (bVar == null) {
            i.f("call");
            throw null;
        } else if (th != null) {
            this.a.b(a.V(th));
        } else {
            i.f("t");
            throw null;
        }
    }
}
