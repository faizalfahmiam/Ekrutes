package b1.i0.a;

import b1.c0;
import b1.j;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import m0.h.c.i;
import y0.e0;
import y0.h0;

public final class a extends j.a {
    public final i a;

    public a(i iVar) {
        this.a = iVar;
    }

    @Override // b1.j.a
    public j<?, e0> a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, c0 c0Var) {
        return new b(this.a, this.a.b(new m0.h.c.b0.a(type)));
    }

    @Override // b1.j.a
    public j<h0, ?> b(Type type, Annotation[] annotationArr, c0 c0Var) {
        return new c(this.a, this.a.b(new m0.h.c.b0.a(type)));
    }
}
