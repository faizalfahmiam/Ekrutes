package p0.z.c;

import p0.a.c;
import p0.a.e;
import p0.a.f;
import p0.a.g;
import p0.a.i;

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
