package d1.i0.a;

import a1.e0;
import a1.h0;
import d1.c0;
import d1.j;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import o0.h.c.i;

public final class a extends j.a {
    public final i a;

    public a(i iVar) {
        this.a = iVar;
    }

    @Override // d1.j.a
    public j<?, e0> a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, c0 c0Var) {
        return new b(this.a, this.a.b(new o0.h.c.b0.a(type)));
    }

    @Override // d1.j.a
    public j<h0, ?> b(Type type, Annotation[] annotationArr, c0 c0Var) {
        return new c(this.a, this.a.b(new o0.h.c.b0.a(type)));
    }
}
