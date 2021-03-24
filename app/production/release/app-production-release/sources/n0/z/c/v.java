package n0.z.c;

import n0.a.c;
import n0.a.e;
import n0.a.f;
import n0.a.g;
import n0.a.i;

public class v {
    public f a(h hVar) {
        return hVar;
    }

    public c b(Class cls) {
        return new d(cls);
    }

    public e c(Class cls, String str) {
        return new n(cls, str);
    }

    public g d(k kVar) {
        return kVar;
    }

    public i e(o oVar) {
        return oVar;
    }

    public String f(g gVar) {
        String obj = gVar.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }

    public String g(j jVar) {
        return f(jVar);
    }
}
